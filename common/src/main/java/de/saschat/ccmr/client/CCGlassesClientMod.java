package de.saschat.ccmr.client;

import de.saschat.ccmr.client.render.MixedReality2DRenderer;
import de.saschat.ccmr.client.render.MixedReality3DRenderer;

public class CCGlassesClientMod {
    public static final MixedReality2DRenderer GUI = new MixedReality2DRenderer();
    public static final MixedReality3DRenderer WORLD = new MixedReality3DRenderer();
}
