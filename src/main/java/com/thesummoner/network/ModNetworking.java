package com.thesummoner.network;

import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.data.SummonerProfile;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.phys.Vec3;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ModNetworking {

    public static void registerPayloads() {
        PayloadTypeRegistry.clientboundPlay().register(SyncSummonerProfilePayload.TYPE, SyncSummonerProfilePayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(RequestSyncProfilePayload.TYPE, RequestSyncProfilePayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(CastSpellPayload.TYPE, CastSpellPayload.CODEC);
    }

    private static final Map<UUID, Long> LAST_CAST = new HashMap<>();

    private static void cast(ServerPlayer player, int spell) {
        if ((spell != 0 && spell != 1) || player.isSpectator() || !player.isAlive()
                || !(player.level() instanceof ServerLevel level)) {
            return;
        }
        long now = level.getServer().getTickCount();
        Long last = LAST_CAST.get(player.getUUID());
        if (last != null && now >= last && now - last < 20) {
            return;
        }
        SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
        int cost = spell == 0 ? 10 : 15;
        if (!player.hasInfiniteMaterials() && !profile.consumeMana(cost)) {
            player.sendOverlayMessage(Component.literal("§cMana insuficiente (" + cost + "). Vincule um demônio para ter mana."));
            return;
        }
        LAST_CAST.put(player.getUUID(), now);
        if (spell == 0) {
            Vec3 dir = player.getLookAngle();
            SmallFireball fireball = new SmallFireball(level, player, dir);
            fireball.setPos(player.getX() + dir.x, player.getEyeY() - 0.1D, player.getZ() + dir.z);
            level.addFreshEntity(fireball);
            level.playSound(null, player.blockPosition(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 0.8F, 1.0F);
        } else {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));
            level.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.8F, 1.4F);
        }
        SummonerDataManager.saveProfile(player.getUUID());
        syncProfile(player, profile);
    }

    public static void registerServerReceivers() {
        ServerPlayNetworking.registerGlobalReceiver(CastSpellPayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() -> cast(player, payload.spell()));
        });

        ServerPlayNetworking.registerGlobalReceiver(RequestSyncProfilePayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
                syncProfile(player, profile);
            });
        });
    }

    public static void syncProfile(ServerPlayer player, SummonerProfile profile) {
        if (ServerPlayNetworking.canSend(player, SyncSummonerProfilePayload.TYPE)) {
            ServerPlayNetworking.send(player, SyncSummonerProfilePayload.fromProfile(profile));
        }
    }
}
