package com.thesummoner;

import com.thesummoner.command.SummonerCommand;
import com.thesummoner.data.BoundDemon;
import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.data.SummonerProfile;
import com.thesummoner.entity.LesserMiteEntity;
import com.thesummoner.entity.SalamanderEntity;
import com.thesummoner.entity.SummonableDemon;
import com.thesummoner.loot.VillageLootInjector;
import com.thesummoner.network.ModNetworking;
import com.thesummoner.registry.ModBlocks;
import com.thesummoner.registry.ModEntities;
import com.thesummoner.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;

public class TheSummonerMod implements ModInitializer {

    public static final String MOD_ID = "the_summoner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static int tickCounter = 0;

    @Override
    public void onInitialize() {
        ModEntities.registerEntities();
        ModBlocks.registerBlocks();
        ModItems.registerItems();
        ModNetworking.registerPayloads();
        ModNetworking.registerServerReceivers();
        VillageLootInjector.register();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                SummonerCommand.register(dispatcher));

        ServerLifecycleEvents.SERVER_STARTED.register(SummonerDataManager::loadServer);
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> SummonerDataManager.saveAll());

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();
            SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
            ModNetworking.syncProfile(player, profile);
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            ServerPlayer player = handler.getPlayer();
            SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
            for (BoundDemon demon : profile.getBoundDemons()) {
                if (!demon.isInfused()) {
                    Entity entity = findEntityAcrossLevels(server, demon.getActiveEntityUuid());
                    if (entity instanceof LivingEntity living) {
                        demon.setHealth(living.getHealth());
                        living.discard();
                    }
                    demon.setInfused(true);
                    demon.setActiveEntityUuid(null);
                }
            }
            SummonerDataManager.saveProfile(player.getUUID());
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (entity instanceof SummonableDemon defeatedDemon && defeatedDemon.getOwnerUUID() != null) {
                UUID ownerId = defeatedDemon.getOwnerUUID();
                SummonerProfile profile = SummonerDataManager.getProfile(ownerId);
                BoundDemon bound = profile.findDemonByEntityUuid(entity.getUUID());
                if (bound != null) {
                    bound.setInfused(true);
                    bound.setActiveEntityUuid(null);
                    bound.setHealth(1.0F);
                    SummonerDataManager.saveProfile(ownerId);
                    ServerPlayer owner = defeatedDemon.getServerOwner();
                    if (owner != null) {
                        owner.sendSystemMessage(Component.literal(
                                "§c✦ " + bound.getName() + " foi derrotado em batalha e retornou à sua consciência enfraquecido (1 HP)!"
                        ));
                        ModNetworking.syncProfile(owner, profile);
                    }
                }
            }

            if (damageSource.getEntity() instanceof LivingEntity killerEntity && killerEntity instanceof SummonableDemon killerDemon && killerDemon.getOwnerUUID() != null) {
                UUID ownerId = killerDemon.getOwnerUUID();
                ServerPlayer owner = killerDemon.getServerOwner();
                SummonerProfile profile = SummonerDataManager.getProfile(ownerId);
                BoundDemon bound = profile.findDemonByEntityUuid(killerEntity.getUUID());
                if (bound != null) {
                    boolean leveledUp = bound.addExperience(25);
                    profile.addSpellExperience(10);
                    if (leveledUp) {
                        var maxHpAttr = killerEntity.getAttribute(Attributes.MAX_HEALTH);
                        if (maxHpAttr != null) {
                            maxHpAttr.setBaseValue(bound.getMaxHealth());
                        }
                        killerEntity.setHealth(bound.getMaxHealth());
                        if (owner != null) {
                            owner.sendSystemMessage(Component.literal(
                                    "§6✦ " + bound.getName() + " subiu para o Nível " + bound.getLevel() + "!"
                            ));
                        }
                    }
                    SummonerDataManager.saveProfile(ownerId);
                    if (owner != null) {
                        ModNetworking.syncProfile(owner, profile);
                    }
                }
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            tickCounter++;
            if (tickCounter % 20 != 0) {
                return;
            }

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
                boolean dirty = false;

                if (player.level() instanceof ServerLevel serverLevel) {
                    AABB scanBox = player.getBoundingBox().inflate(8.0D);

                    List<LesserMiteEntity> nearbyMites = serverLevel.getEntitiesOfClass(LesserMiteEntity.class, scanBox);
                    if (!nearbyMites.isEmpty() && profile.discoverSpecies("the_summoner:lesser_mite")) {
                        player.sendSystemMessage(Component.literal(
                                "§d[Demonólogo] §fNova espécie catalogada: §bÁcaro Menor §7(Abra o Grimório com F)!"
                        ));
                        dirty = true;
                    }

                    List<SalamanderEntity> nearbySalamanders = serverLevel.getEntitiesOfClass(SalamanderEntity.class, scanBox);
                    if (!nearbySalamanders.isEmpty() && profile.discoverSpecies("the_summoner:salamander")) {
                        player.sendSystemMessage(Component.literal(
                                "§d[Demonólogo] §fNova espécie catalogada: §6Salamandra §7(Abra o Grimório com F)!"
                        ));
                        dirty = true;
                    }
                }

                if (profile.hasDemon()) {
                    int maxMana = profile.getMaxMana();
                    if (profile.getMana() < maxMana) {
                        // Sifão Etéreo: +1 Mana/s extra por cada Ácaro Menor infuso
                        int baseRegen = profile.hasAnyInfused() ? 3 : 2;
                        int siphonBonus = profile.getInfusedLesserMiteCount();
                        profile.setMana(Math.min(maxMana, profile.getMana() + baseRegen + siphonBonus));
                        dirty = true;
                    }

                    for (BoundDemon demon : profile.getBoundDemons()) {
                        if (demon.isInfused()) {
                            if (demon.getHealth() < demon.getMaxHealth()) {
                                demon.setHealth(Math.min(demon.getMaxHealth(), demon.getHealth() + 1.5F));
                                dirty = true;
                            }
                        } else if (demon.getActiveEntityUuid() != null) {
                            Entity active = findEntityAcrossLevels(server, demon.getActiveEntityUuid());
                            if (active instanceof LivingEntity living && living.isAlive()) {
                                if (Math.abs(demon.getHealth() - living.getHealth()) > 0.1F) {
                                    demon.setHealth(living.getHealth());
                                    dirty = true;
                                }
                            }
                        }
                    }

                    if (ModItems.isSummonerItem(player.getMainHandItem()) || ModItems.isSummonerItem(player.getOffhandItem())) {
                        int activeCount = 0;
                        for (BoundDemon d : profile.getBoundDemons()) {
                            if (!d.isInfused()) activeCount++;
                        }
                        String status = activeCount > 0
                                ? (activeCount + "/" + profile.getDemonCount() + " Materializados")
                                : "Todos Infusos";
                        String hud = String.format(
                                "§bMana: %d/%d §8| §dPlenitude: %d/%d §8| §6Conjurações: %d/6 §7[%s]",
                                profile.getMana(),
                                profile.getMaxMana(),
                                profile.getUsedFulfilment(),
                                profile.getFulfilmentLevel(),
                                profile.getDemonCount(),
                                status
                        );
                        player.sendSystemMessage(Component.literal(hud), true);
                    }
                }

                if (dirty) {
                    ModNetworking.syncProfile(player, profile);
                }
            }
        });

        LOGGER.info("The Summoner v0.4.1 (Ritual de Pentáculo, Plenitude & Ácaro Menor) inicializado com sucesso!");
    }

    @Nullable
    public static Entity findEntityAcrossLevels(@Nullable MinecraftServer server, @Nullable UUID uuid) {
        if (server == null || uuid == null) return null;
        for (ServerLevel level : server.getAllLevels()) {
            Entity entity = level.getEntity(uuid);
            if (entity != null) {
                return entity;
            }
        }
        return null;
    }
}
