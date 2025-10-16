package de.saschat.ccmr.mixedreality.holoment;

import dan200.computercraft.api.lua.LuaFunction;
import de.saschat.ccmr.mixedreality.ServerHolomentManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public sealed abstract class AbstractHoloment permits Abstract2DHoloment, Abstract3DHoloment {
    private UUID uuid = UUID.randomUUID();
    public abstract void read(FriendlyByteBuf buf);
    public abstract void write(FriendlyByteBuf buf);
    public abstract ResourceLocation name();

    public void setUUID(UUID uuid) {
        this.uuid = uuid;
    }
    public UUID getUUID() {
        return uuid;
    }
    @LuaFunction
    public void setDirty() {
        ServerHolomentManager.dirty(uuid);
    }

    @LuaFunction("getUUID")
    public String luaGetUUID() {
        return uuid.toString();
    }
}
