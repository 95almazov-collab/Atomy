package com.atomy.item;
import com.atomy.entity.NuclearRocketEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
public class BomberCallerItem extends Item {
 public BomberCallerItem(Properties properties){super(properties);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(player.isShiftKeyDown()){
   if(!level.isClientSide){
    CompoundTag tag=stack.getOrCreateTag();int next=(tag.getInt("yield")%3)+1;tag.putInt("yield",next);
    player.displayClientMessage(Component.translatable("message.atomy.bomber_yield",next),true);
   }
   return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
  }
  BlockHitResult hit=level.clip(new ClipContext(player.getEyePosition(),player.getEyePosition().add(player.getLookAngle().scale(160.0D)),ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
  if(hit.getType()!=HitResult.Type.BLOCK)return InteractionResultHolder.pass(stack);
  if(!level.isClientSide&&level instanceof ServerLevel server){
   int power=stack.getOrCreateTag().getInt("yield");if(power<1||power>3)power=2;
   Vec3 target=hit.getLocation();Direction side=player.getDirection().getClockWise();
   for(int i=-1;i<=1;i++){
    double sx=target.x+side.getStepX()*i*7.0D;
    double sz=target.z+side.getStepZ()*i*7.0D;
    double sy=Math.min(server.getMaxBuildHeight()-4,target.y+48.0D);
    NuclearRocketEntity rocket=new NuclearRocketEntity(server,sx,sy,sz,power);
    rocket.shoot(target.x-sx,target.y-sy,target.z-sz,3.0F,0.15F);
    server.addFreshEntity(rocket);
   }
   server.playSound(null,BlockPos.containing(player.getX(),player.getY(),player.getZ()),SoundEvents.FIREWORK_ROCKET_LAUNCH,SoundSource.PLAYERS,3.0F,0.5F);
   player.displayClientMessage(Component.translatable("message.atomy.bomber_called"),true);
   player.getCooldowns().addCooldown(this,200);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
 }
}