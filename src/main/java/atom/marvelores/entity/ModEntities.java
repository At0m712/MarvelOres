package atom.marvelores.entity;

import atom.marvelores.MarvelOres;
import atom.marvelores.entity.custom.MjolnirProjectileEntity;
import atom.marvelores.entity.custom.StormBreakerProjectileEntity;
import atom.marvelores.entity.custom.ThanosEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<MjolnirProjectileEntity> MJOLNIR = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "uru_hammer"),
            EntityType.Builder.<MjolnirProjectileEntity>of(MjolnirProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5f, 1.15f).build("uru_hammer"));

    public static final EntityType<StormBreakerProjectileEntity> STORMBREAKER = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "uru_axe"),
            EntityType.Builder.<StormBreakerProjectileEntity>of(StormBreakerProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5f, 1.15f).build("uru_axe"));

    public static final EntityType<ThanosEntity> THANOS = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "thanos"),
            EntityType.Builder.of(ThanosEntity::new, MobCategory.CREATURE)
                    .sized(1.75f, 2.8f).build("thanos"));

    public static void registerModEntities() {
        MarvelOres.LOGGER.info("Registering Mod Entities for " + MarvelOres.MOD_ID);
    }
}
