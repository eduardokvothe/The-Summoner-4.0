package com.thesummoner.registry;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.DemonSpeciesRegistry;
import com.thesummoner.entity.EtherDemonEntity;
import java.util.LinkedHashMap;
import java.util.Map;
import com.thesummoner.entity.LesserMiteEntity;
import com.thesummoner.entity.OrcEntity;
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

    public static final Identifier SALAMANDER_ID =
            Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "salamander");

    public static final ResourceKey<EntityType<?>> SALAMANDER_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, SALAMANDER_ID);

    public static final EntityType<SalamanderEntity> SALAMANDER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            SALAMANDER_ID,
            EntityType.Builder.of(SalamanderEntity::new, MobCategory.CREATURE)
                    .sized(0.65F, 0.45F)
                    .eyeHeight(0.3F)
                    .fireImmune()
                    .build(SALAMANDER_KEY)
    );

    public static final Identifier IMP_DEMON_ID =
            Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "imp_demon");

    public static final ResourceKey<EntityType<?>> IMP_DEMON_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, IMP_DEMON_ID);

    public static final EntityType<SalamanderEntity> IMP_DEMON = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            IMP_DEMON_ID,
            EntityType.Builder.of(SalamanderEntity::new, MobCategory.CREATURE)
                    .sized(0.65F, 0.45F)
                    .eyeHeight(0.3F)
                    .fireImmune()
                    .build(IMP_DEMON_KEY)
    );

    public static final Map<String, EntityType<EtherDemonEntity>> ETHER_DEMONS = new LinkedHashMap<>();

    static {
        ether("scarab_mite", 0.5F, 0.4F);
        ether("damsel", 0.8F, 0.6F);
        ether("pyrausta", 0.7F, 0.6F);
        ether("will_o_the_wisp", 0.35F, 0.55F);
        ether("lavellan", 0.55F, 0.5F);
        ether("jackalope", 0.5F, 0.7F);
        ether("kappa", 0.9F, 1.0F);
        ether("baku", 0.9F, 0.9F);
        ether("coatl", 1.1F, 0.9F);
        ether("enfield", 0.8F, 1.1F);
        ether("canid", 1.0F, 1.3F);
        ether("vulpid", 0.7F, 0.9F);
        ether("golem", 1.2F, 2.2F);
        ether("gorgon", 0.8F, 1.6F);
        ether("gryphon", 1.6F, 1.8F);
        ether("wyvern", 2.0F, 2.4F);
        ether("phoenix", 0.9F, 1.3F);
    }

    public static final EntityType<OrcEntity> ORC_WARRIOR = orc("orc_warrior");
    public static final EntityType<OrcEntity> ORC_ARCHER = orc("orc_archer");
    public static final EntityType<OrcEntity> ORC_SHAMAN = orc("orc_shaman");

    private static EntityType<OrcEntity> orc(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, name);
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id,
                EntityType.Builder.<OrcEntity>of(OrcEntity::new, MobCategory.CREATURE)
                        .sized(0.9F, 2.2F)
                        .eyeHeight(1.95F)
                        .build(key));
    }

    private static void registerOrc(EntityType<OrcEntity> type, OrcEntity.Kind kind, int weight) {
        FabricDefaultAttributeRegistry.register(type, OrcEntity.createAttributes(kind));
        SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PathfinderMob::checkMobSpawnRules);
        // Grupos de 1 a 3: sozinhos ou em bando.
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(BiomeTags.IS_JUNGLE)
                        .or(BiomeSelectors.tag(BiomeTags.IS_SAVANNA))
                        .or(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.PLAINS)),
                MobCategory.CREATURE, type, weight, 1, 3);
    }

    private static void ether(String name, float width, float height) {
        Identifier id = Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, name);
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        ETHER_DEMONS.put("the_summoner:" + name, Registry.register(BuiltInRegistries.ENTITY_TYPE, id,
                EntityType.Builder.<EtherDemonEntity>of(EtherDemonEntity::new, MobCategory.CREATURE)
                        .sized(width, height)
                        .eyeHeight(height * 0.75F)
                        .build(key)));
    }

    public static void registerEntities() {
        registerOrc(ORC_WARRIOR, OrcEntity.Kind.WARRIOR, 5);
        registerOrc(ORC_ARCHER, OrcEntity.Kind.ARCHER, 3);
        registerOrc(ORC_SHAMAN, OrcEntity.Kind.SHAMAN, 2);

        ETHER_DEMONS.forEach((species, type) -> {
            FabricDefaultAttributeRegistry.register(type,
                    EtherDemonEntity.createAttributes(DemonSpeciesRegistry.getById(species).demonClass()));
            SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PathfinderMob::checkMobSpawnRules);
            // Os demonios grandes e raros aparecem longe das florestas comuns.
            var biomes = switch (species) {
                case "the_summoner:gryphon", "the_summoner:wyvern", "the_summoner:gorgon" ->
                        BiomeSelectors.tag(BiomeTags.IS_MOUNTAIN);
                case "the_summoner:phoenix" -> BiomeSelectors.tag(BiomeTags.IS_BADLANDS);
                default -> BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_JUNGLE));
            };
            int weight = switch (species) {
                case "the_summoner:gryphon", "the_summoner:wyvern", "the_summoner:gorgon", "the_summoner:phoenix" -> 1;
                default -> 2;
            };
            BiomeModifications.addSpawn(biomes, MobCategory.CREATURE, type, weight, 1, 1);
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
