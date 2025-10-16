package de.saschat.ccmr.mixedreality.holoment.base;

import de.saschat.ccmr.mixedreality.HolomentRegistry;
import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import de.saschat.ccmr.mixedreality.holoment.base.two.RectangleHoloment;
import de.saschat.ccmr.mixedreality.holoment.base.two.TextureHoloment;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class BaseHolomentProvider implements HolomentRegistry.HolomentProvider {
    private static List<Supplier<AbstractHoloment>> ret = List.of(
            RectangleHoloment::new,
            TextureHoloment::new
    );
    @Override
    public Map<ResourceLocation, Supplier<AbstractHoloment>> getHoloments() {
        Map<ResourceLocation, Supplier<AbstractHoloment>> x = new HashMap<>();
        for (Supplier<AbstractHoloment> s : ret) {
            x.put(s.get().name(), s);
        }
        return x;
    }
}
