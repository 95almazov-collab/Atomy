package com.atomy;

import com.atomy.registry.AtomyBlocks;
import com.atomy.registry.AtomyItems;
import com.atomy.registry.AtomyTabs;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Atomy.MOD_ID)
public class Atomy {
    public static final String MOD_ID = "atomy";

    public Atomy() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        AtomyBlocks.BLOCKS.register(bus);
        AtomyItems.ITEMS.register(bus);
        AtomyTabs.TABS.register(bus);
    }
}
