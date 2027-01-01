package atom.marvelores.block;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.custom.AdamantiumFurnaceBlock;
import atom.marvelores.block.custom.CrusherBlock;
import atom.marvelores.block.custom.HeartshapedCropBlock;
import atom.marvelores.block.custom.TitanPortalBlock;
import atom.marvelores.block.custom.VibraniumFurnaceBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import java.util.List;
import atom.marvelores.item.ModItems;
import atom.marvelores.worldgen.tree.ModTreeGrowers;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MarvelOres.MOD_ID);

    public static final DeferredBlock<Block> VIBRANIUM_BLOCK = registerBlock("vibranium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RAW_VIBRANIUM_BLOCK = registerBlock("raw_vibranium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> VIBRANIUM_ORE = registerBlock("vibranium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> VIBRANIUM_DEEPSLATE_ORE = registerBlock("vibranium_deepslate_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 6),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> ADAMANTIUM_BLOCK = registerBlock("adamantium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ADAMANTIUM_ORE = registerBlock("adamantium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ADAMANTIUM_DEEPSLATE_ORE = registerBlock("adamantium_deepslate_ore",
            () -> new DropExperienceBlock(UniformInt.of(4, 6),
                    BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> TITANE_BLOCK = registerBlock("titane_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TITANE_ORE = registerBlock("titane_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> TITANE_DEEPSLATE_ORE = registerBlock("titane_deepslate_ore",
            () -> new DropExperienceBlock(UniformInt.of(4, 6),
                    BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> URU_BLOCK = registerBlock("uru_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> URU_ORE = registerBlock("uru_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CRUSHER = registerBlock("crusher",
            () -> new CrusherBlock(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> VIBRANIUM_FURNACE = registerBlock("vibranium_furnace",
            () -> new VibraniumFurnaceBlock(BlockBehaviour.Properties.of().strength(4.0f).requiresCorrectToolForDrops().lightLevel(state -> state.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.LIT) ? 13 : 0)));

    public static final DeferredBlock<Block> ADAMANTIUM_FURNACE = registerBlock("adamantium_furnace",
            () -> new AdamantiumFurnaceBlock(BlockBehaviour.Properties.of().strength(5.0f).requiresCorrectToolForDrops().lightLevel(state -> state.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.LIT) ? 13 : 0)));

    public static final DeferredBlock<Block> MAPLE_LOG = registerBlock("maple_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> MAPLE_WOOD = registerBlock("maple_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> MAPLE_PLANKS = registerBlock("maple_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> MAPLE_LEAVES = registerBlock("maple_leaves",
            () -> new CherryLeavesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                    .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating((s, l, p) -> false)
                    .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor((s, l, p) -> false)));

    public static final DeferredBlock<Block> MAPLE_SAPLING = registerBlock("maple_sapling",
            () -> new SaplingBlock(ModTreeGrowers.MAPLE, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                    .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> POTTED_MAPLE_SAPLING = BLOCKS.register("potted_maple_sapling",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ModBlocks.MAPLE_SAPLING, BlockBehaviour.Properties.of()
                    .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> MAPLE_STAIRS = registerBlock("maple_stairs",
            () -> new StairBlock(ModBlocks.MAPLE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                            .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> MAPLE_SLAB = registerBlock("maple_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> MAPLE_BUTTON = registerBlock("maple_button",
            () -> new ButtonBlock(BlockSetType.OAK, 20,
                    BlockBehaviour.Properties.of().strength(3f).noCollission()));

    public static final DeferredBlock<Block> MAPLE_PRESSURE_PLATE = registerBlock("maple_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK,
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).forceSolidOn().instrument(NoteBlockInstrument.BASS)
                            .noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> MAPLE_FENCE = registerBlock("maple_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> MAPLE_FENCE_GATE = registerBlock("maple_fence_gate",
            () -> new FenceGateBlock(WoodType.OAK,
                    BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                            .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> MAPLE_WALL = registerBlock("maple_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> MAPLE_DOOR = registerBlock("maple_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().strength(3f).noOcclusion()));

    public static final DeferredBlock<Block> MAPLE_TRAPDOOR = registerBlock("maple_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.of().strength(3f).noOcclusion()));

    public static final DeferredBlock<Block> HEARTSHAPED_CROP = BLOCKS.register("heartshaped_crop",
            () -> new HeartshapedCropBlock(BlockBehaviour.Properties.of().noCollission().randomTicks().instabreak()
                    .sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> TITAN_PORTAL = registerBlock("titan_portal",
            () -> new TitanPortalBlock(BlockBehaviour.Properties.of().strength(3f)),
            Component.translatable("tooltip.marvelores.titan_portal"));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block, Component... tooltips) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                for (Component tooltip : tooltips) {
                    tooltipComponents.add(tooltip);
                }
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
