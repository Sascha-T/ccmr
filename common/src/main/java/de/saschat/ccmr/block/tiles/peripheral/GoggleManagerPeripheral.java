package de.saschat.ccmr.block.tiles.peripheral;

import dan200.computercraft.api.lua.LuaException;
import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.IPeripheral;
import de.saschat.ccmr.block.tiles.GoggleManagerTile;
import de.saschat.ccmr.lua.AbstractHolomentProvider;
import de.saschat.ccmr.mixedreality.HolomentRegistry;
import de.saschat.ccmr.mixedreality.PlayerHolomentManager;
import de.saschat.ccmr.mixedreality.ServerHolomentManager;
import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

public class GoggleManagerPeripheral extends AbstractHolomentProvider implements IPeripheral {
    GoggleManagerTile tile;
    Direction direction;
    public GoggleManagerPeripheral(BlockEntity blockEntity, Direction direction) {
        this.tile = (GoggleManagerTile) blockEntity;
        this.direction = direction;
    }

    @Override
    public String getType() {
        return "goggle_manager";
    }
    @Override
    public boolean equals(@Nullable IPeripheral iPeripheral) {
        return Objects.equals(this, iPeripheral);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (GoggleManagerPeripheral) obj;
        return Objects.equals(this.tile, that.tile);
    }

    @Override
    public ServerPlayer getUser() {
        return tile.getPlayer();
    }

    private void checkAttached() throws LuaException {
        if(tile.getPlayer() == null) throw new LuaException("No connected player");
    }

}
