package com.thesummoner.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface SummonableDemon {

    void setOwner(@Nullable Player player);

    @Nullable
    UUID getOwnerUUID();

    boolean isTamed();

    boolean isOwnedBy(Player player);

    @Nullable
    ServerPlayer getServerOwner();

    boolean isStaying();

    void setStaying(boolean staying);

    String getSpeciesId();
}
