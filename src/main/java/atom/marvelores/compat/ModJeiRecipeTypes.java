package atom.marvelores.compat;

import atom.marvelores.MarvelOres;
import atom.marvelores.recipe.CrusherRecipe;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.util.Identifier;

public class ModJeiRecipeTypes {
    public static final IRecipeType<RecipeEntry<CrusherRecipe>> CRUSHER =
            create(MarvelOres.MOD_ID, "crusher", CrusherRecipe.class);

    @SuppressWarnings({"unchecked", "RedundantCast"})
    public static <R extends Recipe<?>> IRecipeType<RecipeEntry<R>> create(String modid, String name, Class<? extends R> recipeClass) {
        Identifier uid = Identifier.of(modid, name);
        Class<? extends RecipeEntry<R>> holderClass = (Class<? extends RecipeEntry<R>>) (Object) RecipeEntry.class;
        return IRecipeType.create(uid, holderClass);
    }
}
