package atom.marvelores.recipe;

import atom.marvelores.MarvelOres;
import atom.marvelores.recipe.custom.CrusherRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SimpleCookingSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, MarvelOres.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, MarvelOres.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CrusherRecipe>> CRUSHER_SERIALIZER =
            SERIALIZERS.register("crushing", CrusherRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<CrusherRecipe>> CRUSHER_TYPE =
            TYPES.register("crushing", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "crushing";
                }
            });

    public static final DeferredHolder<RecipeType<?>, RecipeType<VibraniumSmeltingRecipe>> VIBRANIUM_SMELTING_TYPE =
            TYPES.register("vibranium_smelting", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "vibranium_smelting";
                }
            });
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<VibraniumSmeltingRecipe>> VIBRANIUM_SMELTING_SERIALIZER =
            SERIALIZERS.register("vibranium_smelting", () -> new SimpleCookingSerializer<>(VibraniumSmeltingRecipe::new, 100));

    public static final DeferredHolder<RecipeType<?>, RecipeType<AdamantiumSmeltingRecipe>> ADAMANTIUM_SMELTING_TYPE =
            TYPES.register("adamantium_smelting", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "adamantium_smelting";
                }
            });
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AdamantiumSmeltingRecipe>> ADAMANTIUM_SMELTING_SERIALIZER =
            SERIALIZERS.register("adamantium_smelting", () -> new SimpleCookingSerializer<>(AdamantiumSmeltingRecipe::new, 75));

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
