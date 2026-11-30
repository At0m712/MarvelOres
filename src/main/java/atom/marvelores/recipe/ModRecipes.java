package atom.marvelores.recipe;

import atom.marvelores.MarvelOres;
import atom.marvelores.recipe.custom.CrusherRecipe;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MarvelOres.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, MarvelOres.MOD_ID);

    public static final RegistryObject<RecipeSerializer<CrusherRecipe>> CRUSHER_SERIALIZER =
            SERIALIZERS.register("crushing", CrusherRecipe.Serializer::new);
    public static final RegistryObject<RecipeType<CrusherRecipe>> CRUSHER_TYPE =
            TYPES.register("crushing", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "crushing";
                }
            });

    public static final RegistryObject<RecipeType<VibraniumSmeltingRecipe>> VIBRANIUM_SMELTING_TYPE =
            TYPES.register("vibranium_smelting", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "vibranium_smelting";
                }
            });
    public static final RegistryObject<RecipeSerializer<VibraniumSmeltingRecipe>> VIBRANIUM_SMELTING_SERIALIZER =
            SERIALIZERS.register("vibranium_smelting", () -> new ModCookingSerializer<>(VibraniumSmeltingRecipe::new, 100));

    public static final RegistryObject<RecipeType<AdamantiumSmeltingRecipe>> ADAMANTIUM_SMELTING_TYPE =
            TYPES.register("adamantium_smelting", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "adamantium_smelting";
                }
            });
    public static final RegistryObject<RecipeSerializer<AdamantiumSmeltingRecipe>> ADAMANTIUM_SMELTING_SERIALIZER =
            SERIALIZERS.register("adamantium_smelting", () -> new ModCookingSerializer<>(AdamantiumSmeltingRecipe::new, 75));

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }

    @FunctionalInterface
    public interface CookingFactory<T extends AbstractCookingRecipe> {
        T create(ResourceLocation id, String group, CookingBookCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime);
    }

    public static class ModCookingSerializer<T extends AbstractCookingRecipe> implements RecipeSerializer<T> {
        private final int defaultCookingTime;
        private final CookingFactory<T> factory;

        public ModCookingSerializer(CookingFactory<T> factory, int defaultCookingTime) {
            this.factory = factory;
            this.defaultCookingTime = defaultCookingTime;
        }

        @Override
        public T fromJson(ResourceLocation recipeId, JsonObject json) {
            String group = GsonHelper.getAsString(json, "group", "");
            CookingBookCategory category = CookingBookCategory.CODEC.byName(GsonHelper.getAsString(json, "category", null), CookingBookCategory.MISC);
            JsonElement ingredientEl = GsonHelper.isArrayNode(json, "ingredient")
                    ? GsonHelper.getAsJsonArray(json, "ingredient")
                    : GsonHelper.getAsJsonObject(json, "ingredient");
            Ingredient ingredient = Ingredient.fromJson(ingredientEl, false);
            ItemStack result;
            if (json.get("result").isJsonObject()) {
                result = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result"));
            } else {
                String resultId = GsonHelper.getAsString(json, "result");
                ResourceLocation rl = new ResourceLocation(resultId);
                result = new ItemStack(BuiltInRegistries.ITEM.getOptional(rl)
                        .orElseThrow(() -> new IllegalStateException("Item: " + resultId + " does not exist")));
            }
            float experience = GsonHelper.getAsFloat(json, "experience", 0.0F);
            int cookingTime = GsonHelper.getAsInt(json, "cookingtime", this.defaultCookingTime);
            return this.factory.create(recipeId, group, category, ingredient, result, experience, cookingTime);
        }

        @Override
        public T fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
            String group = buffer.readUtf();
            CookingBookCategory category = buffer.readEnum(CookingBookCategory.class);
            Ingredient ingredient = Ingredient.fromNetwork(buffer);
            ItemStack result = buffer.readItem();
            float experience = buffer.readFloat();
            int cookingTime = buffer.readVarInt();
            return this.factory.create(recipeId, group, category, ingredient, result, experience, cookingTime);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, T recipe) {
            buffer.writeUtf(recipe.getGroup());
            buffer.writeEnum(recipe.category());
            recipe.getIngredients().get(0).toNetwork(buffer);
            buffer.writeItem(recipe.getResultItem(null));
            buffer.writeFloat(recipe.getExperience());
            buffer.writeVarInt(recipe.getCookingTime());
        }
    }
}
