package de.saschat.ccmr.lua;

import dan200.computercraft.api.lua.LuaException;
import dan200.computercraft.api.lua.LuaFunction;
import de.saschat.ccmr.mixedreality.HolomentRegistry;
import de.saschat.ccmr.mixedreality.PlayerHolomentManager;
import de.saschat.ccmr.mixedreality.ServerHolomentManager;
import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

public abstract class AbstractHolomentProvider {
    @LuaFunction
    public AbstractHoloment createHoloment(String name) throws LuaException {
        checkAttached();
        Supplier<AbstractHoloment> supplier = HolomentRegistry.getHoloment(ResourceLocation.parse(name));
        if (supplier == null) throw new LuaException("Holoment type not found");
        AbstractHoloment abstractHoloment = supplier.get();
        PlayerHolomentManager phm = ServerHolomentManager.get(getUser());
        phm.addHoloment(abstractHoloment.getUUID(), abstractHoloment);
        return abstractHoloment;
    }

    @LuaFunction
    public AbstractHoloment getHoloment(String name) throws LuaException {
        checkAttached();
        UUID uuid = null;
        try {
            uuid = UUID.fromString(name);
        } catch (Throwable e) { throw new LuaException("Invalid UUID"); }
        PlayerHolomentManager phm = ServerHolomentManager.get(getUser());
        AbstractHoloment holoment = phm.getHoloment(uuid);
        return holoment;
    }

    @LuaFunction
    public void removeHoloment(String name) throws LuaException {
        checkAttached();
        UUID uuid = null;
        try {
            uuid = UUID.fromString(name);
        } catch (Throwable e) { throw new LuaException("Invalid UUID"); }
        PlayerHolomentManager phm = ServerHolomentManager.get(getUser());
        AbstractHoloment holoment = phm.getHoloment(uuid);
        if(holoment == null) { throw new LuaException("Holoment doesn't exist."); }
        phm.removeHoloment(uuid);
    }

    @LuaFunction
    public Map<Integer, Map<String, String>> getHoloments() throws LuaException {
        checkAttached();
        PlayerHolomentManager phm = ServerHolomentManager.get(getUser());
        Map<Integer, Map<String, String>> holoments = new HashMap<>();
        int i = 1;
        for (UUID holoment : phm.getHoloments()) {
            Map<String, String> string = new HashMap<>();
            string.put("uuid", holoment.toString());
            AbstractHoloment hm = phm.getHoloment(holoment);
            string.put("type", HolomentRegistry.getType(hm).toString());
            holoments.put(i, string);
            i++;
        }
        return holoments;
    }

    public abstract @Nullable ServerPlayer getUser();

    private void checkAttached() throws LuaException {
        if(getUser() == null) throw new LuaException("No player attached.");
    }

}
