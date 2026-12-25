package com.thesummoner.data;

import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class BoundDemon {

    private String species;
    private String name;
    private int demonClass;
    private int level = 1;
    private int xp = 0;
    private float health;
    private float maxHealth;
    private boolean infused = true;

    @Nullable
    private transient UUID activeEntityUuid;

    public BoundDemon() {
    }

    public BoundDemon(String species, String name, int demonClass, float currentHp, float maxHp, boolean infused) {
        this.species = species;
        this.name = name;
        this.demonClass = demonClass;
        this.level = 1;
        this.xp = 0;
        this.maxHealth = maxHp;
        this.health = Math.max(1.0F, Math.min(maxHp, currentHp));
        this.infused = infused;
    }

    public void sanitize() {
        if (this.species == null || this.species.isBlank()) {
            this.species = "the_summoner:salamander";
        }
        if ("the_summoner:mite".equals(this.species)) {
            this.species = "the_summoner:lesser_mite";
        }
        if (this.name == null || this.name.isBlank()) {
            this.name = "the_summoner:lesser_mite".equals(this.species) ? "Ácaro" : "Ignatius";
        }
        if (this.demonClass < 1) {
            this.demonClass = "the_summoner:lesser_mite".equals(this.species) ? 1 : 2;
        }
        if (this.level < 1) {
            this.level = 1;
        }
        this.maxHealth = SummonerProfile.calculateMaxHealthForSpecies(this.species, this.level);
        if (this.health <= 0.0F || this.health > this.maxHealth) {
            this.health = this.maxHealth;
        }
    }

    public boolean addExperience(int amount) {
        int prevLevel = this.level;
        this.xp += amount;
        while (this.xp >= 100 && this.level < 50) {
            this.xp -= 100;
            this.level++;
            this.maxHealth = SummonerProfile.calculateMaxHealthForSpecies(this.species, this.level);
            this.health = this.maxHealth;
        }
        return this.level > prevLevel;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDemonClass() {
        return demonClass;
    }

    public void setDemonClass(int demonClass) {
        this.demonClass = demonClass;
    }

    public int getLevel() {
        return Math.max(1, level);
    }

    public void setLevel(int level) {
        this.level = Math.max(1, level);
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public float getHealth() {
        return health;
    }

    public void setHealth(float health) {
        this.health = Math.max(1.0F, Math.min(this.maxHealth, health));
    }

    public float getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(float maxHealth) {
        this.maxHealth = maxHealth;
    }

    public boolean isInfused() {
        return infused;
    }

    public void setInfused(boolean infused) {
        this.infused = infused;
    }

    @Nullable
    public UUID getActiveEntityUuid() {
        return activeEntityUuid;
    }

    public void setActiveEntityUuid(@Nullable UUID activeEntityUuid) {
        this.activeEntityUuid = activeEntityUuid;
    }
}
