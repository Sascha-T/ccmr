package de.saschat.ccmr.mixedreality.holoment;

import com.mojang.blaze3d.vertex.PoseStack;
import dan200.computercraft.api.lua.LuaFunction;
import net.fabricmc.loader.impl.lib.sat4j.core.Vec;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public non-sealed abstract class Abstract3DHoloment extends AbstractHoloment {
    public int x, y, z;
    public boolean attached;

    public void render(PoseStack ps, MultiBufferSource mbs, Camera c) {
        ps.pushPose();
        if (!attached) {
            Vec3 cam = c.getPosition();
            Vector3d delta = new Vector3d(x - cam.x, y - cam.y, z - cam.z);
            ps.translate(delta.x, delta.y, delta.z);
        }
        render(ps, mbs, c, attached);
        ps.popPose();
    }

    public abstract void render(PoseStack ps, MultiBufferSource mbs, Camera c, boolean bool);

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeInt(x);
        buf.writeInt(y);
        buf.writeInt(z);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        x = buf.readInt();
        y = buf.readInt();
        z = buf.readInt();
    }

    @LuaFunction
    public void setX(int x) {
        this.x = x;
        setDirty();
    }

    @LuaFunction
    public void setY(int y) {
        this.y = y;
        setDirty();
    }

    @LuaFunction
    public void setZ(int z) {
        this.z = z;
        setDirty();
    }

    @LuaFunction
    public void setAttached(boolean attached) {
        this.attached = attached;
    }
}
