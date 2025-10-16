package de.saschat.ccmr;

import dan200.computercraft.api.ComputerCraftAPI;
import dan200.computercraft.api.component.ComputerComponents;
import de.saschat.ccmr.lua.impl.HolomentAPI;
import de.saschat.ccmr.mixedreality.HolomentRegistry;
import de.saschat.ccmr.mixedreality.ServerHolomentManager;
import de.saschat.ccmr.network.ClientboundHolomentPacket;
import de.saschat.ccmr.registry.*;
import dev.architectury.event.events.common.LifecycleEvent;
import dev.architectury.event.events.common.PlayerEvent;
import dev.architectury.event.events.common.TickEvent;
import dev.architectury.networking.NetworkManager;
import net.minecraft.resources.ResourceLocation;

public final class CCGlassesMod {
    public static final String MOD_ID = "ccmr";
    public static void init() {
        HolomentRegistry.load();
        // Write common init code here.
        NetworkManager.registerReceiver(NetworkManager.s2c(), ClientboundHolomentPacket.ID, (a, b) -> new ClientboundHolomentPacket().apply(a,b));

        PlayerEvent.PLAYER_JOIN.register(ServerHolomentManager::join);
        PlayerEvent.PLAYER_QUIT.register(ServerHolomentManager::quit);
        TickEvent.SERVER_POST.register(ServerHolomentManager::tick);
        LifecycleEvent.SERVER_STOPPING.register(ServerHolomentManager::stopping);

        BlockRegistry.register();
        ItemRegistry.register();
        TabRegistry.register();
        TileRegistry.register();
        PeripheralRegistry.register();

        ComputerCraftAPI.registerAPIFactory(computer -> {
            var pocket = computer.getComponent(ComputerComponents.POCKET);
            return pocket == null ? null : new HolomentAPI(pocket);
        });
    }

    public static ResourceLocation location(String text) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, text);
    }
}
