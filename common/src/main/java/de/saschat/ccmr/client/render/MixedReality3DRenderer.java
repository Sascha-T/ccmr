package de.saschat.ccmr.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import de.saschat.ccmr.mixedreality.ClientHolomentManager;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;

public class MixedReality3DRenderer {
    public void render(PoseStack ps, MultiBufferSource mbs, Camera c) {
        ClientHolomentManager.render3D(ps, mbs, c);
    }
}
