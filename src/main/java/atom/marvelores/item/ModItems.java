package atom.marvelores.item;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.food.ModFoods;
import atom.marvelores.item.custom.*;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;


public class ModItems {
    public static final Item VIBRANIUM = registerItem("vibranium", Item::new);
    public static final Item RAW_VIBRANIUM = registerItem("raw_vibranium", Item::new);
    public static final Item VIBRANIUM_POWDER = registerItem("vibranium_powder", Item::new);
    public static final Item VIBRANIUM_STICK = registerItem("vibranium_stick", Item::new);
    public static final Item VIBRANIUM_CORE = registerItem("vibranium_core", Item::new);

    public static final Item MAPLE_STICK = registerItem("maple_stick", Item::new);

    public static final Item ADAMANTIUM = registerItem("adamantium", Item::new);
    public static final Item RAW_ADAMANTIUM = registerItem("raw_adamantium", Item::new);

    public static final Item TITANE = registerItem("titane", Item::new);
    public static final Item RAW_TITANE = registerItem("raw_titane", Item::new);

    public static final Item URU = registerItem("uru", Item::new);
    public static final Item RAW_URU = registerItem("raw_uru", Item::new);


    public static final Item GOLD_PLATE = registerItem("gold_plate", Item::new);

    public static final Item VIBRANIUM_SWORD = registerItem("vibranium_sword",
            properties -> new Item(properties.sword(ModToolMaterials.VIBRANIUM, 3, -2.4f)));
    public static final Item VIBRANIUM_PICKAXE = registerItem("vibranium_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.VIBRANIUM, 1, -2.8f)));
    public static final Item VIBRANIUM_SHOVEL = registerItem("vibranium_shovel",
            properties -> new Item(properties.shovel(ModToolMaterials.VIBRANIUM, 1.5f, -3.0f)));
    public static final Item VIBRANIUM_AXE = registerItem("vibranium_axe",
            properties -> new Item(properties.axe(ModToolMaterials.VIBRANIUM, 6f, -3.2f)));
    public static final Item VIBRANIUM_HOE = registerItem("vibranium_hoe",
            properties -> new Item(properties.hoe(ModToolMaterials.VIBRANIUM, 0f, -3.0f)));
    public static final Item VIBRANIUM_SPEAR = registerItem("vibranium_spear",
            properties -> new Item(properties.spear(ModToolMaterials.VIBRANIUM, 0.95F, 0.95F, 0.6F,
                    2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F)));


    public static final Item ADAMANTIUM_SWORD = registerItem("adamantium_sword",
            properties -> new Item(properties.sword(ModToolMaterials.ADAMANTIUM, 3, -2.4f)));
    public static final Item ADAMANTIUM_PICKAXE = registerItem("adamantium_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.ADAMANTIUM, 1, -2.8f)));
    public static final Item ADAMANTIUM_SHOVEL = registerItem("adamantium_shovel",
            properties -> new Item(properties.shovel(ModToolMaterials.ADAMANTIUM, 1.5f, -3.0f)));
    public static final Item ADAMANTIUM_AXE = registerItem("adamantium_axe",
            properties -> new Item(properties.axe(ModToolMaterials.ADAMANTIUM, 6f, -3.2f)));
    public static final Item ADAMANTIUM_HOE = registerItem("adamantium_hoe",
            properties -> new Item(properties.hoe(ModToolMaterials.ADAMANTIUM, 0f, -3.0f)));

    public static final Item TITANE_SWORD = registerItem("titane_sword",
            properties -> new Item(properties.sword(ModToolMaterials.TITANE, 3, -2.4f)));
    public static final Item TITANE_PICKAXE = registerItem("titane_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.TITANE, 1, -2.8f)));
    public static final Item TITANE_SHOVEL = registerItem("titane_shovel",
            properties -> new Item(properties.shovel(ModToolMaterials.TITANE, 1.5f, -3.0f)));
    public static final Item TITANE_AXE = registerItem("titane_axe",
            properties -> new Item(properties.axe(ModToolMaterials.TITANE, 6, -3.2f)));
    public static final Item TITANE_HOE = registerItem("titane_hoe",
            properties -> new Item(properties.hoe(ModToolMaterials.TITANE, 0, -3f)));


    public static final Item URU_SWORD = registerItem("uru_sword",
            properties -> new Item(properties.sword(ModToolMaterials.URU, 3, -2.4f)));
    public static final Item URU_PICKAXE = registerItem("uru_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.URU, 1, -2.8f)));
    public static final Item URU_SHOVEL = registerItem("uru_shovel",
            properties -> new Item(properties.shovel(ModToolMaterials.URU, 1.5f, -3.0f)));
    public static final Item URU_AXE = registerItem("uru_axe",
            properties -> new StormBreakerItem(ModToolMaterials.URU, 6, -3.2f, properties));
    public static final Item URU_HOE = registerItem("uru_hoe",
            properties -> new Item(properties.hoe(ModToolMaterials.URU, 0, -3f)));
    public static final Item URU_HAMMER = registerItem("uru_hammer",
            properties -> new HammerItem(ModToolMaterials.URU, 7, -3.4f, properties));
    public static final Item URU_DOUBLESWORD = registerItem("uru_doublesword",
            properties -> new Item(properties.sword(ModToolMaterials.URU, 6, -2.4f)));
    public static final Item URU_SPEAR = registerItem("uru_spear",
            properties -> new Item(properties.spear(ModToolMaterials.URU, 0.95F, 0.95F, 0.6F,
                    2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F)));


    public static final Item VIBRANIUM_HELMET = registerItem("vibranium_helmet",
            properties -> new ModArmorItem(properties.humanoidArmor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item VIBRANIUM_CHESTPLATE = registerItem("vibranium_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item VIBRANIUM_LEGGINGS = registerItem("vibranium_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item VIBRANIUM_BOOTS = registerItem("vibranium_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorType.BOOTS)));



    public static final Item ADAMANTIUM_HELMET = registerItem("adamantium_helmet",
            properties -> new ModArmorItem(properties.humanoidArmor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item ADAMANTIUM_CHESTPLATE = registerItem("adamantium_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item ADAMANTIUM_LEGGINGS = registerItem("adamantium_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item ADAMANTIUM_BOOTS = registerItem("adamantium_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorType.BOOTS)));

       public static final Item TITANE_HELMET = registerItem("titane_helmet",
                properties -> new ModArmorItem(properties.humanoidArmor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorType.HELMET)));
        public static final Item TITANE_CHESTPLATE = registerItem("titane_chestplate",
                properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
        public static final Item TITANE_LEGGINGS = registerItem("titane_leggings",
                properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
        public static final Item TITANE_BOOTS = registerItem("titane_boots",
                properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorType.BOOTS)));

    /*public static final Item URU_HELMET = registerItem("uru_helmet",
            properties -> new ModArmorItem(properties.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.HELMET)));
    public static final Item URU_CHESTPLATE = registerItem("uru_chestplate",
            properties -> new Item(properties.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.CHESTPLATE)));
    public static final Item URU_LEGGINGS = registerItem("uru_leggings",
            properties -> new Item(properties.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.LEGGINGS)));
    public static final Item URU_BOOTS = registerItem("uru_boots",
            properties -> new Item(properties.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.BOOTS))); */

     public static final Item VIBRANIUM_SHIELD = registerItem("vibranium_shield",
            properties -> new ModShieldItem(properties
                    .durability(5000)
                    .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.OFFHAND).build())
                    .component(DataComponents.BLOCKS_ATTACKS, new BlocksAttacks(
                            0.25f,
                            1.0f,
                            List.of(
                                    new BlocksAttacks.DamageReduction(
                                            90.0f,
                                            Optional.empty(),
                                            1.0f,
                                            1.0f
                                    )
                            ),
                            new BlocksAttacks.ItemDamageFunction(
                                    3.0f,
                                    1.0f,
                                    1.0f
                            ),
                            Optional.empty(),
                            Optional.of(SoundEvents.SHIELD_BLOCK),
                            Optional.of(SoundEvents.SHIELD_BREAK)
                    ))
            ));

    public static final Item HAWKEYE_BOW = registerItem("hawkeye_bow",
            properties -> new BowItem(properties.durability(800).enchantable(12)));

    public static final Item EXPLOSIVE_ARROW = registerItem("explosive_arrow",
            properties -> new ExplosiveArrowItem(properties.stacksTo(64)));

    public static final Item HEARTSHAPEDSOUP = registerItem("heartshapedsoup", properties -> new Item(properties
            .food(ModFoods.HEARTSHAPEDSOUP, ModFoods.HEARTSHAPEDSOUP_CONSUMABLE).stacksTo(8)));

    public static final Item HEARTSHAPED_PLANT = registerItem("heartshaped_plant", Item::new);

    public static final Item HEARTSHAPED_SEEDS = registerItem("heartshaped_seeds",
            properties -> new BlockItem(ModBlocks.HEARTSHAPED_CROP, properties.useItemDescriptionPrefix()));


    public static final Item THANOS_SPAWN_EGG = registerItem("thanos_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.THANOS)));

    public static final Item THANOS_GAUNTLET = registerItem("thanos_gauntlet",
            properties -> new ThanosGauntletItem(ModToolMaterials.URU, 7, -1.4f, properties));

    public static final Item RED_STONE = registerItem("red_stone", Item::new);
    public static final Item BLUE_STONE = registerItem("blue_stone", Item::new);
    public static final Item GREEN_STONE = registerItem("green_stone", Item::new);
    public static final Item YELLOW_STONE = registerItem("yellow_stone", Item::new);
    public static final Item VIOLET_STONE = registerItem("violet_stone", Item::new);
    public static final Item ORANGE_STONE = registerItem("orange_stone", Item::new);

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, name)))));
    }

    public static void registerModItems() {
        MarvelOres.LOGGER.info("Registering Mod Items for " + MarvelOres.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(VIBRANIUM);
            output.accept(RAW_VIBRANIUM);

            output.accept(ADAMANTIUM);
            output.accept(RAW_ADAMANTIUM);
        });
    }
}