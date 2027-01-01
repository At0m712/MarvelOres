package atom.marvelores.block;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.custom.AdamantiumFurnaceBlock;
import atom.marvelores.block.custom.CrusherBlock;
import atom.marvelores.block.custom.HeartshapedCropBlock;
import atom.marvelores.block.custom.TitanPortalBlock;
import atom.marvelores.block.custom.VibraniumFurnaceBlock;
import atom.marvelores.worldgen.tree.ModTreeGrowers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.List;

public class ModBlocks {
    public static final Block VIBRANIUM_BLOCK = registerBlock("vibranium_block",
            new Block(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final Block RAW_VIBRANIUM_BLOCK = registerBlock("raw_vibranium_block",
            new Block(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final Block VIBRANIUM_ORE = registerBlock("vibranium_ore",
            new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final Block VIBRANIUM_DEEPSLATE_ORE = registerBlock("vibranium_deepslate_ore",
            new DropExperienceBlock(UniformInt.of(3, 6),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block ADAMANTIUM_BLOCK = registerBlock("adamantium_block",
            new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final Block ADAMANTIUM_ORE = registerBlock("adamantium_ore",
            new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final Block ADAMANTIUM_DEEPSLATE_ORE = registerBlock("adamantium_deepslate_ore",
            new DropExperienceBlock(UniformInt.of(4, 6),
                    BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block TITANE_BLOCK = registerBlock("titane_block",
            new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final Block TITANE_ORE = registerBlock("titane_ore",
            new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final Block TITANE_DEEPSLATE_ORE = registerBlock("titane_deepslate_ore",
            new DropExperienceBlock(UniformInt.of(4, 6),
                    BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block URU_BLOCK = registerBlock("uru_block",
            new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final Block URU_ORE = registerBlock("uru_ore",
            new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final Block CRUSHER = registerBlock("crusher",
            new CrusherBlock(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final Block VIBRANIUM_FURNACE = registerBlock("vibranium_furnace",
            new VibraniumFurnaceBlock(BlockBehaviour.Properties.of().strength(4.0f).requiresCorrectToolForDrops().lightLevel(Blocks.litBlockEmission(13))));

    public static final Block ADAMANTIUM_FURNACE = registerBlock("adamantium_furnace",
            new AdamantiumFurnaceBlock(BlockBehaviour.Properties.of().strength(5.0f).requiresCorrectToolForDrops().lightLevel(Blocks.litBlockEmission(13))));

    public static final Block MAPLE_LOG = registerBlock("maple_log",
            new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava()));

    public static final Block MAPLE_WOOD = registerBlock("maple_wood",
            new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava()));

    public static final Block MAPLE_PLANKS = registerBlock("maple_planks",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final Block MAPLE_LEAVES = registerBlock("maple_leaves",
            new CherryLeavesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                    .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating((s, l, p) -> false)
                    .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor((s, l, p) -> false)));

    public static final Block MAPLE_SAPLING = registerBlock("maple_sapling",
            new SaplingBlock(ModTreeGrowers.MAPLE, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                    .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final Block POTTED_MAPLE_SAPLING = registerBlockWithoutBlockItem("potted_maple_sapling",
            new FlowerPotBlock(MAPLE_SAPLING, BlockBehaviour.Properties.of()
                    .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final Block MAPLE_STAIRS = registerBlock("maple_stairs",
            new StairBlock(ModBlocks.MAPLE_PLANKS.defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                            .sound(SoundType.WOOD)));

    public static final Block MAPLE_SLAB = registerBlock("maple_slab",
            new SlabBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final Block MAPLE_BUTTON = registerBlock("maple_button",
            new ButtonBlock(BlockSetType.OAK, 20,
                    BlockBehaviour.Properties.of().strength(3f).noCollission()));

    public static final Block MAPLE_PRESSURE_PLATE = registerBlock("maple_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).forceSolidOn().instrument(NoteBlockInstrument.BASS)
                            .noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));

    public static final Block MAPLE_FENCE = registerBlock("maple_fence",
            new FenceBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final Block MAPLE_FENCE_GATE = registerBlock("maple_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                            .sound(SoundType.WOOD)));

    public static final Block MAPLE_WALL = registerBlock("maple_wall",
            new WallBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final Block MAPLE_DOOR = registerBlock("maple_door",
            new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().strength(3f).noOcclusion()));

    public static final Block MAPLE_TRAPDOOR = registerBlock("maple_trapdoor",
            new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().strength(3f).noOcclusion()));

    public static final Block HEARTSHAPED_CROP = registerBlockWithoutBlockItem("heartshaped_crop",
            new HeartshapedCropBlock(BlockBehaviour.Properties.of().noCollission().randomTicks().instabreak()
                    .sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final Block TITAN_PORTAL = registerBlock("titan_portal",
            new TitanPortalBlock(BlockBehaviour.Properties.of().strength(3f)),
            Component.translatable("tooltip.marvelores.titan_portal"));

    private static Block registerBlock(String name, Block block, Component... tooltips) {
        registerBlockItem(name, block, tooltips);
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, name), block);
    }

    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block, Component... tooltips) {
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, name),
                new BlockItem(block, new Item.Properties()) {
                    @Override
                    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                        for (Component tooltip : tooltips) {
                            tooltipComponents.add(tooltip);
                        }
                        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
                    }
                });
    }

    public static void registerModBlocks() {
        MarvelOres.LOGGER.info("Registering Mod Blocks for " + MarvelOres.MOD_ID);
    }
}
