package atom.marvelores.worldgen.dimension;

import atom.marvelores.MarvelOres;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.SurfaceRuleData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.Noises;

import java.util.List;
import java.util.OptionalLong;

public class ModDimensions {
    public static final ResourceKey<LevelStem> TITANDIM_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim"));
    public static final ResourceKey<Level> TITANDIM_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim"));
    public static final ResourceKey<DimensionType> TITAN_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim_type"));
    public static final ResourceKey<NoiseGeneratorSettings> TITAN_NOISE_SETTINGS = ResourceKey.create(Registries.NOISE_SETTINGS,
            ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim_noise"));

    public static void bootstrapType(BootstrapContext<DimensionType> context) {
        context.register(TITAN_DIM_TYPE, new DimensionType(
                OptionalLong.empty(),
                true,  // hasSkylight
                false, // hasCeiling
                false, // ultraWarm
                true,  // natural
                1.0,   // coordinateScale
                true,  // bedWorks
                false, // respawnAnchorWorks
                0,     // minY
                256,   // height
                256,   // logicalHeight
                BlockTags.INFINIBURN_END,
                BuiltinDimensionTypes.OVERWORLD_EFFECTS,
                1.0f,
                new DimensionType.MonsterSettings(false, false, ConstantInt.of(0), 0)
        ));
    }

    public static void bootstrapNoise(BootstrapContext<NoiseGeneratorSettings> context) {
        var noises = context.lookup(Registries.NOISE);

        DensityFunction baseHeight = DensityFunctions.yClampedGradient(58, 70, 1.0, -1.0);
        DensityFunction gentleDunes = DensityFunctions.mul(
                DensityFunctions.constant(0.45),
                DensityFunctions.noise(noises.getOrThrow(Noises.SURFACE), 0.5, 0.0)
        );
        DensityFunction finalDensity = DensityFunctions.add(baseHeight, gentleDunes);
        DensityFunction zero = DensityFunctions.zero();
        DensityFunction temperature = DensityFunctions.noise(noises.getOrThrow(Noises.TEMPERATURE), 0.25, 0.0);

        NoiseRouter router = new NoiseRouter(
                zero, zero, zero, zero,
                temperature,
                zero,
                zero, zero, zero, zero,
                DensityFunctions.constant(64.0),
                finalDensity,
                zero, zero, zero
        );

        NoiseGeneratorSettings settings = new NoiseGeneratorSettings(
                NoiseSettings.create(0, 256, 1, 2),
                Blocks.SANDSTONE.defaultBlockState(),
                Blocks.AIR.defaultBlockState(),
                router,
                SurfaceRuleData.overworld(),
                List.of(),
                0,
                false,
                false,
                false,
                false
        );

        context.register(TITAN_NOISE_SETTINGS, settings);
    }
}
