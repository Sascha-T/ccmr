package de.saschat.ccmr.mixedreality;

import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import de.saschat.ccmr.network.ClientboundHolomentPacket;
import dev.architectury.networking.NetworkManager;
import io.netty.buffer.Unpooled;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.*;

public class PlayerHolomentManager {
    private Map<UUID, AbstractHoloment> HOLOMENTS = new HashMap<>();
    private Set<UUID> DIRTY = new HashSet<>();
    private ServerPlayer ply;
    private boolean needClear = false;
    protected PlayerHolomentManager(ServerPlayer player) {
        this.ply = player;
    }

    public void dirty(UUID uuid) {
        synchronized (DIRTY) {
            AbstractHoloment holo = HOLOMENTS.get(uuid);
            if (holo != null) {
                DIRTY.add(uuid);
            } else {
                System.err.println("Holoment " + uuid + " not found on server but marked dirty. Bad code!!!");
            }
        }
    }

    public void addHoloment(UUID uuid, AbstractHoloment holoment) {
        HOLOMENTS.put(uuid, holoment);
        DIRTY.add(uuid);
    }

    public void removeHoloment(UUID uuid) {
        HOLOMENTS.remove(uuid);
        needClear = true;
    }

    public void tick(MinecraftServer server) {
        synchronized (DIRTY) {
            if(DIRTY.isEmpty() && !needClear) return;

            Map<UUID, AbstractHoloment> update = new HashMap<>();
            if(needClear) {
                update.putAll(HOLOMENTS);
            } else {
                for (UUID uuid : DIRTY) {
                    if (HOLOMENTS.containsKey(uuid))
                        update.put(uuid, HOLOMENTS.get(uuid));
                }
            }

            RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), server.registryAccess());
            ClientboundHolomentPacket holo = new ClientboundHolomentPacket(update, needClear);
            holo.encode(buf);
            DIRTY.clear();
            NetworkManager.sendToPlayer(ply, ClientboundHolomentPacket.ID, buf);
            needClear = false;
        }
    }

    public ServerPlayer getPlayer() {
        return ply;
    }

    public AbstractHoloment getHoloment(UUID r) {
        return HOLOMENTS.get(r);
    }

    public Set<UUID> getHoloments() {
        return HOLOMENTS.keySet();
    }

    public void setNeedUpdate() {
        this.needClear = true;
    }
}
