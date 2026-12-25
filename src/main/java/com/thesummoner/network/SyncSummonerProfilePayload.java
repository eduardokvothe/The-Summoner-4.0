package com.thesummoner.network;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.data.BoundDemon;
import com.thesummoner.data.SummonerProfile;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public record SyncSummonerProfilePayload(
        int fulfilmentLevel,
        int xpPoints,
        int mana,
        int maxMana,
        List<BoundDemon> boundDemons,
        List<String> discoveredSpecies
) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<SyncSummonerProfilePayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "sync_profile"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncSummonerProfilePayload> CODEC =
            StreamCodec.of(SyncSummonerProfilePayload::write, SyncSummonerProfilePayload::read);

    public static SyncSummonerProfilePayload fromProfile(SummonerProfile profile) {
        List<BoundDemon> copies = new ArrayList<>(profile.getBoundDemons().size());
        for (BoundDemon d : profile.getBoundDemons()) {
            BoundDemon copy = new BoundDemon(
                    d.getSpecies(),
                    d.getName(),
                    d.getDemonClass(),
                    d.getHealth(),
                    d.getMaxHealth(),
                    d.isInfused()
            );
            copy.setLevel(d.getLevel());
            copy.setXp(d.getXp());
            copies.add(copy);
        }
        return new SyncSummonerProfilePayload(
                profile.getFulfilmentLevel(),
                profile.getXpPoints(),
                profile.getMana(),
                profile.getMaxMana(),
                copies,
                new ArrayList<>(profile.getDiscoveredSpecies())
        );
    }

    private static void write(RegistryFriendlyByteBuf buf, SyncSummonerProfilePayload payload) {
        buf.writeInt(payload.fulfilmentLevel);
        buf.writeInt(payload.xpPoints);
        buf.writeInt(payload.mana);
        buf.writeInt(payload.maxMana);

        buf.writeInt(payload.boundDemons.size());
        for (BoundDemon d : payload.boundDemons) {
            buf.writeUtf(d.getSpecies());
            buf.writeUtf(d.getName());
            buf.writeInt(d.getDemonClass());
            buf.writeInt(d.getLevel());
            buf.writeInt(d.getXp());
            buf.writeFloat(d.getHealth());
            buf.writeFloat(d.getMaxHealth());
            buf.writeBoolean(d.isInfused());
        }

        buf.writeInt(payload.discoveredSpecies.size());
        for (String species : payload.discoveredSpecies) {
            buf.writeUtf(species);
        }
    }

    private static SyncSummonerProfilePayload read(RegistryFriendlyByteBuf buf) {
        int fulfilmentLevel = buf.readInt();
        int xpPoints = buf.readInt();
        int mana = buf.readInt();
        int maxMana = buf.readInt();

        int demonCount = buf.readInt();
        List<BoundDemon> demons = new ArrayList<>(demonCount);
        for (int i = 0; i < demonCount; i++) {
            String species = buf.readUtf();
            String name = buf.readUtf();
            int demonClass = buf.readInt();
            int level = buf.readInt();
            int xp = buf.readInt();
            float health = buf.readFloat();
            float maxHealth = buf.readFloat();
            boolean infused = buf.readBoolean();

            BoundDemon demon = new BoundDemon(species, name, demonClass, health, maxHealth, infused);
            demon.setLevel(level);
            demon.setXp(xp);
            demons.add(demon);
        }

        int count = buf.readInt();
        List<String> discovered = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            discovered.add(buf.readUtf());
        }

        return new SyncSummonerProfilePayload(
                fulfilmentLevel,
                xpPoints,
                mana,
                maxMana,
                demons,
                discovered
        );
    }

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
