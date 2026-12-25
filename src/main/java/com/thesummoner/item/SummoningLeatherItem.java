package com.thesummoner.item;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.BoundDemon;
import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.data.SummonerProfile;
import com.thesummoner.network.ModNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class SummoningLeatherItem extends BlockItem {

    public SummoningLeatherItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer) || !(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        SummonerProfile profile = SummonerDataManager.getProfile(serverPlayer.getUUID());
        if (!profile.hasDemon()) {
            serverPlayer.sendSystemMessage(Component.literal(
                    "§eEstenda o Couro de Invocação no chão e use um §6Pergaminho de Invocação Orc §esobre o pentáculo para vincular seu primeiro demônio."
            ));
            return InteractionResult.FAIL;
        }

        // Uso no ar: se houver demônios materializados no campo, permite recolhê-los de emergência para a consciência
        if (profile.hasAnyMaterialized()) {
            int recalled = recallAllDemons(
                    serverPlayer,
                    serverLevel,
                    profile,
                    serverPlayer.getX(),
                    serverPlayer.getY() + 0.5D,
                    serverPlayer.getZ()
            );
            serverPlayer.sendSystemMessage(Component.literal(
                    "§bRecolhimento de emergência concluído: §f" + recalled + " §bconjuração(ões) foram infundidas de volta à sua consciência!"
            ));
            return InteractionResult.SUCCESS;
        }

        serverPlayer.sendSystemMessage(Component.literal(
                "§eEstenda o Couro de Invocação no chão (clique direito em um bloco) para abrir o pentáculo e materializar suas conjurações."
        ));
        return InteractionResult.PASS;
    }

    public static int recallAllDemons(ServerPlayer serverPlayer, ServerLevel serverLevel, SummonerProfile profile,
                                      double fallbackX, double fallbackY, double fallbackZ) {
        int recalledCount = 0;
        for (BoundDemon demon : profile.getBoundDemons()) {
            if (!demon.isInfused()) {
                if (demon.getActiveEntityUuid() != null) {
                    Entity found = TheSummonerMod.findEntityAcrossLevels(serverLevel.getServer(), demon.getActiveEntityUuid());
                    if (found instanceof LivingEntity living && living.isAlive()) {
                        demon.setHealth(living.getHealth());
                        if (living.level() instanceof ServerLevel entityLevel) {
                            entityLevel.sendParticles(
                                    ParticleTypes.END_ROD,
                                    living.getX(),
                                    living.getY() + 0.35D,
                                    living.getZ(),
                                    20,
                                    0.25D,
                                    0.25D,
                                    0.25D,
                                    0.06D
                            );
                        }
                        living.discard();
                    }
                }
                demon.setInfused(true);
                demon.setActiveEntityUuid(null);
                recalledCount++;
            }
        }

        if (recalledCount > 0) {
            profile.addSpellExperience(5);
            SummonerDataManager.saveProfile(serverPlayer.getUUID());
            ModNetworking.syncProfile(serverPlayer, profile);
            serverLevel.sendParticles(ParticleTypes.END_ROD, fallbackX, fallbackY, fallbackZ, 18, 0.3D, 0.3D, 0.3D, 0.05D);
            serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.BEACON_DEACTIVATE, SoundSource.PLAYERS, 0.85F, 1.3F);
        }
        return recalledCount;
    }
}
