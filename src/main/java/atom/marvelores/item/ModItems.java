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
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MarvelOres.MOD_ID);

    public static final RegistryObject<Item> VIBRANIUM = ITEMS.register("vibranium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_VIBRANIUM = ITEMS.register("raw_vibranium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_POWDER = ITEMS.register("vibranium_powder", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_STICK = ITEMS.register("vibranium_stick", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_CORE = ITEMS.register("vibranium_core", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MAPLE_STICK = ITEMS.register("maple_stick", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ADAMANTIUM = ITEMS.register("adamantium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_ADAMANTIUM = ITEMS.register("raw_adamantium", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TITANE = ITEMS.register("titane", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_TITANE = ITEMS.register("raw_titane", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> URU = ITEMS.register("uru", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_URU = ITEMS.register("raw_uru", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GOLD_PLATE = ITEMS.register("gold_plate", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> VIBRANIUM_SWORD = ITEMS.register("vibranium_sword",
            () -> new SwordItem(ModToolMaterials.VIBRANIUM, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_PICKAXE = ITEMS.register("vibranium_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.VIBRANIUM, 1, -2.8f, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_SHOVEL = ITEMS.register("vibranium_shovel",
            () -> new ShovelItem(ModToolMaterials.VIBRANIUM, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_AXE = ITEMS.register("vibranium_axe",
            () -> new AxeItem(ModToolMaterials.VIBRANIUM, 6.0f, -3.2f, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_HOE = ITEMS.register("vibranium_hoe",
            () -> new HoeItem(ModToolMaterials.VIBRANIUM, 0, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> ADAMANTIUM_SWORD = ITEMS.register("adamantium_sword",
            () -> new SwordItem(ModToolMaterials.ADAMANTIUM, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_PICKAXE = ITEMS.register("adamantium_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.ADAMANTIUM, 1, -2.8f, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_SHOVEL = ITEMS.register("adamantium_shovel",
            () -> new ShovelItem(ModToolMaterials.ADAMANTIUM, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_AXE = ITEMS.register("adamantium_axe",
            () -> new AxeItem(ModToolMaterials.ADAMANTIUM, 6.0f, -3.2f, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_HOE = ITEMS.register("adamantium_hoe",
            () -> new HoeItem(ModToolMaterials.ADAMANTIUM, 0, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> TITANE_SWORD = ITEMS.register("titane_sword",
            () -> new SwordItem(ModToolMaterials.TITANE, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_PICKAXE = ITEMS.register("titane_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.TITANE, 1, -2.8f, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_SHOVEL = ITEMS.register("titane_shovel",
            () -> new ShovelItem(ModToolMaterials.TITANE, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_AXE = ITEMS.register("titane_axe",
            () -> new AxeItem(ModToolMaterials.TITANE, 6.0f, -3.2f, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_HOE = ITEMS.register("titane_hoe",
            () -> new HoeItem(ModToolMaterials.TITANE, 0, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> URU_SWORD = ITEMS.register("uru_sword",
            () -> new SwordItem(ModToolMaterials.URU, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> URU_PICKAXE = ITEMS.register("uru_pickaxe",
            () -> new PickaxeItem(ModToolMaterials.URU, 1, -2.8f, new Item.Properties()));
    public static final RegistryObject<Item> URU_SHOVEL = ITEMS.register("uru_shovel",
            () -> new ShovelItem(ModToolMaterials.URU, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistryObject<Item> URU_AXE = ITEMS.register("uru_axe",
            () -> new StormBreakerItem(ModToolMaterials.URU, 6.0f, -3.2f, new Item.Properties()));
    public static final RegistryObject<Item> URU_HOE = ITEMS.register("uru_hoe",
            () -> new HoeItem(ModToolMaterials.URU, 0, -3.0f, new Item.Properties()));
    public static final RegistryObject<Item> URU_HAMMER = ITEMS.register("uru_hammer",
            () -> new HammerItem(ModToolMaterials.URU, 7, -3.4f, new Item.Properties()));
    public static final RegistryObject<Item> URU_DOUBLESWORD = ITEMS.register("uru_doublesword",
            () -> new SwordItem(ModToolMaterials.URU, 6, -2.4f, new Item.Properties()));

    public static final RegistryObject<Item> VIBRANIUM_HELMET = ITEMS.register("vibranium_helmet",
            () -> new ModArmorItem(ModArmorMaterials.VIBRANIUM, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_CHESTPLATE = ITEMS.register("vibranium_chestplate",
            () -> new ArmorItem(ModArmorMaterials.VIBRANIUM, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_LEGGINGS = ITEMS.register("vibranium_leggings",
            () -> new ArmorItem(ModArmorMaterials.VIBRANIUM, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> VIBRANIUM_BOOTS = ITEMS.register("vibranium_boots",
            () -> new ArmorItem(ModArmorMaterials.VIBRANIUM, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> ADAMANTIUM_HELMET = ITEMS.register("adamantium_helmet",
            () -> new ModArmorItem(ModArmorMaterials.ADAMANTIUM, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_CHESTPLATE = ITEMS.register("adamantium_chestplate",
            () -> new ArmorItem(ModArmorMaterials.ADAMANTIUM, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_LEGGINGS = ITEMS.register("adamantium_leggings",
            () -> new ArmorItem(ModArmorMaterials.ADAMANTIUM, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> ADAMANTIUM_BOOTS = ITEMS.register("adamantium_boots",
            () -> new ArmorItem(ModArmorMaterials.ADAMANTIUM, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> TITANE_HELMET = ITEMS.register("titane_helmet",
            () -> new ModArmorItem(ModArmorMaterials.TITANE, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_CHESTPLATE = ITEMS.register("titane_chestplate",
            () -> new ModArmorItem(ModArmorMaterials.TITANE, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_LEGGINGS = ITEMS.register("titane_leggings",
            () -> new ModArmorItem(ModArmorMaterials.TITANE, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> TITANE_BOOTS = ITEMS.register("titane_boots",
            () -> new ModArmorItem(ModArmorMaterials.TITANE, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> VIBRANIUM_SHIELD = ITEMS.register("vibranium_shield",
            () -> new ShieldItem(new Item.Properties().durability(5000)));

    public static final RegistryObject<Item> HAWKEYE_BOW = ITEMS.register("hawkeye_bow",
            () -> new BowItem(new Item.Properties().durability(800)) {
                @Override
                public int getEnchantmentValue() {
                    return 12;
                }
            });

    public static final RegistryObject<Item> EXPLOSIVE_ARROW = ITEMS.register("explosive_arrow",
            () -> new ExplosiveArrowItem(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> HEARTSHAPEDSOUP = ITEMS.register("heartshapedsoup",
            () -> new Item(new Item.Properties().food(ModFoods.HEARTSHAPEDSOUP)));
    public static final RegistryObject<Item> HEARTSHAPED_PLANT = ITEMS.register("heartshaped_plant",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HEARTSHAPED_SEEDS = ITEMS.register("heartshaped_seeds",
            () -> new ItemNameBlockItem(ModBlocks.HEARTSHAPED_CROP.get(), new Item.Properties()));

    public static final RegistryObject<Item> THANOS_SPAWN_EGG = ITEMS.register("thanos_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.THANOS, 0x6B2C8A, 0xF0C040, new Item.Properties()));

    public static final RegistryObject<Item> THANOS_GAUNTLET = ITEMS.register("thanos_gauntlet",
            () -> new ThanosGauntletItem(ModToolMaterials.URU, 6.0f, -2.4f, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BLUE_STONE = ITEMS.register("blue_stone", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GREEN_STONE = ITEMS.register("green_stone", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ORANGE_STONE = ITEMS.register("orange_stone", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RED_STONE = ITEMS.register("red_stone", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VIOLET_STONE = ITEMS.register("violet_stone", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> YELLOW_STONE = ITEMS.register("yellow_stone", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
