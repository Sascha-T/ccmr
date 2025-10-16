package de.saschat.ccmr.mixedreality.holoment;

import dan200.computercraft.api.lua.LuaFunction;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.FriendlyByteBuf;

public non-sealed abstract class Abstract2DHoloment extends AbstractHoloment {
    public int x, y;
    public abstract void render(GuiGraphics g, DeltaTracker d);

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

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeInt(x);
        buf.writeInt(y);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        x = buf.readInt();;
        y = buf.readInt();;
    }
}
