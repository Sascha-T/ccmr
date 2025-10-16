package de.saschat.ccmr.mixedreality.holoment.base.two;

import dan200.computercraft.api.lua.LuaFunction;
import de.saschat.ccmr.CCGlassesMod;
import de.saschat.ccmr.mixedreality.holoment.Abstract2DHoloment;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class RectangleHoloment extends Abstract2DHoloment {
    int width, height, color;
    @Override
    public void render(GuiGraphics g, DeltaTracker d) {
        g.fill(x, y, x + width, y + height, color);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        super.read(buf);
        width = buf.readInt();
        height = buf.readInt();
        color = buf.readInt();
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        super.write(buf);
        buf.writeInt(width);
        buf.writeInt(height);
        buf.writeInt(color);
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
    public void setColor(int color) {
        this.color = color;
        setDirty();
    }



    @Override
    public ResourceLocation name() {
        return CCGlassesMod.location("2d_rectangle");
    }
}
