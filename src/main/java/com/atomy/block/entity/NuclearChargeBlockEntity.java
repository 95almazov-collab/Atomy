package com.atomy.block.entity;
import com.atomy.block.NuclearChargeBlock;
import com.atomy.network.AtomyNetwork;
import com.atomy.registry.AtomyBlocks;
import com.atomy.registry.AtomyBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.server.level.ServerLevel;
public class NuclearChargeBlockEntity extends BlockEntity {
 private int fuse=120;
 private boolean detonated;
 public NuclearChargeBlockEntity(BlockPos pos,BlockState state){super(AtomyBlockEntities.NUCLEAR_CHARGE.get(),pos,state);}
 public void setFuse(int ticks){fuse=Math.max(1,ticks);setChanged();}
 public void detonateNow(){if(level!=null&&!level.isClientSide&&!detonated)detonate();}
 public static void serverTick(Level level,BlockPos pos,BlockState state,NuclearChargeBlockEntity charge){
  if(level.isClientSide||charge.detonated)return;
  charge.fuse--;
  if(charge.fuse>0){
   if(charge.fuse%20==0){level.playSound(null,pos,SoundEvents.NOTE_BLOCK_PLING.value(),SoundSource.BLOCKS,0.65F,0.65F+(120-charge.fuse)/180.0F);charge.setChanged();}
   return;
  }
  charge.detonate();
 }
 private void detonate(){
  if(!(level instanceof ServerLevel server)||detonated)return;
  detonated=true;
  BlockPos center=worldPosition.immutable();
  BlockState state=getBlockState();
  int yield=state.hasProperty(NuclearChargeBlock.YIELD)?state.getValue(NuclearChargeBlock.YIELD):1;
  float radius=switch(yield){case 2->20.0F;case 3->30.0F;default->12.0F;};
  double x=center.getX()+0.5D,y=center.getY()+0.5D,z=center.getZ()+0.5D;
  server.setBlock(center,Blocks.AIR.defaultBlockState(),3);
  AtomyNetwork.sendBlast(server,center,0.42F+yield*0.18F);
  server.sendParticles(ParticleTypes.EXPLOSION_EMITTER,x,y,z,1,0,0,0,0);
  server.sendParticles(ParticleTypes.CLOUD,x,y,z,100,radius*0.32D,radius*0.12D,radius*0.32D,0.12D);
  server.sendParticles(ParticleTypes.LARGE_SMOKE,x,y,z,55,radius*0.22D,radius*0.10D,radius*0.22D,0.06D);
  server.sendParticles(ParticleTypes.FLAME,x,y,z,35,radius*0.12D,radius*0.08D,radius*0.12D,0.04D);
  server.explode(null,x,y,z,radius,Level.ExplosionInteraction.TNT);
  applyAftermath(server,center,yield);
 }
 private static void applyAftermath(ServerLevel level,BlockPos center,int yield){
  int radius=4+yield*2;
  for(int dx=-radius;dx<=radius;dx++)for(int dz=-radius;dz<=radius;dz++){
   double distance=Math.sqrt(dx*dx+dz*dz);if(distance>radius)continue;
   BlockPos column=new BlockPos(center.getX()+dx,center.getY(),center.getZ()+dz);
   BlockPos surface=level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,column);
   BlockPos floor=surface.below();BlockState floorState=level.getBlockState(floor);
   if(floorState.isAir()||floorState.is(Blocks.BEDROCK)||floorState.getDestroySpeed(level,floor)<0)continue;
   if(distance<=1.8D&&yield>=2)level.setBlock(floor,AtomyBlocks.TRINITITE.get().defaultBlockState(),3);
   else level.setBlock(floor,AtomyBlocks.SCORCHED_SOIL.get().defaultBlockState(),3);
   if(distance>1.5D&&distance<radius*0.78D&&level.getBlockState(surface).isAir()&&level.random.nextFloat()<0.22F)
    level.setBlock(surface,AtomyBlocks.RADIOACTIVE_ASH.get().defaultBlockState(),3);
  }
 }
 @Override protected void saveAdditional(CompoundTag tag){super.saveAdditional(tag);tag.putInt("Fuse",fuse);tag.putBoolean("Detonated",detonated);}
 @Override public void load(CompoundTag tag){super.load(tag);fuse=tag.contains("Fuse")?tag.getInt("Fuse"):120;detonated=tag.getBoolean("Detonated");}
}