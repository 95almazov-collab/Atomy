package com.atomy.registry;
import com.atomy.Atomy;
import com.atomy.block.entity.NuclearChargeBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.*;
public class AtomyBlockEntities {
 public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES=DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES,Atomy.MOD_ID);
 public static final RegistryObject<BlockEntityType<NuclearChargeBlockEntity>> NUCLEAR_CHARGE=BLOCK_ENTITIES.register("nuclear_charge",()->BlockEntityType.Builder.of(NuclearChargeBlockEntity::new,AtomyBlocks.NUCLEAR_CHARGE.get()).build(null));
}