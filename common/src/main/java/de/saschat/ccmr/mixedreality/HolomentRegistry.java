package de.saschat.ccmr.mixedreality;

import de.saschat.ccmr.mixedreality.holoment.AbstractHoloment;
import de.saschat.ccmr.mixedreality.holoment.base.BaseHolomentProvider;
import net.minecraft.resources.ResourceLocation;

import java.util.*;
import java.util.function.Supplier;

public class HolomentRegistry {
    private HolomentRegistry() {}
    private static final Map<ResourceLocation, Supplier<AbstractHoloment>> HOLOMENT_FACTORIES = new HashMap<>();
    private static final Map<Class<?>, ResourceLocation> COUNTER_ASSOCIATION = new HashMap<>();
    private static boolean frozen = false;
    public static void load() {
        if(!frozen) {
            frozen = true;
            for (HolomentProvider hp : getProviders()) {
                for (Map.Entry<ResourceLocation, Supplier<AbstractHoloment>> x : hp.getHoloments().entrySet()) {
                    HOLOMENT_FACTORIES.put(x.getKey(), x.getValue());
                    COUNTER_ASSOCIATION.put(x.getValue().get().getClass(), x.getKey());
                }
            }
        }
    }

    private static List<HolomentProvider> getProviders() {
        List<HolomentProvider> list = new ArrayList<>();
        for (HolomentProvider holomentProvider : ServiceLoader.load(HolomentProvider.class)) {
            list.add(holomentProvider);
        }
        list.add(new BaseHolomentProvider());
        return list;
    }

    public static Collection<ResourceLocation> getIds() {
        return HOLOMENT_FACTORIES.keySet();
    }

    public static Supplier<AbstractHoloment> getHoloment(ResourceLocation id) {
        return HOLOMENT_FACTORIES.get(id);
    }

    public static ResourceLocation getType(AbstractHoloment hm) {
        return COUNTER_ASSOCIATION.get(hm.getClass());
    }

    public interface HolomentProvider {
        public Map<ResourceLocation, Supplier<AbstractHoloment>> getHoloments();
    }
}
