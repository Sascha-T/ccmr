package de.saschat.ccmr.mixedreality;

import com.mojang.blaze3d.vertex.PoseStack;
import de.saschat.ccmr.mixedreality.holoment.Abstract2DHoloment;
import de.saschat.ccmr.mixedreality.holoment.Abstract3DHoloment;
import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;

import java.util.*;

public class ClientHolomentManager {
    private static Map<UUID, AbstractHoloment> HOLOMENTS = new HashMap<>();

    public static void clear() {
        HOLOMENTS.clear();
    }
    public static void addHoloment(UUID holoment, AbstractHoloment add) {
        HOLOMENTS.put(holoment ,add);
    }




    // todo add error tracking?
    public static void render2D(GuiGraphics g, DeltaTracker d) {
        for (AbstractHoloment holoment : HOLOMENTS.values()) {
            if (holoment instanceof Abstract2DHoloment two) two.render(g, d);
        }
    }
    public static void render3D(PoseStack ps, MultiBufferSource mbs, Camera c) {
        for (AbstractHoloment holoment : HOLOMENTS.values()) {
            if (holoment instanceof Abstract3DHoloment three) three.render(ps, mbs, c);
        }
    }

    public static AbstractHoloment getHoloment(UUID identifier) {
        return HOLOMENTS.get(identifier);
    }
}
