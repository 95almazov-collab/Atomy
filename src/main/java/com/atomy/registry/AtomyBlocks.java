package com.atomy.registry;

import com.atomy.Atomy;
import com.atomy.block.IndustrialMachineBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AtomyBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Atomy.MOD_ID);

    private static BlockBehaviour.Properties metal() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL)
                .strength(5.0F, 8.0F).sound(SoundType.METAL).requiresCorrectToolForDrops();
    }

    public static final RegistryObject<Block> REACTOR_CASING = BLOCKS.register("reactor_casing",
            () -> new Block(metal()));
    public static final RegistryObject<Item> REACTOR_CASING_ITEM = AtomyItems.ITEMS.register("reactor_casing",
            () -> new BlockItem(REACTOR_CASING.get(), new Item.Properties()));

    public static final RegistryObject<Block> URANIUM_ORE = BLOCKS.register("uranium_ore",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
                    .strength(3.5F, 3.0F).requiresCorrectToolForDrops()));
    public static final RegistryObject<Item> URANIUM_ORE_ITEM = AtomyItems.ITEMS.register("uranium_ore",
            () -> new BlockItem(URANIUM_ORE.get(), new Item.Properties()));

    public static final RegistryObject<Block> ORE_CRUSHER = BLOCKS.register("ore_crusher",
            () -> new IndustrialMachineBlock(metal(), AtomyItems.RAW_URANIUM::get,
                    AtomyItems.URANIUM_DUST::get, 2));
    public static final RegistryObject<Item> ORE_CRUSHER_ITEM = AtomyItems.ITEMS.register("ore_crusher",
            () -> new BlockItem(ORE_CRUSHER.get(), new Item.Properties()));

    public static final RegistryObject<Block> METAL_PRESS = BLOCKS.register("metal_press",
            () -> new IndustrialMachineBlock(metal(), AtomyItems.STEEL_INGOT::get,
                    AtomyItems.STEEL_PLATE::get, 2));
    public static final RegistryObject<Item> METAL_PRESS_ITEM = AtomyItems.ITEMS.register("metal_press",
            () -> new BlockItem(METAL_PRESS.get(), new Item.Properties()));

    public static final RegistryObject<Block> CENTRIFUGE = BLOCKS.register("centrifuge",
            () -> new IndustrialMachineBlock(metal(), AtomyItems.URANIUM_DUST::get,
                    AtomyItems.ENRICHED_URANIUM::get, 1));
    public static final RegistryObject<Item> CENTRIFUGE_ITEM = AtomyItems.ITEMS.register("centrifuge",
            () -> new BlockItem(CENTRIFUGE.get(), new Item.Properties()));

    public static final RegistryObject<Block> FUEL_ASSEMBLER = BLOCKS.register("fuel_assembler",
            () -> new IndustrialMachineBlock(metal(), AtomyItems.ENRICHED_URANIUM::get,
                    AtomyItems.FUEL_ROD::get, 1));
    public static final RegistryObject<Item> FUEL_ASSEMBLER_ITEM = AtomyItems.ITEMS.register("fuel_assembler",
            () -> new BlockItem(FUEL_ASSEMBLER.get(), new Item.Properties()));
}