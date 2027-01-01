package atom.marvelores.item;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.food.ModFoods;
import atom.marvelores.item.custom.ExplosiveArrowItem;
import atom.marvelores.item.custom.HammerItem;
import atom.marvelores.item.custom.ModArmorItem;
import atom.marvelores.item.custom.StormBreakerItem;
import atom.marvelores.item.custom.ThanosGauntletItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

public class ModItems {
    public static final Item VIBRANIUM = registerItem("vibranium", new Item(new Item.Properties()));
    public static final Item RAW_VIBRANIUM = registerItem("raw_vibranium", new Item(new Item.Properties()));
    public static final Item VIBRANIUM_POWDER = registerItem("vibranium_powder", new Item(new Item.Properties()));
    public static final Item VIBRANIUM_STICK = registerItem("vibranium_stick", new Item(new Item.Properties()));
    public static final Item VIBRANIUM_CORE = registerItem("vibranium_core", new Item(new Item.Properties()));

    public static final Item MAPLE_STICK = registerItem("maple_stick", new Item(new Item.Properties()));

    public static final Item ADAMANTIUM = registerItem("adamantium", new Item(new Item.Properties()));
    public static final Item RAW_ADAMANTIUM = registerItem("raw_adamantium", new Item(new Item.Properties()));

    public static final Item TITANE = registerItem("titane", new Item(new Item.Properties()));
    public static final Item RAW_TITANE = registerItem("raw_titane", new Item(new Item.Properties()));

    public static final Item URU = registerItem("uru", new Item(new Item.Properties()));
    public static final Item RAW_URU = registerItem("raw_uru", new Item(new Item.Properties()));

    public static final Item GOLD_PLATE = registerItem("gold_plate", new Item(new Item.Properties()));

