package com.atomy.registry;

import com.atomy.Atomy;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AtomyTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(ForgeRegistries.Keys.CREATIVE_MODE_TABS, Atomy.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ATOMY_TAB = TABS.register("atomy_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.atomy"))
                    .icon(() -> new ItemStack(AtomyItems.TSAR_BOMB.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(AtomyItems.URANIUM_INGOT.get());
                        output.accept(AtomyItems.DEPLETED_URANIUM.get());
                        output.accept(AtomyItems.ATOM_BOMB.get());
                        output.accept(AtomyItems.HYDROGEN_BOMB.get());
                        output.accept(AtomyItems.TSAR_BOMB.get());
                    }).build());
}
