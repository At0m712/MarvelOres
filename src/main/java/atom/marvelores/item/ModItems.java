package atom.marvelores.item;

import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.food.ModFoods;
import atom.marvelores.item.custom.ExplosiveArrowItem;
import atom.marvelores.item.custom.HammerItem;
import atom.marvelores.item.custom.ModArmorItem;
import atom.marvelores.item.custom.StormBreakerItem;
import atom.marvelores.item.custom.ThanosGauntletItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import atom.marvelores.MarvelOres;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.item.*;
import net.minecraft.item.consume.UseAction;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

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
            setting -> new Item(setting.sword(ModToolMaterials.VIBRANIUM, 3, -2.4f)));

    public static final Item VIBRANIUM_PICKAXE = registerItem("vibranium_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.VIBRANIUM, 1, -2.8f)));
    public static final Item VIBRANIUM_SHOVEL = registerItem("vibranium_shovel",
            setting -> new ShovelItem(ModToolMaterials.VIBRANIUM, 1.5f, -3.0f, setting));
    public static final Item VIBRANIUM_AXE = registerItem("vibranium_axe",
            setting -> new AxeItem(ModToolMaterials.VIBRANIUM, 6, -3.2f, setting));
    public static final Item VIBRANIUM_HOE = registerItem("vibranium_hoe",
            setting -> new HoeItem(ModToolMaterials.VIBRANIUM, 0, -3f, setting));
    public static final Item VIBRANIUM_SPEAR = registerItem("vibranium_spear",
            properties -> new Item(properties.spear(ModToolMaterials.VIBRANIUM, 0.95F, 0.95F, 0.6F,
                    2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F)));


    public static final Item ADAMANTIUM_SWORD = registerItem("adamantium_sword",
            setting -> new Item(setting.sword(ModToolMaterials.VIBRANIUM, 3, -2.4f)));

    public static final Item ADAMANTIUM_PICKAXE = registerItem("adamantium_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.ADAMANTIUM, 1, -2.8f)));
    public static final Item ADAMANTIUM_SHOVEL = registerItem("adamantium_shovel",
            setting -> new ShovelItem(ModToolMaterials.ADAMANTIUM, 1.5f, -3.0f, setting));
    public static final Item ADAMANTIUM_AXE = registerItem("adamantium_axe",
            setting -> new AxeItem(ModToolMaterials.ADAMANTIUM, 6, -3.2f, setting));
    public static final Item ADAMANTIUM_HOE = registerItem("adamantium_hoe",
            setting -> new HoeItem(ModToolMaterials.ADAMANTIUM, 0, -3f, setting));

    public static final Item TITANE_SWORD = registerItem("titane_sword",
            setting -> new Item(setting.sword(ModToolMaterials.TITANE, 3, -2.4f)));
    public static final Item TITANE_PICKAXE = registerItem("titane_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.TITANE, 1, -2.8f)));
    public static final Item TITANE_SHOVEL = registerItem("titane_shovel",
            setting -> new ShovelItem(ModToolMaterials.TITANE, 1.5f, -3.0f, setting));
    public static final Item TITANE_AXE = registerItem("titane_axe",
            setting -> new AxeItem(ModToolMaterials.TITANE, 6, -3.2f, setting));
    public static final Item TITANE_HOE = registerItem("titane_hoe",
            setting -> new HoeItem(ModToolMaterials.TITANE, 0, -3f, setting));


    public static final Item URU_SWORD = registerItem("uru_sword",
            setting -> new Item(setting.sword(ModToolMaterials.URU, 3, -2.4f)));
    public static final Item URU_PICKAXE = registerItem("uru_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.URU, 1, -2.8f)));
    public static final Item URU_SHOVEL = registerItem("uru_shovel",
            setting -> new ShovelItem(ModToolMaterials.URU, 1.5f, -3.0f, setting));
    public static final Item URU_AXE = registerItem("uru_axe",
            setting -> new StormBreakerItem(ModToolMaterials.URU, 6, -3.2f, setting));
    public static final Item URU_HOE = registerItem("uru_hoe",
            setting -> new HoeItem(ModToolMaterials.URU, 0, -3f, setting));

    public static final Item URU_HAMMER = registerItem("uru_hammer",
            setting -> new HammerItem(ModToolMaterials.URU, 7, -3.4f, setting));
    public static final Item URU_DOUBLESWORD = registerItem("uru_doublesword",
            setting -> new Item(setting.sword(ModToolMaterials.URU, 6, -2.4f)));
    public static final Item URU_SPEAR = registerItem("uru_spear",
            properties -> new Item(properties.spear(ModToolMaterials.URU, 0.95F, 0.95F, 0.6F,
                    2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F)));


    public static final Item VIBRANIUM_HELMET = registerItem("vibranium_helmet",
            setting -> new ModArmorItem(setting.armor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, EquipmentType.HELMET)));
    public static final Item VIBRANIUM_CHESTPLATE = registerItem("vibranium_chestplate",
            setting -> new Item(setting.armor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, EquipmentType.CHESTPLATE)));
    public static final Item VIBRANIUM_LEGGINGS = registerItem("vibranium_leggings",
            setting -> new Item(setting.armor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, EquipmentType.LEGGINGS)));
    public static final Item VIBRANIUM_BOOTS = registerItem("vibranium_boots",
            setting -> new Item(setting.armor(ModArmorMaterials.VIBRANIUM_ARMOR_MATERIAL, EquipmentType.BOOTS)));


    public static final Item ADAMANTIUM_HELMET = registerItem("adamantium_helmet",
            setting -> new ModArmorItem(setting.armor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, EquipmentType.HELMET)));
    public static final Item ADAMANTIUM_CHESTPLATE = registerItem("adamantium_chestplate",
            setting -> new Item(setting.armor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, EquipmentType.CHESTPLATE)));
    public static final Item ADAMANTIUM_LEGGINGS = registerItem("adamantium_leggings",
            setting -> new Item(setting.armor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, EquipmentType.LEGGINGS)));
    public static final Item ADAMANTIUM_BOOTS = registerItem("adamantium_boots",
            setting -> new Item(setting.armor(ModArmorMaterials.ADAMANTIUM_ARMOR_MATERIAL, EquipmentType.BOOTS)));

    public static final Item TITANE_HELMET = registerItem("titane_helmet",
            setting -> new ModArmorItem(setting.armor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, EquipmentType.HELMET)));
    public static final Item TITANE_CHESTPLATE = registerItem("titane_chestplate",
            setting -> new Item(setting.armor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, EquipmentType.CHESTPLATE)));
    public static final Item TITANE_LEGGINGS = registerItem("titane_leggings",
            setting -> new Item(setting.armor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, EquipmentType.LEGGINGS)));
    public static final Item TITANE_BOOTS = registerItem("titane_boots",
            setting -> new Item(setting.armor(ModArmorMaterials.TITANE_ARMOR_MATERIAL, EquipmentType.BOOTS)));


    public static final Item IRON_MAN_HELMET = TITANE_HELMET;
    public static final Item IRON_MAN_CHESTPLATE = TITANE_CHESTPLATE;
    public static final Item IRON_MAN_LEGGINGS = TITANE_LEGGINGS;
    public static final Item IRON_MAN_BOOTS = TITANE_BOOTS;


    /* public static final Item URU_HELMET = registerItem("uru_helmet",
            setting -> new ModArmorItem(setting.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.HELMET)));
    public static final Item URU_CHESTPLATE = registerItem("uru_chestplate",
            setting -> new Item(setting.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.CHESTPLATE)));
    public static final Item URU_LEGGINGS = registerItem("uru_leggings",
            setting -> new Item(setting.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.LEGGINGS)));
    public static final Item URU_BOOTS = registerItem("uru_boots",
            setting -> new Item(setting.armor(ModArmorMaterials.URU_ARMOR_MATERIAL, EquipmentType.BOOTS))); */


    public static final Item VIBRANIUM_SHIELD = registerItem("vibranium_shield",
            setting -> new Item(setting
                    .maxDamage(5000)
                    .component(DataComponentTypes.CONSUMABLE, ConsumableComponent.builder()
                            .consumeSeconds(72000.0f)
                            .useAction(UseAction.NONE   )
                            .sound(SoundEvents.ITEM_SHIELD_BLOCK)
                            .build())
                    .component(DataComponentTypes.BLOCKS_ATTACKS, new BlocksAttacksComponent(
                            0.25f,
                            1.0f,
                            List.of(new BlocksAttacksComponent.DamageReduction(
                                    90.0f,
                                    Optional.empty(),
                                    0.0f,
                                    1.0f
                            )),
                            new BlocksAttacksComponent.ItemDamage(3.0f, 1.0f, 1.0f),
                            Optional.of(DamageTypeTags.BYPASSES_SHIELD),
                            Optional.of(SoundEvents.ITEM_SHIELD_BLOCK),
                            Optional.of(SoundEvents.ITEM_SHIELD_BREAK)
                    ))));


    public static final Item HAWKEYE_BOW = registerItem("hawkeye_bow",
            setting -> new BowItem(setting.maxDamage(800).enchantable(12)));

    public static final Item EXPLOSIVE_ARROW = registerItem("explosive_arrow",
            settings -> new ExplosiveArrowItem(settings.maxCount(64)));

    public static final Item HEARTSHAPEDSOUP = registerItem("heartshapedsoup",
            settings -> new Item(settings.food(ModFoods.HEARTSHAPEDSOUP, ModFoods.HEARTSHAPEDSOUP_CONSUMABLE).maxCount(8)));

    public static final Item HEARTSHAPED_PLANT = registerItem("heartshaped_plant", Item::new);

    public static final Item HEARTSHAPED_SEEDS = registerItem("heartshaped_seeds",
            settings -> new BlockItem(ModBlocks.HEARTSHAPED_CROP, settings.useItemPrefixedTranslationKey()));

    public static final Item THANOS_SPAWN_EGG = registerItem("thanos_spawn_egg",
            settings -> new SpawnEggItem(settings.spawnEgg(ModEntities.THANOS)));

    public static final Item THANOS_GAUNTLET = registerItem("thanos_gauntlet",
            settings -> new ThanosGauntletItem(ModToolMaterials.URU, 7, -1.4f, settings));

    public static final Item RED_STONE = registerItem("red_stone", Item::new);
    public static final Item BLUE_STONE = registerItem("blue_stone", Item::new);
    public static final Item GREEN_STONE = registerItem("green_stone", Item::new);
    public static final Item YELLOW_STONE = registerItem("yellow_stone", Item::new);
    public static final Item VIOLET_STONE = registerItem("violet_stone", Item::new);
    public static final Item ORANGE_STONE = registerItem("orange_stone", Item::new);



    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(MarvelOres.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MarvelOres.MOD_ID, name)))));
    }
    public static void registerModItems() {
        MarvelOres.LOGGER.info("Registering Mod Items for " + MarvelOres.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(VIBRANIUM);
            entries.add(RAW_VIBRANIUM);

            entries.add(ADAMANTIUM);
            entries.add(RAW_ADAMANTIUM);

            entries.add(TITANE);
            entries.add(RAW_TITANE);

            entries.add(URU);
            entries.add(RAW_URU);
        });
    }
}