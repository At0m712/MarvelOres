package atom.marvelores.worldgen;

import atom.marvelores.MarvelOres;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class ModFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_VIBRANIUM_ORE_KEY = registerKey("overworld_vibranium_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_ADAMANTIUM_ORE_KEY = registerKey("overworld_adamantium_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_TITANE_ORE_KEY = registerKey("overworld_titane_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_URU_ORE_KEY = registerKey("end_uru_ore");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MAPLE_KEY = registerKey("maple");

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(MarvelOres.MOD_ID, name));
    }
}
