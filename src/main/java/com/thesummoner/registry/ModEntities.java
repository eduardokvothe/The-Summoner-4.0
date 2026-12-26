package com.thesummoner.registry;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.DemonSpeciesRegistry;
import com.thesummoner.entity.EtherDemonEntity;
import java.util.LinkedHashMap;
import java.util.Map;
import com.thesummoner.entity.LesserMiteEntity;
import com.thesummoner.entity.SalamanderEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEntities {

    public static final Identifier LESSER_MITE_ID =
            Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "lesser_mite");

    public static final ResourceKey<EntityType<?>> LESSER_MITE_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, LESSER_MITE_ID);

    public static final EntityType<LesserMiteEntity> LESSER_MITE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            LESSER_MITE_ID,
            EntityType.Builder.of(LesserMiteEntity::new, MobCategory.CREATURE)
                    .sized(0.45F, 0.35F)
                    .build(LESSER_MITE_KEY)
    );

    public static final ResourceKey<EntityType<?>> SALAMANDER_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath("the_summoner", "salamander")
    );

    public static final EntityType<SalamanderEntity> SALAMANDER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            SALAMANDER_KEY,
            EntityType.Builder.of(SalamanderEntity::new, MobCategory.CREATURE)
                    .sized(0.75F, 0.55F)
                    .eyeHeight(0.38F)
                    .fireImmune()
                    .build(SALAMANDER_KEY)
    );

    public static void registerModEntities() {
        FabricDefaultAttributeRegistry.register(SALAMANDER, SalamanderEntity.createAttributes());
    );

    public static final Identifier IMP_DEMON_ID =
            Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "imp_demon");

    public static final ResourceKey<EntityType<?>> IMP_DEMON_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, IMP_DEMON_ID);

    public static final EntityType<SalamanderEntity> IMP_DEMON = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            IMP_DEMON_ID,
            EntityType.Builder.of(SalamanderEntity::new, MobCategory.CREATURE)
                    .sized(0.55F, 0.65F)
                    .fireImmune()
                    .build(IMP_DEMON_KEY)
    );

    public static final Map<String, EntityType<EtherDemonEntity>> ETHER_DEMONS = new LinkedHashMap<>();

    static {
        ether("scarab_mite", 0.5F, 0.6F);
        ether("damsel", 0.6F, 0.8F);
        ether("pyrausta", 0.6F, 0.8F);
        ether("will_o_the_wisp", 0.4F, 0.6F);
        ether("lavellan", 0.5F, 0.6F);
        ether("jackalope", 0.5F, 0.8F);
        ether("kappa", 0.6F, 1.4F);
        ether("baku", 0.8F, 1.1F);
        ether("coatl", 0.7F, 1.2F);
        ether("enfield", 0.8F, 1.3F);
        ether("canid", 0.8F, 1.2F);
        ether("vulpid", 0.7F, 1.1F);
        ether("golem", 1.1F, 2.2F);
    }

    private static void ether(String name, float width, float height) {
        Identifier id = Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, name);
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        ETHER_DEMONS.put("the_summoner:" + name, Registry.register(BuiltInRegistries.ENTITY_TYPE, id,
                EntityType.Builder.<EtherDemonEntity>of(EtherDemonEntity::new, MobCategory.CREATURE)
                        .sized(width, height)
                        .build(key)));
    }

    public static void registerEntities() {
        ETHER_DEMONS.forEach((species, type) -> {
            FabricDefaultAttributeRegistry.register(type,
                    EtherDemonEntity.createAttributes(DemonSpeciesRegistry.getById(species).demonClass()));
            SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PathfinderMob::checkMobSpawnRules);
            BiomeModifications.addSpawn(
                    BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_JUNGLE)),
                    MobCategory.CREATURE, type, 2, 1, 1);
        });

        FabricDefaultAttributeRegistry.register(LESSER_MITE, LesserMiteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SALAMANDER, SalamanderEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(IMP_DEMON, SalamanderEntity.createAttributes());

        SpawnPlacements.register(
                LESSER_MITE,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PathfinderMob::checkMobSpawnRules
        );

        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_FOREST)
                        .or(BiomeSelectors.tag(BiomeTags.IS_JUNGLE)),
                MobCategory.CREATURE,
                LESSER_MITE,
                10,
                1,
                3
        );

        SpawnPlacements.register(
                SALAMANDER,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PathfinderMob::checkMobSpawnRules
        );

        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_SAVANNA)
                        .or(BiomeSelectors.tag(BiomeTags.IS_BADLANDS))
                        .or(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BASALT_DELTAS)),
                MobCategory.CREATURE,
                SALAMANDER,
                8,
                1,
                2
        );
    }
}
