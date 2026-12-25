package com.thesummoner.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.thesummoner.TheSummonerMod;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SummonerDataManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Map<UUID, SummonerProfile> PROFILES = new ConcurrentHashMap<>();
    private static final Set<String> CLAIMED_VILLAGES = ConcurrentHashMap.newKeySet();
    private static Path storageDir;

    public static void loadServer(MinecraftServer server) {
        PROFILES.clear();
        CLAIMED_VILLAGES.clear();
        storageDir = server.getWorldPath(LevelResource.ROOT).resolve("the_summoner");
        try {
            Files.createDirectories(storageDir);
        } catch (IOException e) {
            TheSummonerMod.LOGGER.error("Falha ao criar pasta de dados de The Summoner", e);
        }
        loadClaimedVillages();
    }

    private static void loadClaimedVillages() {
        if (storageDir == null) return;
        Path file = storageDir.resolve("claimed_villages.json");
        if (Files.exists(file)) {
            try {
                String json = Files.readString(file);
                Type listType = new TypeToken<List<String>>() {}.getType();
                List<String> loaded = GSON.fromJson(json, listType);
                if (loaded != null) {
                    CLAIMED_VILLAGES.addAll(loaded);
                }
            } catch (Exception e) {
                TheSummonerMod.LOGGER.error("Erro ao ler claimed_villages.json", e);
            }
        }
    }

    public static synchronized boolean tryClaimVillage(ResourceKey<Level> dimension, BlockPos villageCenter) {
        String key = dimension.identifier().toString()
                + "@" + villageCenter.getX() + "," + villageCenter.getY() + "," + villageCenter.getZ();
        if (CLAIMED_VILLAGES.add(key)) {
            saveClaimedVillages();
            return true;
        }
        return false;
    }

    public static synchronized void saveClaimedVillages() {
        if (storageDir == null) return;
        Path file = storageDir.resolve("claimed_villages.json");
        try {
            List<String> sorted = new ArrayList<>(CLAIMED_VILLAGES);
            sorted.sort(String::compareTo);
            Files.writeString(file, GSON.toJson(sorted));
        } catch (IOException e) {
            TheSummonerMod.LOGGER.error("Erro ao salvar claimed_villages.json", e);
        }
    }

    public static SummonerProfile getProfile(UUID playerUuid) {
        return PROFILES.computeIfAbsent(playerUuid, SummonerDataManager::loadFromDisk);
    }

    private static SummonerProfile loadFromDisk(UUID playerUuid) {
        if (storageDir == null) {
            SummonerProfile fresh = new SummonerProfile();
            fresh.sanitizeAfterLoad();
            return fresh;
        }
        Path file = storageDir.resolve(playerUuid.toString() + ".json");
        if (Files.exists(file)) {
            try {
                String json = Files.readString(file);
                SummonerProfile loaded = GSON.fromJson(json, SummonerProfile.class);
                if (loaded != null) {
                    loaded.sanitizeAfterLoad();
                    return loaded;
                }
            } catch (Exception e) {
                TheSummonerMod.LOGGER.error("Erro ao ler perfil de Invocador para " + playerUuid, e);
            }
        }
        SummonerProfile fresh = new SummonerProfile();
        fresh.sanitizeAfterLoad();
        return fresh;
    }

    public static void saveProfile(UUID playerUuid) {
        if (storageDir == null) return;
        SummonerProfile profile = PROFILES.get(playerUuid);
        if (profile == null) return;

        Path file = storageDir.resolve(playerUuid.toString() + ".json");
        try {
            Files.writeString(file, GSON.toJson(profile));
        } catch (IOException e) {
            TheSummonerMod.LOGGER.error("Erro ao salvar perfil de Invocador para " + playerUuid, e);
        }
    }

    public static void saveAll() {
        for (UUID uuid : PROFILES.keySet()) {
            saveProfile(uuid);
        }
        saveClaimedVillages();
    }
}
