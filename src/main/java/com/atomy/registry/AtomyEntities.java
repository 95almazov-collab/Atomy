package com.atomy.registry;
import com.atomy.Atomy;
import com.atomy.entity.NuclearRocketEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public class AtomyEntities {
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,Atomy.MOD_ID);
 public static final RegistryObject<EntityType<NuclearRocketEntity>> NUCLEAR_ROCKET=ENTITIES.register("nuclear_rocket",()->EntityType.Builder.<NuclearRocketEntity>of(NuclearRocketEntity::new,MobCategory.MISC).sized(0.35F,0.35F).clientTrackingRange(64).updateInterval(2).build("nuclear_rocket"));
}