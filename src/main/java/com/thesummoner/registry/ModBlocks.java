package com.thesummoner.registry;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.block.SummoningLeatherBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.sounds.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {

    public static final Identifier SUMMONING_LEATHER_ID =
            Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "summoning_leather");

    public static final ResourceKey<Block> SUMMONING_LEATHER_KEY =
            ResourceKey.create(Registries.BLOCK, SUMMONING_LEATHER_ID);

    public static final Block SUMMONING_LEATHER = Registry.register(
            BuiltInRegistries.BLOCK,
            SUMMONING_LEATHER_ID,
            new SummoningLeatherBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_BROWN)
                            .strength(0.35F)
                            .sound(net.minecraft.world.level.block.Blocks.WHITE_WOOL.defaultBlockState().getSoundType())
                            .noOcclusion()
                            .setId(SUMMONING_LEATHER_KEY)
            )
    );

    public static void registerBlocks() {
        TheSummonerMod.LOGGER.info("Blocos de The Summoner registrados.");
    }
}
