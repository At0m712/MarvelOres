package atom.marvelores.worldgen.dimension;

import atom.marvelores.MarvelOres;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;

public class ModDimensions {
    public static final ResourceKey<LevelStem> TITANDIM_KEY =
            ResourceKey.create(Registries.LEVEL_STEM, new ResourceLocation(MarvelOres.MOD_ID, "titandim"));
    public static final ResourceKey<Level> TITANDIM_LEVEL_KEY =
            ResourceKey.create(Registries.DIMENSION, new ResourceLocation(MarvelOres.MOD_ID, "titandim"));
    public static final ResourceKey<DimensionType> TITANDIM_TYPE =
            ResourceKey.create(Registries.DIMENSION_TYPE, new ResourceLocation(MarvelOres.MOD_ID, "titandim_type"));
}
