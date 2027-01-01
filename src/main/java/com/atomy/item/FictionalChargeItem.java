package com.atomy.item;
import com.atomy.block.NuclearChargeBlock;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import com.atomy.registry.AtomyBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
public class FictionalChargeItem extends Item {
 private final int yieldLevel;
 public FictionalChargeItem(int yieldLevel,Properties properties){super(properties);this.yieldLevel=Math.max(1,Math.min(3,yieldLevel));}
 @Override public InteractionResult useOn(UseOnContext context){
  Level level=context.getLevel(); BlockPos target=context.getClickedPos().relative(context.getClickedFace());
  if(!level.getBlockState(target).canBeReplaced())return InteractionResult.FAIL;
  if(!level.isClientSide){
   boolean placed=level.setBlock(target,AtomyBlocks.NUCLEAR_CHARGE.get().defaultBlockState().setValue(NuclearChargeBlock.YIELD,yieldLevel),3);
   if(placed){
    if(level.getBlockEntity(target) instanceof NuclearChargeBlockEntity charge)charge.setFuse(120);
    level.playSound(null,target,SoundEvents.TNT_PRIMED,SoundSource.BLOCKS,1.0F,0.85F);
    if(context.getPlayer()==null||!context.getPlayer().getAbilities().instabuild)context.getItemInHand().shrink(1);
   }
  }
  return InteractionResult.sidedSuccess(level.isClientSide);
 }
}