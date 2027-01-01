package com.atomy;
import com.atomy.network.AtomyNetwork;
import com.atomy.registry.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
@Mod(Atomy.MOD_ID)
public class Atomy {
 public static final String MOD_ID="atomy";
 public Atomy(){
  IEventBus bus=FMLJavaModLoadingContext.get().getModEventBus();
  AtomyBlocks.BLOCKS.register(bus);AtomyItems.ITEMS.register(bus);
  AtomyBlockEntities.BLOCK_ENTITIES.register(bus);AtomyEntities.ENTITIES.register(bus);AtomyTabs.TABS.register(bus);
  AtomyNetwork.register();
 }
}