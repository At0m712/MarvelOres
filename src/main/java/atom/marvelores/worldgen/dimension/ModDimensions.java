package atom.marvelores.worldgen.dimension;

import atom.marvelores.MarvelOres;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.material.OverworldMaterialRules;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TimelineTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.attribute.*;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.densityfunction.*;

import java.util.List;
import java.util.Optional;

public class ModDimensions {
    public static final ResourceKey<LevelStem> TITANDIM_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim"));
    public static final ResourceKey<Level> TITANDIM_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim"));
    public static final ResourceKey<DimensionType> TITAN_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim_type"));
    public static final ResourceKey<NoiseGeneratorSettings> TITAN_NOISE_SETTINGS = ResourceKey.create(Registries.NOISE_SETTINGS,
            Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "titandim_noise"));

    public static void bootstrapType(BootstrapContext<DimensionType> context) {
        var timelines = context.lookup(Registries.TIMELINE);
        var clocks = context.lookup(Registries.WORLD_CLOCK);
        var blocks = context.lookup(Registries.BLOCK);

        context.register(TITAN_DIM_TYPE, new DimensionType(
                false,
                false,
                false,
                false,
                1.0,
                0,
                256,
                256,
                blocks.getOrThrow(BlockTags.INFINIBURN_END),
                1.0f,
                new DimensionType.MonsterSettings(ConstantInt.of(0), 0),
                DimensionType.Skybox.NONE,
                CardinalLighting.Type.DEFAULT,
                EnvironmentAttributeMap.builder()
                        .set(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(0xC86D3B))
                        .set(EnvironmentAttributes.SKY_COLOR, ARGB.vector3fFromRGB24(0xD97B43))
                        .set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, ARGB.vector3fFromRGB24(0xE08A50))
                        .set(EnvironmentAttributes.CLOUD_COLOR, ARGB.vector4fFromARGB32(0x88B85C30))
                        .set(EnvironmentAttributes.CLOUD_HEIGHT, 140F)
                        .set(EnvironmentAttributes.BACKGROUND_MUSIC, BackgroundMusic.OVERWORLD)
                        .set(EnvironmentAttributes.BED_RULE, BedRule.CAN_SLEEP_WHEN_DARK)
                        .set(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, false)
                        .set(EnvironmentAttributes.NETHER_PORTAL_SPAWNS_PIGLINS, false)
                        .set(EnvironmentAttributes.AMBIENT_SOUNDS, AmbientSounds.LEGACY_CAVE_SETTINGS)
                        .build(),
                timelines.getOrThrow(TimelineTags.IN_OVERWORLD),
                Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))));
    }

    public static void bootstrapNoise(BootstrapContext<NoiseGeneratorSettings> context) {
        var noises = context.lookup(Registries.NOISE);

        DensityFunction baseHeight = DensityFunctions.yClampedGradient(58, 70, 1.0f, -1.0f);
        DensityFunction gentleDunes = DensityFunctions.mul(
                DensityFunctions.constant(0.45f),
                DensityFunctions.noise(noises.getOrThrow(Noises.SURFACE), 0.5f, 0.0f)
        );
        DensityFunction finalDensity = DensityFunctions.add(baseHeight, gentleDunes);
        DensityFunction zero = DensityFunctions.zero();

        DensityFunction temperature = DensityFunctions.noise(noises.getOrThrow(Noises.TEMPERATURE), 0.25f, 0.0f);

        NoiseRouter router = new NoiseRouter(
                zero,
                zero,
                zero,
                zero,
                temperature,
                zero,
                DensityFunctions.constant(64.0f),
                finalDensity
        );

        NoiseGeneratorSettings settings = new NoiseGeneratorSettings(
                NoiseSettings.create(0, 256),
                Blocks.SANDSTONE.defaultBlockState(),
                Blocks.AIR.defaultBlockState(),
                router,
                context.lookup(Registries.MATERIAL_RULE).getOrThrow(OverworldMaterialRules.OVERWORLD),
                List.of(),
                0,
                false,
                Optional.empty(),
                false,
                NoiseGeneratorSettings.DebugFunctions.EMPTY
        );

        context.register(TITAN_NOISE_SETTINGS, settings);
    }

    public static void bootstrapStem(BootstrapContext<LevelStem> context) {
        HolderGetter<Biome> biomeRegistry = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dimTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<NoiseGeneratorSettings> noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS);

        NoiseBasedChunkGenerator noiseBasedChunkGenerator = new NoiseBasedChunkGenerator(
                MultiNoiseBiomeSource.createFromList(
                        new Climate.ParameterList<>(List.of(
                                Pair.of(Climate.parameters(-0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(Biomes.DESERT)),
                                Pair.of(Climate.parameters(0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), biomeRegistry.getOrThrow(Biomes.BADLANDS))
                        ))
                ),
                noiseGenSettings.getOrThrow(TITAN_NOISE_SETTINGS)
        );

        LevelStem stem = new LevelStem(dimTypes.getOrThrow(ModDimensions.TITAN_DIM_TYPE), noiseBasedChunkGenerator);

        context.register(TITANDIM_KEY, stem);
    }
}