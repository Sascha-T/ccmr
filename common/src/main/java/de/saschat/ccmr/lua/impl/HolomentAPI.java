package de.saschat.ccmr.lua.impl;

import dan200.computercraft.api.lua.ILuaAPI;
import dan200.computercraft.api.pocket.IPocketAccess;
import de.saschat.ccmr.lua.AbstractHolomentProvider;
import net.minecraft.server.level.ServerPlayer;
import org.jspecify.annotations.Nullable;

public class HolomentAPI extends AbstractHolomentProvider implements ILuaAPI {
    @Override
    public String[] getNames() {
        return new String[0];
    }

    @Override
    public @Nullable String getModuleName() {
        return "holoment";
    }

    IPocketAccess pocket;
    public HolomentAPI(IPocketAccess pocket) {
        this.pocket = pocket;
    }

    @Override
    public ServerPlayer getUser() {
        if(pocket.getEntity() instanceof ServerPlayer ply) return ply;
        return null;
    }
}
