package com.atomy.item;
import com.atomy.block.NuclearChargeBlock;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import com.atomy.registry.AtomyBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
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
public class NuclearLauncherItem extends Item {
 public NuclearLauncherItem(Properties properties){super(properties);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack stack=player.getItemInHand(hand);
  BlockHitResult hit=level.clip(new ClipContext(player.getEyePosition(),player.getEyePosition().add(player.getLookAngle().scale(96.0D)),ClipContext.Block.OUTLINE,ClipContext.Fluid.NONE,player));
  if(hit.getType()!=HitResult.Type.BLOCK)return InteractionResultHolder.pass(stack);
  BlockPos target=hit.getBlockPos().relative(hit.getDirection());
  if(!level.getBlockState(target).canBeReplaced())return InteractionResultHolder.fail(stack);
  if(!level.isClientSide){
   boolean placed=level.setBlock(target,AtomyBlocks.NUCLEAR_CHARGE.get().defaultBlockState().setValue(NuclearChargeBlock.YIELD,2),3);
   if(placed){
    if(level.getBlockEntity(target) instanceof NuclearChargeBlockEntity charge)charge.setFuse(160);
    level.playSound(null,target,SoundEvents.FIREWORK_ROCKET_LAUNCH,SoundSource.PLAYERS,1.0F,0.75F);
    level.addParticle(ParticleTypes.CLOUD,player.getX(),player.getEyeY(),player.getZ(),0,0.08D,0);
    if(!player.getAbilities().instabuild)stack.shrink(1);
   }
  }
  return InteractionResultHolder.sidedSuccess(stack,level.isClientSide);
 }
}