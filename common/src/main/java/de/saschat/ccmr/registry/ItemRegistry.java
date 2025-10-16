package de.saschat.ccmr.registry;

import de.saschat.ccmr.CCGlassesMod;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(CCGlassesMod.MOD_ID, Registries.ITEM);

    public static final RegistrySupplier<BlockItem> GOGGLE_MANAGER_BLOCK_ITEM = ITEMS.register("goggle_manager", () -> new BlockItem(BlockRegistry.GOGGLE_MANAGER_BLOCK.get(),
            new Item.Properties().arch$tab(TabRegistry.MY_TAB)));

    public static void register() {
        ITEMS.register();
    }
}
