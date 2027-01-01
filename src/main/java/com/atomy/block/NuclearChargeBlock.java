package com.atomy.block;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import com.atomy.registry.AtomyBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
public class NuclearChargeBlock extends BaseEntityBlock {
 public static final IntegerProperty YIELD=IntegerProperty.create("yield",1,3);
 public NuclearChargeBlock(BlockBehaviour.Properties properties){super(properties);registerDefaultState(stateDefinition.any().setValue(YIELD,1));}
 @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new NuclearChargeBlockEntity(pos,state);}
 @Override public RenderShape getRenderShape(BlockState state){return RenderShape.MODEL;}
 @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level,BlockState state,BlockEntityType<T> type){
  return level.isClientSide?null:createTickerHelper(type,AtomyBlockEntities.NUCLEAR_CHARGE.get(),NuclearChargeBlockEntity::serverTick);
 }
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block,BlockState> builder){builder.add(YIELD);}
}