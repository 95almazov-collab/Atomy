package com.atomy.client;
import com.atomy.Atomy;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid=Atomy.MOD_ID,value=Dist.CLIENT,bus=Mod.EventBusSubscriber.Bus.FORGE)
public final class ClientBlastEffects {
 private static int flashTicks;
 private static float flashStrength;
 private ClientBlastEffects(){}
 public static void trigger(BlockPos pos,float strength){
  Minecraft mc=Minecraft.getInstance();if(mc.player==null||mc.level==null)return;
  double distance=Math.sqrt(mc.player.distanceToSqr(pos.getX()+0.5D,pos.getY()+0.5D,pos.getZ()+0.5D));
  float attenuation=Math.max(0.0F,1.0F-(float)distance/192.0F);if(attenuation<=0)return;
  flashTicks=24;flashStrength=Math.max(flashStrength,Math.min(1.0F,strength*attenuation));
 }
 @SubscribeEvent public static void onRenderOverlay(RenderGuiOverlayEvent.Post event){
  if(flashTicks<=0||event.getOverlay()!=VanillaGuiOverlay.CROSSHAIR.type())return;
  float fade=flashTicks/24.0F;int alpha=Math.min(190,(int)(flashStrength*fade*210.0F));
  if(alpha>0)event.getGuiGraphics().fill(0,0,event.getWindow().getGuiScaledWidth(),event.getWindow().getGuiScaledHeight(),(alpha<<24)|0x00FFFFFF);
 }
 @SubscribeEvent public static void onCamera(ViewportEvent.ComputeCameraAngles event){
  if(flashTicks<=0)return;float fade=flashTicks/24.0F;
  float shake=(float)Math.sin(flashTicks*2.1D)*1.7F*flashStrength*fade;
  event.setYaw(event.getYaw()+shake);event.setPitch(event.getPitch()-shake*0.7F);
 }
 @SubscribeEvent public static void onClientTick(TickEvent.ClientTickEvent event){
  if(event.phase==TickEvent.Phase.END&&flashTicks>0){flashTicks--;if(flashTicks==0)flashStrength=0.0F;}
 }
}