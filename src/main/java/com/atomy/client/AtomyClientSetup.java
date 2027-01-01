package com.atomy.client;
import com.atomy.Atomy;
import com.atomy.registry.AtomyEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid=Atomy.MOD_ID,bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public class AtomyClientSetup {
 @SubscribeEvent
 public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event){
  event.registerEntityRenderer(AtomyEntities.NUCLEAR_ROCKET.get(),ThrownItemRenderer::new);
 }
}