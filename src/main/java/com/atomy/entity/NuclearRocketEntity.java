package com.atomy.entity;
import com.atomy.block.NuclearChargeBlock;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import com.atomy.registry.AtomyBlocks;
import com.atomy.registry.AtomyEntities;
import com.atomy.registry.AtomyItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.server.level.ServerLevel;
public class NuclearRocketEntity extends ThrowableItemProjectile {
 private int yieldLevel=2;
 public NuclearRocketEntity(EntityType<? extends NuclearRocketEntity> type,Level level){super(type,level);setItem(new ItemStack(AtomyItems.NUCLEAR_ROCKET.get()));}
 public NuclearRocketEntity(Level level,LivingEntity owner,int yieldLevel){
  super(AtomyEntities.NUCLEAR_ROCKET.get(),owner,level);
  this.yieldLevel=Math.max(1,Math.min(3,yieldLevel));setItem(new ItemStack(AtomyItems.NUCLEAR_ROCKET.get()));
 }
 public NuclearRocketEntity(Level level,double x,double y,double z,int yieldLevel){
  super(AtomyEntities.NUCLEAR_ROCKET.get(),x,y,z,level);
  this.yieldLevel=Math.max(1,Math.min(3,yieldLevel));setItem(new ItemStack(AtomyItems.NUCLEAR_ROCKET.get()));
 }
 @Override protected Item getDefaultItem(){return AtomyItems.NUCLEAR_ROCKET.get();}
 @Override public void tick(){
  super.tick();
  if(level().isClientSide){
   level().addParticle(ParticleTypes.SMOKE,getX(),getY(),getZ(),0,0.015D,0);
   if(tickCount%2==0)level().addParticle(ParticleTypes.FLAME,getX(),getY(),getZ(),0,0.01D,0);
  }else if(tickCount>160){
   impact(BlockPos.containing(getX(),getY(),getZ()));
  }
 }
 @Override protected void onHit(HitResult result){
  super.onHit(result);
  if(!level().isClientSide){
   BlockPos target;
   if(result instanceof BlockHitResult blockHit)target=blockHit.getBlockPos().relative(blockHit.getDirection());
   else if(result instanceof EntityHitResult entityHit)target=BlockPos.containing(entityHit.getEntity().getX(),entityHit.getEntity().getY(),entityHit.getEntity().getZ()).above();
   else target=BlockPos.containing(getX(),getY(),getZ());
   impact(target);
  }
  discard();
 }
 private void impact(BlockPos target){
  if(!(level() instanceof ServerLevel server))return;
  BlockPos place=target;
  if(!level().getBlockState(place).canBeReplaced()&&level().getBlockState(place.above()).canBeReplaced())place=place.above();
  BlockState chargeState=AtomyBlocks.NUCLEAR_CHARGE.get().defaultBlockState().setValue(NuclearChargeBlock.YIELD,yieldLevel);
  if(level().getBlockState(place).canBeReplaced()&&level().setBlock(place,chargeState,3)){
   if(level().getBlockEntity(place) instanceof NuclearChargeBlockEntity charge)charge.setFuse(80);
   level().playSound(null,place,SoundEvents.TNT_PRIMED,SoundSource.BLOCKS,1.0F,0.7F);
  }else{
   server.explode(this,getX(),getY(),getZ(),Math.max(4.0F,yieldLevel*3.5F),Level.ExplosionInteraction.TNT);
  }
  discard();
 }
}