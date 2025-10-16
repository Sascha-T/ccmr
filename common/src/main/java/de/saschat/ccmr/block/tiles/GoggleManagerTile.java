package de.saschat.ccmr.block.tiles;

import de.saschat.ccmr.registry.TileRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class GoggleManagerTile extends BlockEntity {
    public GoggleManagerTile(BlockPos blockPos, BlockState blockState) {
        super(TileRegistry.GOGGLE_MANAGER_TILE.get(), blockPos, blockState);
    }

    UUID player;

    @Override
    protected void saveAdditional(CompoundTag compoundTag, HolderLookup.Provider provider) {
        if (player != null)
            compoundTag.putUUID("Player", player);
        super.saveAdditional(compoundTag, provider);
    }

    @Override
    protected void loadAdditional(CompoundTag compoundTag, HolderLookup.Provider provider) {
        if (compoundTag.hasUUID("Player"))
            player = compoundTag.getUUID("Player");

        super.loadAdditional(compoundTag, provider);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        CompoundTag update = new CompoundTag();
        if (player != null) update.putUUID("Player", player);
        return update;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public ServerPlayer getPlayer() {
        if (level instanceof ServerLevel server && player != null) {
            return (ServerPlayer) server.getPlayerByUUID(player);
        }
        return null;
    }

    public void setPlayer(UUID uuid) {
        this.player = uuid;
    }
}
