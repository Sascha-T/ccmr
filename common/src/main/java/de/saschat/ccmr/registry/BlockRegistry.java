package de.saschat.ccmr.registry;

import de.saschat.ccmr.CCGlassesMod;
import de.saschat.ccmr.block.GoggleManagerBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(CCGlassesMod.MOD_ID, Registries.BLOCK);
    public static final RegistrySupplier<GoggleManagerBlock> GOGGLE_MANAGER_BLOCK = BLOCKS.register("goggle_manager", () -> new GoggleManagerBlock(
            BlockBehaviour.Properties.of()
    ));

    public static void register() {
        BLOCKS.register();
    }
}
