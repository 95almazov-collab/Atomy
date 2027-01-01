package com.atomy.network;
import com.atomy.Atomy;
import com.atomy.client.ClientBlastEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import java.util.Optional;
import java.util.function.Supplier;
public final class AtomyNetwork {
 private static final String PROTOCOL="1";
 private static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation(Atomy.MOD_ID,"main"),()->PROTOCOL,PROTOCOL::equals,PROTOCOL::equals);
 private static boolean registered;
 private AtomyNetwork(){}
 public static void register(){
  if(registered)return;registered=true;
  CHANNEL.registerMessage(0,BlastVisualPacket.class,BlastVisualPacket::encode,BlastVisualPacket::decode,BlastVisualPacket::handle,Optional.of(NetworkDirection.PLAY_TO_CLIENT));
 }
 public static void sendBlast(ServerLevel level,BlockPos pos,float strength){
  double x=pos.getX()+0.5D,y=pos.getY()+0.5D,z=pos.getZ()+0.5D;
  CHANNEL.send(PacketDistributor.NEAR.with(()->new PacketDistributor.TargetPoint(x,y,z,192.0D,level.dimension())),new BlastVisualPacket(pos,strength));
 }
 private record BlastVisualPacket(BlockPos pos,float strength){
  private static void encode(BlastVisualPacket packet,FriendlyByteBuf buffer){buffer.writeBlockPos(packet.pos);buffer.writeFloat(packet.strength);}
  private static BlastVisualPacket decode(FriendlyByteBuf buffer){return new BlastVisualPacket(buffer.readBlockPos(),buffer.readFloat());}
  private static void handle(BlastVisualPacket packet,Supplier<NetworkEvent.Context> supplier){
   NetworkEvent.Context context=supplier.get();
   context.enqueueWork(()->DistExecutor.unsafeRunWhenOn(Dist.CLIENT,()->()->ClientBlastEffects.trigger(packet.pos,packet.strength)));
   context.setPacketHandled(true);
  }
 }
}