package atom.marvelores.world.dimension;

import atom.marvelores.MarvelOres;
import com.mojang.datafixers.util.Pair;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TimelineTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.world.World;
import net.minecraft.world.attribute.AmbientSounds;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.chunk.GenerationShapeConfig;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import net.minecraft.world.gen.noise.NoiseParametersKeys;
import net.minecraft.world.gen.noise.NoiseRouter;
import net.minecraft.world.gen.surfacebuilder.VanillaSurfaceRules;

import java.util.List;

public class ModDimensions {
    public static final RegistryKey<DimensionOptions> TITANDIM_KEY = RegistryKey.of(RegistryKeys.DIMENSION,
            Identifier.of(MarvelOres.MOD_ID, "titandim"));
    public static final RegistryKey<World> TITANDIM_LEVEL_KEY = RegistryKey.of(RegistryKeys.WORLD,
            Identifier.of(MarvelOres.MOD_ID, "titandim"));
    public static final RegistryKey<DimensionType> TITAN_DIM_TYPE = RegistryKey.of(RegistryKeys.DIMENSION_TYPE,
            Identifier.of(MarvelOres.MOD_ID, "titandim_type"));
    public static final RegistryKey<ChunkGeneratorSettings> TITAN_NOISE_SETTINGS = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS,
            Identifier.of(MarvelOres.MOD_ID, "titandim_noise"));

    public static void bootstrapType(Registerable<DimensionType> context) {
        var timelines = context.getRegistryLookup(RegistryKeys.TIMELINE);

        context.register(TITAN_DIM_TYPE, new DimensionType(
                false, // hasFixedTime
                false, // hasSkyLight
                false, // hasCeiling
                1.0,   // coordinateScale
                0,     // minY
                256,   // height
                256,   // logicalHeight
                BlockTags.INFINIBURN_END,
                1.0f,  // ambientLight
                new DimensionType.MonsterSettings(ConstantIntProvider.create(0), 0),
                DimensionType.Skybox.NONE,
                DimensionType.CardinalLightType.DEFAULT,
                EnvironmentAttributeMap.builder()
                        .with(EnvironmentAttributes.FOG_COLOR_VISUAL, 0xC86D3B)
                        .with(EnvironmentAttributes.SKY_COLOR_VISUAL, 0xD97B43)
                        .with(EnvironmentAttributes.SKY_LIGHT_COLOR_VISUAL, 0xE08A50)
                        .with(EnvironmentAttributes.CLOUD_COLOR_VISUAL, 0x88B85C30)
                        .with(EnvironmentAttributes.CLOUD_HEIGHT_VISUAL, 140F)
                        .with(EnvironmentAttributes.BACKGROUND_MUSIC_AUDIO, BackgroundMusic.DEFAULT)
                        .with(EnvironmentAttributes.BED_RULE_GAMEPLAY, BedRule.OVERWORLD)
                        .with(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, false)
                        .with(EnvironmentAttributes.NETHER_PORTAL_SPAWNS_PIGLIN_GAMEPLAY, false)
                        .with(EnvironmentAttributes.AMBIENT_SOUNDS_AUDIO, AmbientSounds.CAVE)
                        .build(),
                timelines.getOrThrow(TimelineTags.IN_OVERWORLD)
        ));
    }

    public static void bootstrapNoise(Registerable<ChunkGeneratorSettings> context) {
        var noises = context.getRegistryLookup(RegistryKeys.NOISE_PARAMETERS);

        DensityFunction baseHeight = DensityFunctionTypes.yClampedGradient(58, 70, 1.0, -1.0);
        DensityFunction gentleDunes = DensityFunctionTypes.mul(
                DensityFunctionTypes.constant(0.45),
                DensityFunctionTypes.noise(noises.getOrThrow(NoiseParametersKeys.SURFACE), 0.5, 0.0)
        );
        DensityFunction finalDensity = DensityFunctionTypes.add(baseHeight, gentleDunes);
        DensityFunction zero = DensityFunctionTypes.zero();
        DensityFunction temperature = DensityFunctionTypes.noise(noises.getOrThrow(NoiseParametersKeys.TEMPERATURE), 0.25, 0.0);

        NoiseRouter router = new NoiseRouter(
                zero, zero, zero, zero,
                temperature,
                zero,
                zero, zero, zero, zero,
                DensityFunctionTypes.constant(64.0),
                finalDensity,
                zero, zero, zero
        );

        ChunkGeneratorSettings settings = new ChunkGeneratorSettings(
                GenerationShapeConfig.create(0, 256, 1, 2),
                Blocks.SANDSTONE.getDefaultState(),
                Blocks.AIR.getDefaultState(),
                router,
                VanillaSurfaceRules.createOverworldSurfaceRule(),
                List.of(),
                0,
                false,
                false,
                false,
                false
        );

        context.register(TITAN_NOISE_SETTINGS, settings);
    }

    public static void bootstrapStem(Registerable<DimensionOptions> context) {
        RegistryEntryLookup<Biome> biomeRegistry = context.getRegistryLookup(RegistryKeys.BIOME);
        RegistryEntryLookup<DimensionType> dimTypes = context.getRegistryLookup(RegistryKeys.DIMENSION_TYPE);
        RegistryEntryLookup<ChunkGeneratorSettings> noiseGenSettings = context.getRegistryLookup(RegistryKeys.CHUNK_GENERATOR_SETTINGS);

        NoiseChunkGenerator generator = new NoiseChunkGenerator(
                MultiNoiseBiomeSource.create(new MultiNoiseUtil.Entries<>(List.of(
                        Pair.of(MultiNoiseUtil.createNoiseHypercube(-0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(BiomeKeys.DESERT)),
                        Pair.of(MultiNoiseUtil.createNoiseHypercube(0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(BiomeKeys.BADLANDS))
                ))),
                noiseGenSettings.getOrThrow(TITAN_NOISE_SETTINGS)
        );

        context.register(TITANDIM_KEY, new DimensionOptions(dimTypes.getOrThrow(TITAN_DIM_TYPE), generator));
    }
}
