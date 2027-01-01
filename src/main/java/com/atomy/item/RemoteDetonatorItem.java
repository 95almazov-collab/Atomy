package com.atomy.item;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
public class RemoteDetonatorItem extends Item {
 public RemoteDetonatorItem(Properties properties){super(properties);}
 @Override public InteractionResult useOn(UseOnContext context){
  Level level=context.getLevel();BlockPos pos=context.getClickedPos();ItemStack stack=context.getItemInHand();
  if(!(level.getBlockEntity(pos) instanceof NuclearChargeBlockEntity))return InteractionResult.PASS;
  if(!level.isClientSide){
   CompoundTag tag=stack.getOrCreateTag();tag.putLong("target_pos",pos.asLong());tag.putString("target_dim",level.dimension().location().toString());
   if(context.getPlayer()!=null)context.getPlayer().displayClientMessage(Component.translatable("message.atomy.remote_bound"),true);
  }
  return InteractionResult.sidedSuccess(level.isClientSide);
 }
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);CompoundTag tag=stack.getTag();
  if(level.isClientSide)return InteractionResultHolder.sidedSuccess(stack,true);
  if(tag==null||!tag.contains("target_pos")||!tag.contains("target_dim")){
   player.displayClientMessage(Component.translatable("message.atomy.remote_unbound"),true);
   return InteractionResultHolder.fail(stack);
  }
  if(!level.dimension().location().toString().equals(tag.getString("target_dim"))){
   player.displayClientMessage(Component.translatable("message.atomy.remote_wrong_dimension"),true);
   return InteractionResultHolder.fail(stack);
  }
  BlockPos pos=BlockPos.of(tag.getLong("target_pos"));
  if(!level.hasChunkAt(pos)||!(level.getBlockEntity(pos) instanceof NuclearChargeBlockEntity charge)){
   player.displayClientMessage(Component.translatable("message.atomy.remote_missing"),true);
   tag.remove("target_pos");tag.remove("target_dim");
   return InteractionResultHolder.fail(stack);
  }
  charge.detonateNow();tag.remove("target_pos");tag.remove("target_dim");
  return InteractionResultHolder.sidedSuccess(stack,false);
 }
}