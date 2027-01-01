package com.atomy.registry;

import com.atomy.Atomy;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class AtomyTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Atomy.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ATOMY_TAB = TABS.register("atomy_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.atomy"))
                    .icon(() -> new ItemStack(AtomyItems.TSAR_BOMB.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(AtomyItems.URANIUM_INGOT.get());
                        output.accept(AtomyItems.DEPLETED_URANIUM.get());
                        output.accept(AtomyItems.STEEL_INGOT.get());
                        output.accept(AtomyItems.GRAPHITE.get());
                        output.accept(AtomyItems.COPPER_WIRE.get());
                        output.accept(AtomyItems.URANIUM_DUST.get());
                        output.accept(AtomyItems.NUCLEAR_FUEL.get());
                        output.accept(AtomyItems.RAW_URANIUM.get());
                        output.accept(AtomyItems.STEEL_PLATE.get());
                        output.accept(AtomyItems.ENRICHED_URANIUM.get());
                        output.accept(AtomyItems.FUEL_ROD.get());
                        output.accept(AtomyItems.ADVANCED_CIRCUIT.get());
                        output.accept(AtomyItems.ELECTRIC_MOTOR.get());
                        output.accept(AtomyBlocks.REACTOR_CASING_ITEM.get());
                        output.accept(AtomyBlocks.URANIUM_ORE_ITEM.get());
                        output.accept(AtomyBlocks.ORE_CRUSHER_ITEM.get());
                        output.accept(AtomyBlocks.METAL_PRESS_ITEM.get());
                        output.accept(AtomyBlocks.CENTRIFUGE_ITEM.get());
                        output.accept(AtomyBlocks.FUEL_ASSEMBLER_ITEM.get());
                        output.accept(AtomyItems.ATOM_BOMB.get());
                        output.accept(AtomyItems.HYDROGEN_BOMB.get());
                        output.accept(AtomyItems.TSAR_BOMB.get());
                    }).build());
}
