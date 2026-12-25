package com.thesummoner.loot;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.SummonerDataManager;
import com.thesummoner.registry.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public class VillageLootInjector {

    public static void register() {
        LootTableEvents.MODIFY_DROPS.register((holder, context, drops) -> {
            var keyOpt = holder.unwrapKey();
            if (keyOpt.isEmpty()) {
                return;
            }

            Identifier tableId = keyOpt.get().identifier();
            if (!tableId.getPath().startsWith("chests/village/")) {
                return;
            }

            ServerLevel serverLevel = context.getLevel();
            Vec3 origin = context.getOptionalParameter(LootContextParams.ORIGIN);
            if (origin == null) {
                return;
            }

            BlockPos chestPos = BlockPos.containing(origin);
            BlockPos villageCenter = serverLevel.findNearestMapStructure(StructureTags.VILLAGE, chestPos, 100, false);
            if (villageCenter == null) {
                return;
            }

            if (SummonerDataManager.tryClaimVillage(serverLevel.dimension(), villageCenter)) {
                drops.add(new ItemStack(ModItems.ORC_SUMMONING_SCROLL, 1));
                TheSummonerMod.LOGGER.info(
                        "Pergaminho de Invocação Orc injetado na vila em {} (baú: {})",
                        villageCenter.toShortString(),
                        tableId
                );
            }
        });
    }
}
