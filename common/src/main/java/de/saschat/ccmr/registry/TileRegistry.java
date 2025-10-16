package de.saschat.ccmr.registry;

import de.saschat.ccmr.CCGlassesMod;
import de.saschat.ccmr.block.tiles.GoggleManagerTile;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class TileRegistry {
    public static final DeferredRegister<BlockEntityType<?>> TILES = DeferredRegister.create(CCGlassesMod.MOD_ID, Registries.BLOCK_ENTITY_TYPE);

    public static final RegistrySupplier<BlockEntityType<GoggleManagerTile>> GOGGLE_MANAGER_TILE = TILES.register("goggle_manager", () -> new BlockEntityType<>(
            GoggleManagerTile::new,
            Set.of(BlockRegistry.GOGGLE_MANAGER_BLOCK.get()),
            null
    ));

    public static void register() {
        TILES.register();
    }
}
