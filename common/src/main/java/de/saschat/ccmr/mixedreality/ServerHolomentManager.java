package de.saschat.ccmr.mixedreality;

import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;

import java.io.*;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

public class ServerHolomentManager {
    private ServerHolomentManager() {
    }

    private static List<PlayerHolomentManager> players = new LinkedList<>();

    public static PlayerHolomentManager get(ServerPlayer player) {
        synchronized (players) {
            for (PlayerHolomentManager playerHolomentManager : players) {
                if (playerHolomentManager.getPlayer() == player) return playerHolomentManager;
            }
            PlayerHolomentManager mgr = loadHoloments(player);
            players.add(mgr);
            return mgr;
        }
    }

    public static void tick(MinecraftServer server) {
        synchronized (players) {
            for (PlayerHolomentManager playerHolomentManager : players) {
                playerHolomentManager.tick(server);
            }
        }
    }

    public static void join(ServerPlayer serverPlayer) {
        get(serverPlayer); // side effects lol
    }

    public static void quit(ServerPlayer serverPlayer) {
        PlayerHolomentManager playerHolomentManager = get(serverPlayer);
        saveHoloments(serverPlayer);
        synchronized (players) {
            players.remove(playerHolomentManager);
        }
    }

    public static void dirty(UUID uuid) {
        synchronized (players) {
            for (PlayerHolomentManager player : players) {
                if (player.getHoloment(uuid) != null)
                    player.dirty(uuid);
            }
        }
    }

    public static void stopping(MinecraftServer minecraftServer) {
        for (ServerPlayer player : minecraftServer.getPlayerList().getPlayers()) {
            saveHoloments(player);
        }
    }

    private static void saveHoloments(ServerPlayer ply) {
        Path worldPath = ply.server.getWorldPath(LevelResource.ROOT);
        File folder = new File(worldPath.toFile(), "holoments");
        folder.mkdirs();
        File data = new File(folder, ply.getStringUUID() + ".dat");

        try {
            FileOutputStream fos = new FileOutputStream(data);
            FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
            PlayerHolomentManager x = get(ply);

            buf.writeInt(x.getHoloments().size());
            for (UUID holoment : x.getHoloments()) {
                AbstractHoloment actualMent = x.getHoloment(holoment);
                ResourceLocation type = HolomentRegistry.getType(actualMent);
                buf.writeResourceLocation(type);
                buf.writeUUID(holoment);
                actualMent.write(buf);
            }

            fos.write(buf.array());
            fos.flush();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static PlayerHolomentManager loadHoloments(ServerPlayer ply) {
        PlayerHolomentManager hm = new PlayerHolomentManager(ply);

        Path worldPath = ply.server.getWorldPath(LevelResource.ROOT);
        File folder = new File(worldPath.toFile(), "holoments");
        folder.mkdirs();
        File data = new File(folder, ply.getStringUUID() + ".dat");

        try {
            if (data.exists())
                try {
                    FileInputStream fos = new FileInputStream(data);
                    FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.copiedBuffer(fos.readAllBytes()));
                    fos.close();

                    int count = buf.readInt();
                    for (int i = 0; i < count; i++) {
                        ResourceLocation res = buf.readResourceLocation();
                        UUID uuid = buf.readUUID();

                        AbstractHoloment hmX = HolomentRegistry.getHoloment(res).get();
                        hmX.read(buf);
                        hmX.setUUID(uuid);

                        hm.addHoloment(uuid, hmX);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            hm.setNeedUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            hm = new PlayerHolomentManager(ply);
        }
        return hm;
    }
}
