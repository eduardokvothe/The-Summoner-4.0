package com.thesummoner.client;

import com.thesummoner.data.BoundDemon;
import com.thesummoner.network.SyncSummonerProfilePayload;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class ClientSummonerCache {

    private static int fulfilmentLevel = 5;
    private static int xpPoints = 0;
    private static int mana = 0;
    private static int maxMana = 0;

    private static final List<BoundDemon> BOUND_DEMONS = new ArrayList<>();
    private static final Set<String> DISCOVERED_SPECIES = new LinkedHashSet<>();

    public static void reset() {
        fulfilmentLevel = 5;
        xpPoints = 0;
        mana = 0;
        maxMana = 0;
        BOUND_DEMONS.clear();
        DISCOVERED_SPECIES.clear();
    }

    public static void update(SyncSummonerProfilePayload payload) {
        fulfilmentLevel = payload.fulfilmentLevel();
        xpPoints = payload.xpPoints();
        mana = payload.mana();
        maxMana = payload.maxMana();

        BOUND_DEMONS.clear();
        BOUND_DEMONS.addAll(payload.boundDemons());

        DISCOVERED_SPECIES.clear();
        DISCOVERED_SPECIES.addAll(payload.discoveredSpecies());
        for (BoundDemon d : BOUND_DEMONS) {
            if (d.getSpecies() != null) {
                DISCOVERED_SPECIES.add(d.getSpecies());
            }
        }
    }

    public static int getFulfilmentLevel() { return fulfilmentLevel; }
    public static int getXpPoints() { return xpPoints; }
    public static int getMana() { return mana; }
    public static int getMaxMana() { return maxMana; }

    public static boolean hasDemon() {
        return !BOUND_DEMONS.isEmpty();
    }

    public static List<BoundDemon> getBoundDemons() {
        return List.copyOf(BOUND_DEMONS);
    }

    public static int getDemonCount() {
        return BOUND_DEMONS.size();
    }

    @Nullable
    public static BoundDemon getDemon(int index) {
        if (index < 0 || index >= BOUND_DEMONS.size()) return null;
        return BOUND_DEMONS.get(index);
    }

    public static int getUsedFulfilment() {
        int total = 0;
        for (BoundDemon d : BOUND_DEMONS) {
            total += d.getDemonClass();
        }
        return total;
    }

    public static int getRemainingFulfilment() {
        return Math.max(0, fulfilmentLevel - getUsedFulfilment());
    }

    public static int getInfusedLesserMiteCount() {
        int count = 0;
        for (BoundDemon d : BOUND_DEMONS) {
            if (d.isInfused() && "the_summoner:lesser_mite".equals(d.getSpecies())) {
                count++;
            }
        }
        return count;
    }

    public static boolean isDiscovered(String speciesId) {
        return DISCOVERED_SPECIES.contains(speciesId);
    }

    public static int getDiscoveredCount() {
        return DISCOVERED_SPECIES.size();
    }
}
