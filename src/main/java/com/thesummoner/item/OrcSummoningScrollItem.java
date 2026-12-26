package com.thesummoner.item;

import com.thesummoner.data.DemonSpeciesRegistry;
import com.thesummoner.block.SummoningLeatherBlock;
import com.thesummoner.data.BoundDemon;
import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.data.SummonerProfile;
import com.thesummoner.entity.LesserMiteEntity;
import com.thesummoner.entity.SalamanderEntity;
import com.thesummoner.entity.SummonableDemon;
import com.thesummoner.network.ModNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class OrcSummoningScrollItem extends Item {

    public OrcSummoningScrollItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer) || !(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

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

        BoundDemon bound = profile.bindDemon(species, demonName, demonClass, maxHp, maxHp, false);
        Mob entity = SummoningLeatherBlock.spawnDemonEntity(
                serverLevel,
                serverPlayer,
                bound,
                serverPlayer.getX() + 1.1D,
                serverPlayer.getY(),
                serverPlayer.getZ() + 1.1D
        );
        if (entity != null) {
            bound.setActiveEntityUuid(entity.getUUID());
        }

        profile.addSpellExperience(25);
        SummonerDataManager.saveProfile(serverPlayer.getUUID());
        ModNetworking.syncProfile(serverPlayer, profile);

        serverLevel.sendParticles(ParticleTypes.PORTAL, serverPlayer.getX() + 1.1D, serverPlayer.getY() + 0.5D, serverPlayer.getZ() + 1.1D, 40, 0.4D, 0.4D, 0.4D, 0.15D);
        if (summonMite) {
            serverLevel.sendParticles(ParticleTypes.ENCHANT, serverPlayer.getX() + 1.1D, serverPlayer.getY() + 0.4D, serverPlayer.getZ() + 1.1D, 25, 0.3D, 0.3D, 0.3D, 0.05D);
        } else {
            serverLevel.sendParticles(ParticleTypes.FLAME, serverPlayer.getX() + 1.1D, serverPlayer.getY() + 0.4D, serverPlayer.getZ() + 1.1D, 20, 0.3D, 0.3D, 0.3D, 0.05D);
        }
        serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1.0F, 0.85F);

        serverPlayer.sendSystemMessage(Component.literal(
                "§5'Di rah go mai lo fa lo go rah lo...' §aUm orbe azul irrompe e §6" + demonName + " §7(" + speciesLabel + ") §avincula-se à sua alma!"
        ));

        if (!serverPlayer.getAbilities().instabuild) {
            stack.shrink(1);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (player.level().isClientSide() || !(player instanceof ServerPlayer serverPlayer) || !(player.level() instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        if (!(target instanceof SummonableDemon wildDemon)) {
            return InteractionResult.PASS;
        }

        if (wildDemon.isTamed()) {
            serverPlayer.sendSystemMessage(Component.literal("§eEste demônio já está vinculado a um Invocador."));
            return InteractionResult.FAIL;
        }

        if (target instanceof SalamanderEntity orcDemon && orcDemon.isOrcBound()) {
            serverPlayer.sendSystemMessage(Component.literal("§cEste demônio está ligado a um Orc. O vínculo precisa ser rompido primeiro."));
            return InteractionResult.FAIL;
        }

        String species = wildDemon.getSpeciesId();
        var entry = DemonSpeciesRegistry.getById(species);
        if (entry == null) {
            return InteractionResult.PASS;
        }
        boolean isMite = species.equals("the_summoner:lesser_mite");
        int demonClass = entry.demonClass();
        String speciesLabel = entry.name() + " (Classe " + demonClass + ")";
        String baseName = isMite ? "Ácaro" : species.equals("the_summoner:salamander") ? "Ignatius" : entry.name();

        SummonerProfile profile = SummonerDataManager.getProfile(serverPlayer.getUUID());
        if (profile.getDemonCount() >= SummonerProfile.MAX_DEMON_SLOTS) {
            serverPlayer.sendSystemMessage(Component.literal(
                    "§cLimite máximo de " + SummonerProfile.MAX_DEMON_SLOTS + " demônios vinculados atingido!"
            ));
            return InteractionResult.FAIL;
        }

        if (!profile.canBindDemon(demonClass)) {
            serverPlayer.sendSystemMessage(Component.literal(
                    String.format(
                            "§cPlenitude insuficiente para capturar %s! Necessário: %d | Disponível: %d/%d.",
                            speciesLabel,
                            demonClass,
                            profile.getRemainingFulfilment(),
                            profile.getFulfilmentLevel()
                    )
            ));
            return InteractionResult.FAIL;
        }

        float healthRatio = target.getHealth() / target.getMaxHealth();
        double captureChance = isMite
                ? Math.min(1.0D, Math.max(0.80D, 1.35D - healthRatio * 0.5D))
                : Math.min(0.95D, Math.max(0.35D, 1.15D - healthRatio));

        if (serverLevel.getRandom().nextDouble() <= captureChance) {
            String demonName = profile.generateDefaultDemonName(species, baseName);
            wildDemon.setOwner(serverPlayer);
            target.setCustomName(Component.literal((isMite ? "§b" : "§6") + demonName));
            target.setCustomNameVisible(true);

            BoundDemon bound = profile.bindDemon(species, demonName, demonClass, target.getHealth(), target.getMaxHealth(), false);
            bound.setActiveEntityUuid(target.getUUID());
            profile.addSpellExperience(35);
            SummonerDataManager.saveProfile(serverPlayer.getUUID());
            ModNetworking.syncProfile(serverPlayer, profile);

            serverLevel.sendParticles(ParticleTypes.WITCH, target.getX(), target.getY() + 0.4D, target.getZ(), 35, 0.3D, 0.3D, 0.3D, 0.1D);
            serverLevel.playSound(null, target.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.9F, 1.2F);
            serverPlayer.sendSystemMessage(Component.literal(
                    "§aHarnessing concluído! §6" + demonName + " §7(" + speciesLabel + ") §afoi vinculado ao seu pentáculo."
            ));

            if (!serverPlayer.getAbilities().instabuild) {
                stack.shrink(1);
            }
        } else {
            serverLevel.sendParticles(ParticleTypes.SMOKE, target.getX(), target.getY() + 0.4D, target.getZ(), 20, 0.3D, 0.3D, 0.3D, 0.05D);
            serverLevel.playSound(null, target.blockPosition(), SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 0.8F, 0.9F);
            serverPlayer.sendSystemMessage(Component.literal(
                    String.format("§cO demônio resistiu ao vínculo! (Chance atual: %.0f%% — enfraqueça-o primeiro!)", captureChance * 100)
            ));
        }
        return InteractionResult.SUCCESS;
    }
}
