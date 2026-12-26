package com.thesummoner.block;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.BoundDemon;
import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.data.SummonerProfile;
import com.thesummoner.entity.EtherDemonEntity;
import com.thesummoner.entity.LesserMiteEntity;
import com.thesummoner.entity.SalamanderEntity;
import com.thesummoner.entity.SummonableDemon;
import com.thesummoner.item.OrcSummoningScrollItem;
import com.thesummoner.item.SummoningLeatherItem;
import com.thesummoner.network.ModNetworking;
import com.thesummoner.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayList;
import java.util.List;

public class SummoningLeatherBlock extends Block {

    protected static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 1.0D, 16.0D);

    public SummoningLeatherBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                          Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.getItem() instanceof OrcSummoningScrollItem) {
            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer) || !(level instanceof ServerLevel serverLevel)) {
                return InteractionResult.SUCCESS;
            }
            return performPentacleBindingRitual(serverPlayer, serverLevel, pos, stack);
        }

        if (stack.isEmpty()) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hitResult) {
        if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer) || !(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        SummonerProfile profile = SummonerDataManager.getProfile(serverPlayer.getUUID());
        if (!profile.hasDemon()) {
            serverPlayer.sendSystemMessage(Component.literal(
                    "§eVocê ainda não possui demônios vinculados. Use um §6Pergaminho de Invocação Orc §esobre o pentáculo estendido para realizar o ritual."
            ));
            return InteractionResult.FAIL;
        }

        // Shift + Clique direito no couro estendido: alterna entre Aguardar posição e Seguir para todas as conjurações materializadas
        if (serverPlayer.isShiftKeyDown()) {
            List<Mob> materializedMobs = new ArrayList<>();
            for (BoundDemon demon : profile.getBoundDemons()) {
                if (!demon.isInfused() && demon.getActiveEntityUuid() != null) {
                    Entity found = TheSummonerMod.findEntityAcrossLevels(serverLevel.getServer(), demon.getActiveEntityUuid());
                    if (found instanceof Mob mob && found instanceof SummonableDemon && mob.isAlive()) {
                        materializedMobs.add(mob);
                    }
                }
            }

            if (materializedMobs.isEmpty()) {
                serverPlayer.sendSystemMessage(Component.literal("§eNenhuma conjuração está materializada no momento para alterar postura."));
                return InteractionResult.FAIL;
            }

            boolean anyFollowing = false;
            for (Mob mob : materializedMobs) {
                if (mob instanceof SummonableDemon sd && !sd.isStaying()) {
                    anyFollowing = true;
                    break;
                }
            }
            boolean newStaying = anyFollowing;
            for (Mob mob : materializedMobs) {
                if (mob instanceof SummonableDemon sd) {
                    sd.setStaying(newStaying);
                    mob.getNavigation().stop();
                }
            }

            spawnPentacleRingParticles(serverLevel, pos);
            serverLevel.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.PLAYERS, 0.85F, newStaying ? 0.9F : 1.3F);
            serverPlayer.sendSystemMessage(Component.literal(
                    newStaying
                            ? "§eTodas as conjurações materializadas (" + materializedMobs.size() + ") agora estão aguardando posição."
                            : "§aTodas as conjurações materializadas (" + materializedMobs.size() + ") voltaram a seguir você."
            ));
            return InteractionResult.SUCCESS;
        }

        // Clique direito com a mão livre no couro estendido:
        // Materializa todos os demônios infusos sobre o pentáculo (5 Mana por conjuração)
        // OU recolhe todos de volta à consciência caso já estejam materializados
        if (profile.hasAnyInfused()) {
            int summonedCount = 0;
            boolean outOfMana = false;
            double cx = pos.getX() + 0.5D;
            double cy = pos.getY() + 0.1D;
            double cz = pos.getZ() + 0.5D;

            List<BoundDemon> demons = profile.getBoundDemons();
            for (int i = 0; i < demons.size(); i++) {
                BoundDemon demon = demons.get(i);
                if (!demon.isInfused()) continue;

                if (!profile.consumeMana(5)) {
                    outOfMana = true;
                    break;
                }

                double angle = (Math.PI * 2.0D * summonedCount) / Math.max(1, demons.size());
                double radius = demons.size() > 1 ? 0.35D : 0.0D;
                double sx = cx + Math.cos(angle) * radius;
                double sz = cz + Math.sin(angle) * radius;

                Mob entity = spawnDemonEntity(serverLevel, serverPlayer, demon, sx, cy, sz);
                if (entity != null) {
                    demon.setInfused(false);
                    demon.setActiveEntityUuid(entity.getUUID());
                    profile.addSpellExperience(5);
                    summonedCount++;
                }
            }

            if (summonedCount == 0) {
                serverPlayer.sendSystemMessage(Component.literal("§cMana insuficiente para abrir o pentáculo (necessário: 5 Mana por conjuração)."));
                return InteractionResult.FAIL;
            }

            SummonerDataManager.saveProfile(serverPlayer.getUUID());
            ModNetworking.syncProfile(serverPlayer, profile);

            spawnPentacleRingParticles(serverLevel, pos);
            serverLevel.playSound(null, pos, SoundEvents.ILLUSIONER_CAST_SPELL, SoundSource.PLAYERS, 0.95F, 1.15F);

            if (outOfMana) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "§dO pentáculo brilha e materializa §f" + summonedCount + " §dconjuração(ões), mas sua Mana acabou antes de chamar o restante!"
                ));
            } else {
                serverPlayer.sendSystemMessage(Component.literal(
                        "§dO pentáculo brilha em violeta e materializa §f" + summonedCount + " §dconjuração(ões) sobre o couro!"
                ));
            }
            return InteractionResult.SUCCESS;
        }

        // Todos os demônios vinculados já estão materializados -> recolher e infundir de volta à consciência
        int recalled = SummoningLeatherItem.recallAllDemons(
                serverPlayer, serverLevel, profile, pos.getX() + 0.5D, pos.getY() + 0.15D, pos.getZ() + 0.5D
        );
        spawnPentacleRingParticles(serverLevel, pos);
        serverPlayer.sendSystemMessage(Component.literal(
                "§bInfusão concluída: §f" + recalled + " §bconjuração(ões) retornaram à sua consciência para descansar e regenerar vida."
        ));
        return InteractionResult.SUCCESS;
    }

    private InteractionResult performPentacleBindingRitual(ServerPlayer serverPlayer, ServerLevel serverLevel, BlockPos pos, ItemStack scrollStack) {
        SummonerProfile profile = SummonerDataManager.getProfile(serverPlayer.getUUID());

        boolean summonMite = serverPlayer.isShiftKeyDown();
        String species = summonMite ? "the_summoner:lesser_mite" : "the_summoner:salamander";
        int demonClass = summonMite ? 1 : 2;
        String speciesLabel = summonMite ? "Ácaro Menor (Classe 1)" : "Salamandra (Classe 2)";
        String baseName = summonMite ? "Ácaro" : "Ignatius";

        if (profile.getDemonCount() >= SummonerProfile.MAX_DEMON_SLOTS) {
            serverPlayer.sendSystemMessage(Component.literal(
                    "§cLimite máximo de " + SummonerProfile.MAX_DEMON_SLOTS + " demônios vinculados atingido!"
            ));
            return InteractionResult.FAIL;
        }

        if (!profile.canBindDemon(demonClass)) {
            serverPlayer.sendSystemMessage(Component.literal(
                    String.format(
                            "§cPlenitude insuficiente para vincular %s! Necessário: %d | Disponível: %d/%d (Ocupado: %d).",
                            speciesLabel,
                            demonClass,
                            profile.getRemainingFulfilment(),
                            profile.getFulfilmentLevel(),
                            profile.getUsedFulfilment()
                    )
            ));
            return InteractionResult.FAIL;
        }

        String demonName = profile.generateDefaultDemonName(species, baseName);
        float maxHp = SummonerProfile.calculateMaxHealthForSpecies(species, 1);

        double cx = pos.getX() + 0.5D;
        double cy = pos.getY() + 0.1D;
        double cz = pos.getZ() + 0.5D;

        BoundDemon bound = profile.bindDemon(species, demonName, demonClass, maxHp, maxHp, false);
        Mob entity = spawnDemonEntity(serverLevel, serverPlayer, bound, cx, cy, cz);
        if (entity != null) {
            bound.setActiveEntityUuid(entity.getUUID());
        }

        // Bônus de +35 XP Arcano ao realizar ritual sobre o pentáculo estendido
        profile.addSpellExperience(35);
        SummonerDataManager.saveProfile(serverPlayer.getUUID());
        ModNetworking.syncProfile(serverPlayer, profile);

        spawnPentacleRingParticles(serverLevel, pos);
        serverLevel.playSound(null, pos, SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1.0F, 0.9F);
        serverLevel.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.7F, 1.25F);

        serverPlayer.sendSystemMessage(Component.literal(
                "§5✦ Ritual do Pentáculo concluído! §6" + demonName + " §7(" + speciesLabel + ") §avinculou-se à sua alma (+35 XP Arcano)!"
        ));

        if (!serverPlayer.getAbilities().instabuild) {
            scrollStack.shrink(1);
        }
        return InteractionResult.SUCCESS;
    }

    public static Mob spawnDemonEntity(ServerLevel level, ServerPlayer owner, BoundDemon demon, double x, double y, double z) {
        Mob mob;
        String colorPrefix;
        if ("the_summoner:lesser_mite".equals(demon.getSpecies())) {
            LesserMiteEntity mite = new LesserMiteEntity(ModEntities.LESSER_MITE, level);
            mite.setOwner(owner);
            mob = mite;
            colorPrefix = "§b";
        } else if (ModEntities.ETHER_DEMONS.containsKey(demon.getSpecies())) {
            EtherDemonEntity ether = new EtherDemonEntity(ModEntities.ETHER_DEMONS.get(demon.getSpecies()), level);
            ether.setOwner(owner);
            mob = ether;
            colorPrefix = "§d";
        } else {
            SalamanderEntity salamander = new SalamanderEntity(ModEntities.SALAMANDER, level);
            salamander.setOwner(owner);
            mob = salamander;
            colorPrefix = "§6";
        }

        mob.setPos(x, y, z);
        var maxHpAttr = mob.getAttribute(Attributes.MAX_HEALTH);
        if (maxHpAttr != null) {
            maxHpAttr.setBaseValue(demon.getMaxHealth());
        }
        mob.setHealth(Math.min(demon.getMaxHealth(), demon.getHealth()));
        mob.setCustomName(Component.literal(colorPrefix + demon.getName()));
        mob.setCustomNameVisible(true);
        level.addFreshEntity(mob);
        return mob;
    }

    public static void spawnPentacleRingParticles(ServerLevel level, BlockPos pos) {
        double cx = pos.getX() + 0.5D;
        double cy = pos.getY() + 0.14D;
        double cz = pos.getZ() + 0.5D;

        for (int i = 0; i < 24; i++) {
            double angle = (Math.PI * 2.0D * i) / 24.0D;
            double px = cx + Math.cos(angle) * 0.58D;
            double pz = cz + Math.sin(angle) * 0.58D;
            level.sendParticles(ParticleTypes.WITCH, px, cy, pz, 1, 0.02D, 0.04D, 0.02D, 0.01D);
            if (i % 2 == 0) {
                level.sendParticles(ParticleTypes.PORTAL, px, cy + 0.1D, pz, 1, 0.05D, 0.15D, 0.05D, 0.04D);
            }
        }
        level.sendParticles(ParticleTypes.WITCH, cx, cy + 0.25D, cz, 12, 0.2D, 0.2D, 0.2D, 0.05D);
    }
}
