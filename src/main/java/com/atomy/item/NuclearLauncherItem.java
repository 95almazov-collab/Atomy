package com.atomy.item;
import com.atomy.entity.NuclearRocketEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
public class NuclearLauncherItem extends Item {
 public NuclearLauncherItem(Properties properties){super(properties);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  if(player.isShiftKeyDown()){
   if(!level.isClientSide){
    CompoundTag tag=stack.getOrCreateTag();
    int next=(tag.getInt("yield")%3)+1;
    tag.putInt("yield",next);
    player.displayClientMessage(Component.translatable("message.atomy.launcher_yield",next),true);
   }
   return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
  }
  if(!level.isClientSide){
   int power=stack.getOrCreateTag().getInt("yield");
   if(power<1||power>3)power=2;
   NuclearRocketEntity rocket=new NuclearRocketEntity(level,player,power);
   rocket.shootFromRotation(player,player.getXRot(),player.getYRot(),-10.0F,2.8F,0.7F);
   level.addFreshEntity(rocket);
   level.playSound(null,player.blockPosition(),SoundEvents.FIREWORK_ROCKET_LAUNCH,SoundSource.PLAYERS,2.0F,0.65F);
   player.getCooldowns().addCooldown(this,40);
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
 }
}