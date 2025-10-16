package de.saschat.ccmr.network;

import de.saschat.ccmr.CCGlassesMod;
import de.saschat.ccmr.mixedreality.ClientHolomentManager;
import de.saschat.ccmr.mixedreality.HolomentRegistry;
import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import dev.architectury.networking.NetworkManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.*;
import java.util.function.Supplier;

public class ClientboundHolomentPacket {
    public static final ResourceLocation ID = CCGlassesMod.location("holoment");
    public Map<UUID, AbstractHoloment> holoments;
    public boolean shouldClear;

    public ClientboundHolomentPacket(Map<UUID, AbstractHoloment> holoments, boolean shouldClear) {
        this.holoments = holoments;
        this.shouldClear = shouldClear;
    }

    public ClientboundHolomentPacket() {
        this.holoments = new HashMap<>();
        this.shouldClear = false;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(shouldClear);
        buf.writeInt(holoments.size());
        for (Map.Entry<UUID, AbstractHoloment> holoment : holoments.entrySet()) {
            buf.writeResourceLocation(holoment.getValue().name());
            buf.writeUUID(holoment.getKey());
            holoment.getValue().write(buf);
        }
    }

    public void apply(FriendlyByteBuf buf, NetworkManager.PacketContext context) {
        if (buf.readBoolean())
            ClientHolomentManager.clear();

        int count = buf.readInt();
        for (int i = 0; i < count; i++) {
            ResourceLocation holo = buf.readResourceLocation();

            AbstractHoloment abstractHoloment = null;
            UUID identifier = buf.readUUID();

            if ((abstractHoloment = ClientHolomentManager.getHoloment(identifier)) == null) {
                Supplier<AbstractHoloment> supplier = HolomentRegistry.getHoloment(holo);
                if (supplier == null) {
                    throw new RuntimeException("Holoment " + holo.toString() + " not found on client.");
                }
                abstractHoloment = supplier.get();
                abstractHoloment.setUUID(identifier);
            }
            abstractHoloment.read(buf);

            ClientHolomentManager.addHoloment(identifier, abstractHoloment);
        }

    }
}
