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
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MarvelOres.MOD_ID);

    public static final DeferredItem<Item> VIBRANIUM = ITEMS.register("vibranium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_VIBRANIUM = ITEMS.register("raw_vibranium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> VIBRANIUM_POWDER = ITEMS.register("vibranium_powder", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> VIBRANIUM_STICK = ITEMS.register("vibranium_stick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> VIBRANIUM_CORE = ITEMS.register("vibranium_core", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MAPLE_STICK = ITEMS.register("maple_stick", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ADAMANTIUM = ITEMS.register("adamantium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_ADAMANTIUM = ITEMS.register("raw_adamantium", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TITANE = ITEMS.register("titane", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TITANE = ITEMS.register("raw_titane", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> URU = ITEMS.register("uru", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_URU = ITEMS.register("raw_uru", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> GOLD_PLATE = ITEMS.register("gold_plate", () -> new Item(new Item.Properties()));

    public static final DeferredItem<SwordItem> VIBRANIUM_SWORD = ITEMS.register("vibranium_sword",
            () -> new SwordItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.VIBRANIUM, 3, -2.4f))));
    public static final DeferredItem<PickaxeItem> VIBRANIUM_PICKAXE = ITEMS.register("vibranium_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.VIBRANIUM, 1, -2.8f))));
    public static final DeferredItem<ShovelItem> VIBRANIUM_SHOVEL = ITEMS.register("vibranium_shovel",
            () -> new ShovelItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.VIBRANIUM, 1.5f, -3.0f))));
    public static final DeferredItem<AxeItem> VIBRANIUM_AXE = ITEMS.register("vibranium_axe",
            () -> new AxeItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.VIBRANIUM, 6.0f, -3.2f))));
    public static final DeferredItem<HoeItem> VIBRANIUM_HOE = ITEMS.register("vibranium_hoe",
            () -> new HoeItem(ModToolMaterials.VIBRANIUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.VIBRANIUM, 0.0f, -3.0f))));

    public static final DeferredItem<SwordItem> ADAMANTIUM_SWORD = ITEMS.register("adamantium_sword",
            () -> new SwordItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.ADAMANTIUM, 3, -2.4f))));
    public static final DeferredItem<PickaxeItem> ADAMANTIUM_PICKAXE = ITEMS.register("adamantium_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.ADAMANTIUM, 1, -2.8f))));
    public static final DeferredItem<ShovelItem> ADAMANTIUM_SHOVEL = ITEMS.register("adamantium_shovel",
            () -> new ShovelItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.ADAMANTIUM, 1.5f, -3.0f))));
    public static final DeferredItem<AxeItem> ADAMANTIUM_AXE = ITEMS.register("adamantium_axe",
            () -> new AxeItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.ADAMANTIUM, 6.0f, -3.2f))));
    public static final DeferredItem<HoeItem> ADAMANTIUM_HOE = ITEMS.register("adamantium_hoe",
            () -> new HoeItem(ModToolMaterials.ADAMANTIUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.ADAMANTIUM, 0.0f, -3.0f))));

    public static final DeferredItem<SwordItem> TITANE_SWORD = ITEMS.register("titane_sword",
            () -> new SwordItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.TITANE, 3, -2.4f))));
    public static final DeferredItem<PickaxeItem> TITANE_PICKAXE = ITEMS.register("titane_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.TITANE, 1, -2.8f))));
    public static final DeferredItem<ShovelItem> TITANE_SHOVEL = ITEMS.register("titane_shovel",
            () -> new ShovelItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.TITANE, 1.5f, -3.0f))));
    public static final DeferredItem<AxeItem> TITANE_AXE = ITEMS.register("titane_axe",
            () -> new AxeItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.TITANE, 6.0f, -3.2f))));
    public static final DeferredItem<HoeItem> TITANE_HOE = ITEMS.register("titane_hoe",
            () -> new HoeItem(ModToolMaterials.TITANE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.TITANE, 0.0f, -3.0f))));

    public static final DeferredItem<SwordItem> URU_SWORD = ITEMS.register("uru_sword",
            () -> new SwordItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.URU, 3, -2.4f))));
    public static final DeferredItem<PickaxeItem> URU_PICKAXE = ITEMS.register("uru_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.URU, 1, -2.8f))));
    public static final DeferredItem<ShovelItem> URU_SHOVEL = ITEMS.register("uru_shovel",
            () -> new ShovelItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolMaterials.URU, 1.5f, -3.0f))));
    public static final DeferredItem<StormBreakerItem> URU_AXE = ITEMS.register("uru_axe",
            () -> new StormBreakerItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.URU, 6.0f, -3.2f))));
    public static final DeferredItem<HoeItem> URU_HOE = ITEMS.register("uru_hoe",
            () -> new HoeItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolMaterials.URU, 0.0f, -3.0f))));
    public static final DeferredItem<HammerItem> URU_HAMMER = ITEMS.register("uru_hammer",
            () -> new HammerItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolMaterials.URU, 7.0f, -3.4f))));
    public static final DeferredItem<SwordItem> URU_DOUBLESWORD = ITEMS.register("uru_doublesword",
            () -> new SwordItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolMaterials.URU, 6, -2.4f))));

    public static final DeferredItem<ArmorItem> VIBRANIUM_HELMET = ITEMS.register("vibranium_helmet",
            () -> new ModArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(750))));
    public static final DeferredItem<ArmorItem> VIBRANIUM_CHESTPLATE = ITEMS.register("vibranium_chestplate",
            () -> new ArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(750))));
    public static final DeferredItem<ArmorItem> VIBRANIUM_LEGGINGS = ITEMS.register("vibranium_leggings",
            () -> new ArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(750))));
    public static final DeferredItem<ArmorItem> VIBRANIUM_BOOTS = ITEMS.register("vibranium_boots",
            () -> new ArmorItem(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(750))));

    public static final DeferredItem<ArmorItem> ADAMANTIUM_HELMET = ITEMS.register("adamantium_helmet",
            () -> new ModArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(750))));
    public static final DeferredItem<ArmorItem> ADAMANTIUM_CHESTPLATE = ITEMS.register("adamantium_chestplate",
            () -> new ArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(750))));
    public static final DeferredItem<ArmorItem> ADAMANTIUM_LEGGINGS = ITEMS.register("adamantium_leggings",
            () -> new ArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(750))));
    public static final DeferredItem<ArmorItem> ADAMANTIUM_BOOTS = ITEMS.register("adamantium_boots",
            () -> new ArmorItem(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(750))));

    public static final DeferredItem<ArmorItem> TITANE_HELMET = ITEMS.register("titane_helmet",
            () -> new ModArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(300))));
    public static final DeferredItem<ArmorItem> TITANE_CHESTPLATE = ITEMS.register("titane_chestplate",
            () -> new ArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(300))));
    public static final DeferredItem<ArmorItem> TITANE_LEGGINGS = ITEMS.register("titane_leggings",
            () -> new ArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(300))));
    public static final DeferredItem<ArmorItem> TITANE_BOOTS = ITEMS.register("titane_boots",
            () -> new ArmorItem(ModArmorMaterials.TITANE_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(300))));

    public static final DeferredItem<ShieldItem> VIBRANIUM_SHIELD = ITEMS.register("vibranium_shield",
            () -> new ShieldItem(new Item.Properties().durability(5000).component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)));

    public static final DeferredItem<BowItem> HAWKEYE_BOW = ITEMS.register("hawkeye_bow",
            () -> new BowItem(new Item.Properties().durability(800)) {
                @Override
                public int getEnchantmentValue() {
                    return 12;
                }
            });

    public static final DeferredItem<ExplosiveArrowItem> EXPLOSIVE_ARROW = ITEMS.register("explosive_arrow",
            () -> new ExplosiveArrowItem(new Item.Properties().stacksTo(64)));

    public static final DeferredItem<Item> HEARTSHAPEDSOUP = ITEMS.register("heartshapedsoup",
            () -> new Item(new Item.Properties().food(ModFoods.HEARTSHAPEDSOUP).stacksTo(8)));

    public static final DeferredItem<Item> HEARTSHAPED_PLANT = ITEMS.register("heartshaped_plant",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> HEARTSHAPED_SEEDS = ITEMS.register("heartshaped_seeds",
            () -> new ItemNameBlockItem(ModBlocks.HEARTSHAPED_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> THANOS_SPAWN_EGG = ITEMS.register("thanos_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.THANOS, 0x4A2B6E, 0xD4AF37, new Item.Properties()));

    public static final DeferredItem<ThanosGauntletItem> THANOS_GAUNTLET = ITEMS.register("thanos_gauntlet",
            () -> new ThanosGauntletItem(ModToolMaterials.URU, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolMaterials.URU, 7.0f, -1.4f))));

    public static final DeferredItem<Item> RED_STONE = ITEMS.register("red_stone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLUE_STONE = ITEMS.register("blue_stone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GREEN_STONE = ITEMS.register("green_stone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> YELLOW_STONE = ITEMS.register("yellow_stone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> VIOLET_STONE = ITEMS.register("violet_stone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORANGE_STONE = ITEMS.register("orange_stone", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
