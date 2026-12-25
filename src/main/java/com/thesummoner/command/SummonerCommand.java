package com.thesummoner.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.BoundDemon;
import com.thesummoner.data.DemonSpeciesRegistry;
import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.data.SummonerProfile;
import com.thesummoner.network.ModNetworking;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class SummonerCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("summoner")
                .then(Commands.literal("status")
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
                            player.sendSystemMessage(Component.literal("§6=== Grimório do Invocador ==="));
                            player.sendSystemMessage(Component.literal(
                                    "§dPlenitude (Fulfilment): §f" + profile.getUsedFulfilment() + " / " + profile.getFulfilmentLevel()
                                            + " §8| §bMana: §f" + profile.getMana() + "/" + profile.getMaxMana()
                            ));
                            if (!profile.hasDemon()) {
                                player.sendSystemMessage(Component.literal("§7Demônios Vinculados: §cNenhum"));
                            } else {
                                var demons = profile.getBoundDemons();
                                for (int i = 0; i < demons.size(); i++) {
                                    BoundDemon d = demons.get(i);
                                    player.sendSystemMessage(Component.literal(
                                            "§6[" + (i + 1) + "] §f" + d.getName()
                                                    + " §7(Nv." + d.getLevel() + " • Classe " + d.getDemonClass() + ")"
                                                    + " §8| §aHP: §f" + String.format("%.1f/%.1f", d.getHealth(), d.getMaxHealth())
                                                    + " §8| §e" + (d.isInfused() ? "Infuso" : "Materializado")
                                    ));
                                }
                            }
                            return 1;
                        }))
                .then(Commands.literal("release")
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
                            if (!profile.hasDemon()) {
                                player.sendSystemMessage(Component.literal("§cVocê não possui nenhum demônio vinculado."));
                                return 0;
                            }
                            for (BoundDemon demon : profile.getBoundDemons()) {
                                if (demon.getActiveEntityUuid() != null) {
                                    Entity e = TheSummonerMod.findEntityAcrossLevels(ctx.getSource().getServer(), demon.getActiveEntityUuid());
                                    if (e != null) {
                                        e.discard();
                                    }
                                }
                            }
                            int count = profile.getDemonCount();
                            profile.releaseAllDemons();
                            SummonerDataManager.saveProfile(player.getUUID());
                            ModNetworking.syncProfile(player, profile);
                            player.sendSystemMessage(Component.literal("§eVocê dissolveu seus vínculos e libertou §f" + count + " §edemônio(s) de volta ao Éter."));
                            return 1;
                        })
                        .then(Commands.argument("slot", IntegerArgumentType.integer(1, SummonerProfile.MAX_DEMON_SLOTS))
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
                                    int slot = IntegerArgumentType.getInteger(ctx, "slot");
                                    BoundDemon removed = profile.releaseDemonAt(slot - 1);
                                    if (removed == null) {
                                        player.sendSystemMessage(Component.literal("§cSlot inválido ou vazio."));
                                        return 0;
                                    }
                                    if (removed.getActiveEntityUuid() != null) {
                                        Entity e = TheSummonerMod.findEntityAcrossLevels(ctx.getSource().getServer(), removed.getActiveEntityUuid());
                                        if (e != null) {
                                            e.discard();
                                        }
                                    }
                                    SummonerDataManager.saveProfile(player.getUUID());
                                    ModNetworking.syncProfile(player, profile);
                                    player.sendSystemMessage(Component.literal("§eVocê libertou §6" + removed.getName() + " §ede volta ao Éter."));
                                    return 1;
                                })))
                .then(Commands.literal("discover_all")
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            SummonerProfile profile = SummonerDataManager.getProfile(player.getUUID());
                            for (var entry : DemonSpeciesRegistry.getAll()) {
                                profile.discoverSpecies(entry.id());
                            }
                            SummonerDataManager.saveProfile(player.getUUID());
                            ModNetworking.syncProfile(player, profile);
                            player.sendSystemMessage(Component.literal("§dTodas as espécies do Demonólogo foram catalogadas!"));
                            return 1;
                        }))
        );
    }
}
