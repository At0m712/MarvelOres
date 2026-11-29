package atom.marvelores.recipe;

import atom.marvelores.MarvelOres;
import atom.marvelores.recipe.custom.CrusherRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SimpleCookingSerializer;

public class ModRecipes {
    public static final RecipeSerializer<CrusherRecipe> CRUSHER_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "crushing"),
            new CrusherRecipe.Serializer());

    public static final RecipeType<CrusherRecipe> CRUSHER_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "crushing"),
            new RecipeType<CrusherRecipe>() {
                @Override
                public String toString() {
                    return "crushing";
                }
            });

    public static final RecipeType<VibraniumSmeltingRecipe> VIBRANIUM_SMELTING_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "vibranium_smelting"),
            new RecipeType<VibraniumSmeltingRecipe>() {
                @Override
                public String toString() {
                    return "vibranium_smelting";
                }
            });

    public static final RecipeSerializer<VibraniumSmeltingRecipe> VIBRANIUM_SMELTING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "vibranium_smelting"),
            new SimpleCookingSerializer<>(VibraniumSmeltingRecipe::new, 100));

    public static final RecipeType<AdamantiumSmeltingRecipe> ADAMANTIUM_SMELTING_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "adamantium_smelting"),
            new RecipeType<AdamantiumSmeltingRecipe>() {
                @Override
                public String toString() {
                    return "adamantium_smelting";
                }
            });

    public static final RecipeSerializer<AdamantiumSmeltingRecipe> ADAMANTIUM_SMELTING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "adamantium_smelting"),
            new SimpleCookingSerializer<>(AdamantiumSmeltingRecipe::new, 75));

    public static void registerModRecipes() {
        MarvelOres.LOGGER.info("Registering Custom Recipes for " + MarvelOres.MOD_ID);
    }
}
