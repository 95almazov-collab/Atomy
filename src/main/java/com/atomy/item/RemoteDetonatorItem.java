package com.atomy.item;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
public class RemoteDetonatorItem extends Item {
 public RemoteDetonatorItem(Properties properties){super(properties);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  BlockHitResult hit=level.clip(new ClipContext(player.getEyePosition(),player.getEyePosition().add(player.getLookAngle().scale(64.0D)),ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
  if(hit.getType()!=HitResult.Type.BLOCK||!(level.getBlockEntity(hit.getBlockPos()) instanceof NuclearChargeBlockEntity charge))return InteractionResultHolder.pass(stack);
  if(!level.isClientSide)charge.detonateNow();
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
 }
}