    public static final Item VIBRANIUM_SWORD = registerItem("vibranium_sword",
            new SwordItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.VIBRANIUM, 3, -2.4f))));
    public static final Item VIBRANIUM_PICKAXE = registerItem("vibranium_pickaxe",
            new PickaxeItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.VIBRANIUM, 1, -2.8f))));
    public static final Item VIBRANIUM_SHOVEL = registerItem("vibranium_shovel",
            new ShovelItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.VIBRANIUM, 1.5f, -3.0f))));
    public static final Item VIBRANIUM_AXE = registerItem("vibranium_axe",
            new AxeItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.VIBRANIUM, 6.0f, -3.2f))));
    public static final Item VIBRANIUM_HOE = registerItem("vibranium_hoe",
            new HoeItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.VIBRANIUM, 0.0f, -3.0f))));

    public static final Item ADAMANTIUM_SWORD = registerItem("adamantium_sword",
            new SwordItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.ADAMANTIUM, 3, -2.4f))));
    public static final Item ADAMANTIUM_PICKAXE = registerItem("adamantium_pickaxe",
            new PickaxeItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.ADAMANTIUM, 1, -2.8f))));
    public static final Item ADAMANTIUM_SHOVEL = registerItem("adamantium_shovel",
            new ShovelItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.ADAMANTIUM, 1.5f, -3.0f))));
    public static final Item ADAMANTIUM_AXE = registerItem("adamantium_axe",
            new AxeItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.ADAMANTIUM, 6.0f, -3.2f))));
    public static final Item ADAMANTIUM_HOE = registerItem("adamantium_hoe",
            new HoeItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.ADAMANTIUM, 0.0f, -3.0f))));

    public static final Item TITANE_SWORD = registerItem("titane_sword",
            new SwordItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.TITANE, 3, -2.4f))));
    public static final Item TITANE_PICKAXE = registerItem("titane_pickaxe",
            new PickaxeItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.TITANE, 1, -2.8f))));
    public static final Item TITANE_SHOVEL = registerItem("titane_shovel",
            new ShovelItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.TITANE, 1.5f, -3.0f))));
    public static final Item TITANE_AXE = registerItem("titane_axe",
            new AxeItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.TITANE, 6.0f, -3.2f))));
    public static final Item TITANE_HOE = registerItem("titane_hoe",
            new HoeItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.TITANE, 0.0f, -3.0f))));

    public static final Item URU_SWORD = registerItem("uru_sword",
            new SwordItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.URU, 3, -2.4f))));
    public static final Item URU_PICKAXE = registerItem("uru_pickaxe",
            new PickaxeItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.URU, 1, -2.8f))));
    public static final Item URU_SHOVEL = registerItem("uru_shovel",
            new ShovelItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.URU, 1.5f, -3.0f))));
    public static final Item URU_AXE = registerItem("uru_axe",
            new StormBreakerItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.URU, 6.0f, -3.2f))));
    public static final Item URU_HOE = registerItem("uru_hoe",
            new HoeItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.URU, 0.0f, -3.0f))));
    public static final Item URU_HAMMER = registerItem("uru_hammer",
            new HammerItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.URU, 7.0f, -3.4f))));
    public static final Item URU_DOUBLESWORD = registerItem("uru_doublesword",
            new SwordItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.URU, 6, -2.4f))));

    public static final Item VIBRANIUM_HELMET = registerItem("vibranium_helmet",
            new ModArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(750))));
    public static final Item VIBRANIUM_CHESTPLATE = registerItem("vibranium_chestplate",
            new ArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(750))));
    public static final Item VIBRANIUM_LEGGINGS = registerItem("vibranium_leggings",
            new ArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(750))));
    public static final Item VIBRANIUM_BOOTS = registerItem("vibranium_boots",
            new ArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(750))));

    public static final Item ADAMANTIUM_HELMET = registerItem("adamantium_helmet",
            new ModArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(750))));
    public static final Item ADAMANTIUM_CHESTPLATE = registerItem("adamantium_chestplate",
            new ArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(750))));
    public static final Item ADAMANTIUM_LEGGINGS = registerItem("adamantium_leggings",
            new ArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(750))));
    public static final Item ADAMANTIUM_BOOTS = registerItem("adamantium_boots",
            new ArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(750))));

    public static final Item TITANE_HELMET = registerItem("titane_helmet",
            new ModArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(300))));
    public static final Item TITANE_CHESTPLATE = registerItem("titane_chestplate",
            new ArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(300))));
    public static final Item TITANE_LEGGINGS = registerItem("titane_leggings",
            new ArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(300))));
    public static final Item TITANE_BOOTS = registerItem("titane_boots",
            new ArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(300))));

    public static final Item VIBRANIUM_SHIELD = registerItem("vibranium_shield",
            new ShieldItem(new Item.Properties().durability(5000).component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)));

    public static final Item HAWKEYE_BOW = registerItem("hawkeye_bow",
            new BowItem(new Item.Properties().durability(800)) {
                @Override
                public int getEnchantmentValue() {
                    return 12;
                }
            });

    public static final Item EXPLOSIVE_ARROW = registerItem("explosive_arrow",
            new ExplosiveArrowItem(new Item.Properties().stacksTo(64)));

    public static final Item HEARTSHAPEDSOUP = registerItem("heartshapedsoup",
            new Item(new Item.Properties().food(ModFoods.HEARTSHAPEDSOUP).stacksTo(8)));

    public static final Item HEARTSHAPED_PLANT = registerItem("heartshaped_plant",
            new Item(new Item.Properties()));

    public static final Item HEARTSHAPED_SEEDS = registerItem("heartshaped_seeds",
            new ItemNameBlockItem(ModBlocks.HEARTSHAPED_CROP, new Item.Properties()));

    public static final Item THANOS_SPAWN_EGG = registerItem("thanos_spawn_egg",
            new SpawnEggItem(ModEntities.THANOS, 0x4A2B6E, 0xD4AF37, new Item.Properties()));

    public static final Item THANOS_GAUNTLET = registerItem("thanos_gauntlet",
            new ThanosGauntletItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.URU, 7.0f, -1.4f))));

    public static final Item RED_STONE = registerItem("red_stone", new Item(new Item.Properties()));
    public static final Item BLUE_STONE = registerItem("blue_stone", new Item(new Item.Properties()));
    public static final Item GREEN_STONE = registerItem("green_stone", new Item(new Item.Properties()));
    public static final Item YELLOW_STONE = registerItem("yellow_stone", new Item(new Item.Properties()));
    public static final Item VIOLET_STONE = registerItem("violet_stone", new Item(new Item.Properties()));
    public static final Item ORANGE_STONE = registerItem("orange_stone", new Item(new Item.Properties()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, name), item);
    }

    public static void registerModItems() {
        MarvelOres.LOGGER.info("Registering Mod Items for " + MarvelOres.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(VIBRANIUM);
            entries.accept(RAW_VIBRANIUM);
            entries.accept(ADAMANTIUM);
            entries.accept(RAW_ADAMANTIUM);
        });
    }
}
