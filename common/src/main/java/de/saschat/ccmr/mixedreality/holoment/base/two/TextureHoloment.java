package de.saschat.ccmr.mixedreality.holoment.base.two;

import dan200.computercraft.api.lua.LuaFunction;
import de.saschat.ccmr.CCGlassesMod;
import dev.architectury.platform.Platform;
import net.fabricmc.api.EnvType;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

public class TextureHoloment extends RectangleHoloment {
    private ResourceLocation texture;
    int width, height, u, v;

    @Override
    public void render(GuiGraphics g, DeltaTracker d) {
        g.blit(getTexture(), x, y, u, v, width, height);
    }

    private ResourceLocation getTexture() {
        return Objects.requireNonNullElse(texture, ResourceLocation.withDefaultNamespace(""));
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        super.read(buf);
        width = buf.readInt();
        height = buf.readInt();
        texture = buf.readResourceLocation();
        u = buf.readInt();
        v = buf.readInt();
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        super.write(buf);
        buf.writeInt(width);
        buf.writeInt(height);
        buf.writeResourceLocation(getTexture());
        buf.writeInt(u);
        buf.writeInt(v);
    }

    @LuaFunction
    public void setWidth(int x) {
        this.width = x;
        setDirty();
    }

    @LuaFunction
    public void setHeight(int y) {
        this.height = y;
        setDirty();
    }

    @LuaFunction
    public void setU(int x) {
        this.u = x;
        setDirty();
    }

    @LuaFunction
    public void setV(int x) {
        this.v = x;
        setDirty();
    }


    @LuaFunction
    public void setTexture(String texture) {
        this.texture = ResourceLocation.parse(texture);
        setDirty();
    }

    @Override
    public ResourceLocation name() {
        return CCGlassesMod.location("2d_texture");
    }
}
