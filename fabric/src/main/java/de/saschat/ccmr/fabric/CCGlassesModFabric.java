package de.saschat.ccmr.fabric;

import de.saschat.ccmr.CCGlassesMod;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.mixin.blockrenderlayer.RenderLayersMixin;

public final class CCGlassesModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        // Run our common setup.
        CCGlassesMod.init();

    }
}
