package de.saschat.ccmr.client.render;

import de.saschat.ccmr.mixedreality.ClientHolomentManager;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;

public class MixedReality2DRenderer implements LayeredDraw.Layer {
    @Override
    public void render(GuiGraphics g, DeltaTracker d) {
        ClientHolomentManager.render2D(g, d);
    }
}
