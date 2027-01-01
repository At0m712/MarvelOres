package atom.marvelores.entity;

import atom.marvelores.MarvelOres;
import atom.marvelores.entity.custom.MjolnirProjectileEntity;
import atom.marvelores.entity.custom.StormBreakerProjectileEntity;
import atom.marvelores.entity.custom.ThanosEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MarvelOres.MOD_ID);

    public static final RegistryObject<EntityType<MjolnirProjectileEntity>> MJOLNIR = ENTITY_TYPES.register("uru_hammer",
            () -> EntityType.Builder.<MjolnirProjectileEntity>of(MjolnirProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5f, 1.15f).build("uru_hammer"));

    public static final RegistryObject<EntityType<StormBreakerProjectileEntity>> STORMBREAKER = ENTITY_TYPES.register("uru_axe",
            () -> EntityType.Builder.<StormBreakerProjectileEntity>of(StormBreakerProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5f, 1.15f).build("uru_axe"));

    public static final RegistryObject<EntityType<ThanosEntity>> THANOS = ENTITY_TYPES.register("thanos",
            () -> EntityType.Builder.of(ThanosEntity::new, MobCategory.MONSTER)
                    .sized(1.4f, 3.0f).build("thanos"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
