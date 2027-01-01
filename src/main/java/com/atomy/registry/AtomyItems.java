package com.atomy.registry;

import com.atomy.Atomy;
import com.atomy.item.FictionalChargeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AtomyItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Atomy.MOD_ID);

    public static final RegistryObject<Item> URANIUM_INGOT = ITEMS.register("uranium_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEPLETED_URANIUM = ITEMS.register("depleted_uranium",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STEEL_INGOT = ITEMS.register("steel_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GRAPHITE = ITEMS.register("graphite",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COPPER_WIRE = ITEMS.register("copper_wire",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> URANIUM_DUST = ITEMS.register("uranium_dust",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NUCLEAR_FUEL = ITEMS.register("nuclear_fuel",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ATOM_BOMB = ITEMS.register("atom_bomb",
            () -> new FictionalChargeItem(12.0F, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> HYDROGEN_BOMB = ITEMS.register("hydrogen_bomb",
            () -> new FictionalChargeItem(24.0F, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> TSAR_BOMB = ITEMS.register("tsar_bomb",
            () -> new FictionalChargeItem(36.0F, new Item.Properties().stacksTo(1)));
}
