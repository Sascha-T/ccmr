package de.saschat.ccmr.block;

import com.mojang.serialization.MapCodec;
import de.saschat.ccmr.block.tiles.GoggleManagerTile;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class GoggleManagerBlock extends BaseEntityBlock {
    public GoggleManagerBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(GoggleManagerBlock::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new GoggleManagerTile(blockPos, blockState);
    }
    @Override
    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    } // potentially implement one probe tooltip

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult) {
        GoggleManagerTile tile = (GoggleManagerTile) level.getBlockEntity(blockPos);
        tile.setPlayer(player.getUUID());
        if(!level.isClientSide) {
            player.sendSystemMessage(Component.translatable("block.ccmr.bind"));
        }
        return InteractionResult.PASS;
    }
}
