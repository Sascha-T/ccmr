package de.saschat.ccmr.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import de.saschat.ccmr.client.CCGlassesClientMod;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.*;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

    @Shadow @Final private RenderBuffers renderBuffers;

    @Shadow protected abstract void renderDebug(PoseStack arg, MultiBufferSource arg2, Camera arg3);

    @Redirect(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderDebug(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/Camera;)V"))
    public void render(LevelRenderer instance, PoseStack i1, MultiBufferSource vertexconsumer1, Camera i) {
        CCGlassesClientMod.WORLD.render(i1, vertexconsumer1, i);
        renderDebug(i1, vertexconsumer1, i);
    }
}
