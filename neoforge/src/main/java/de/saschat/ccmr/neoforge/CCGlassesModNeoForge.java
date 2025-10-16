package de.saschat.ccmr.neoforge;

import de.saschat.ccmr.CCGlassesMod;
import de.saschat.ccmr.client.CCGlassesClientMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

@Mod(CCGlassesMod.MOD_ID)
public final class CCGlassesModNeoForge {
    public CCGlassesModNeoForge(IEventBus modBus) {
        // Run our common setup.
        CCGlassesMod.init();

        modBus.addListener(this::registerLayers);
    }

    private void registerLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(CCGlassesMod.location("mixedreality"), CCGlassesClientMod.GUI);
    }
}
