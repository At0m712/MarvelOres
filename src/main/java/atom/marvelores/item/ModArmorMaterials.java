package atom.marvelores.item;

import atom.marvelores.MarvelOres;
import atom.marvelores.util.ModTags;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, MarvelOres.MOD_ID);

    public static final Holder<ArmorMaterial> VIBRANIUM_ARMOR_MATERIAL = register("vibranium", "vibranium",
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 4);
                map.put(ArmorItem.Type.LEGGINGS, 7);
                map.put(ArmorItem.Type.CHESTPLATE, 9);
                map.put(ArmorItem.Type.HELMET, 3);
                map.put(ArmorItem.Type.BODY, 12);
            }), 20, 2.0F, 0.2F, () -> Ingredient.of(ModTags.Items.VIBRANIUM_REPAIR));

    public static final Holder<ArmorMaterial> ADAMANTIUM_ARMOR_MATERIAL = register("adamantium", "adamantium",
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 4);
                map.put(ArmorItem.Type.LEGGINGS, 7);
                map.put(ArmorItem.Type.CHESTPLATE, 9);
                map.put(ArmorItem.Type.HELMET, 3);
                map.put(ArmorItem.Type.BODY, 12);
            }), 23, 3.0F, 0.4F, () -> Ingredient.of(ModTags.Items.ADAMANTIUM_REPAIR));

    public static final Holder<ArmorMaterial> TITANE_ARMOR_MATERIAL = register("titane", "iron_man",
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 4);
                map.put(ArmorItem.Type.LEGGINGS, 7);
                map.put(ArmorItem.Type.CHESTPLATE, 9);
                map.put(ArmorItem.Type.HELMET, 3);
                map.put(ArmorItem.Type.BODY, 12);
            }), 18, 1.0F, 0.0F, () -> Ingredient.of(ModTags.Items.TITANE_REPAIR));

    private static Holder<ArmorMaterial> register(String name, String textureLayerName, EnumMap<ArmorItem.Type, Integer> typeProtection,
                                                  int enchantability, float toughness, float knockbackResistance,
                                                  Supplier<Ingredient> ingredientItem) {
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, textureLayerName)));
        return ARMOR_MATERIALS.register(name, () ->
                new ArmorMaterial(typeProtection, enchantability, SoundEvents.ARMOR_EQUIP_NETHERITE, ingredientItem, layers, toughness, knockbackResistance));
    }

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}
