package atom.marvelores.block;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.custom.AdamantiumFurnaceBlock;
import atom.marvelores.block.custom.CrusherBlock;
import atom.marvelores.block.custom.HeartshapedCropBlock;
import atom.marvelores.block.custom.TitanPortalBlock;
import atom.marvelores.block.custom.VibraniumFurnaceBlock;
import atom.marvelores.item.ModItems;
import atom.marvelores.worldgen.tree.ModTreeGrowers;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MarvelOres.MOD_ID);

    public static final RegistryObject<Block> VIBRANIUM_BLOCK = registerBlock("vibranium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> RAW_VIBRANIUM_BLOCK = registerBlock("raw_vibranium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> VIBRANIUM_ORE = registerBlock("vibranium_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops(), UniformInt.of(2, 5)));

    public static final RegistryObject<Block> VIBRANIUM_DEEPSLATE_ORE = registerBlock("vibranium_deepslate_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE), UniformInt.of(3, 6)));

    public static final RegistryObject<Block> ADAMANTIUM_BLOCK = registerBlock("adamantium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> ADAMANTIUM_ORE = registerBlock("adamantium_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops(), UniformInt.of(2, 5)));

    public static final RegistryObject<Block> ADAMANTIUM_DEEPSLATE_ORE = registerBlock("adamantium_deepslate_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE), UniformInt.of(4, 6)));

    public static final RegistryObject<Block> TITANE_BLOCK = registerBlock("titane_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> TITANE_ORE = registerBlock("titane_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops(), UniformInt.of(2, 5)));

    public static final RegistryObject<Block> TITANE_DEEPSLATE_ORE = registerBlock("titane_deepslate_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE), UniformInt.of(4, 6)));

    public static final RegistryObject<Block> URU_BLOCK = registerBlock("uru_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> URU_ORE = registerBlock("uru_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops(), UniformInt.of(2, 5)));

    public static final RegistryObject<Block> CRUSHER = registerBlock("crusher",
            () -> new CrusherBlock(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> VIBRANIUM_FURNACE = registerBlock("vibranium_furnace",
            () -> new VibraniumFurnaceBlock(BlockBehaviour.Properties.of().strength(4.0f).requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)));

    public static final RegistryObject<Block> ADAMANTIUM_FURNACE = registerBlock("adamantium_furnace",
            () -> new AdamantiumFurnaceBlock(BlockBehaviour.Properties.of().strength(5.0f).requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)));

    public static final RegistryObject<Block> MAPLE_LOG = registerBlock("maple_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava()));

    public static final RegistryObject<Block> MAPLE_WOOD = registerBlock("maple_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().strength(2f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD).ignitedByLava()));

    public static final RegistryObject<Block> MAPLE_PLANKS = registerBlock("maple_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final RegistryObject<Block> MAPLE_LEAVES = registerBlock("maple_leaves",
            () -> new CherryLeavesBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                    .noOcclusion().isValidSpawn((s, l, p, type) -> type == EntityType.OCELOT || type == EntityType.PARROT).isSuffocating((s, l, p) -> false)
                    .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor((s, l, p) -> false)));

    public static final RegistryObject<Block> MAPLE_SAPLING = registerBlock("maple_sapling",
            () -> new SaplingBlock(ModTreeGrowers.MAPLE, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                    .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> POTTED_MAPLE_SAPLING = BLOCKS.register("potted_maple_sapling",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ModBlocks.MAPLE_SAPLING, BlockBehaviour.Properties.of()
                    .instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> MAPLE_STAIRS = registerBlock("maple_stairs",
            () -> new StairBlock(() -> ModBlocks.MAPLE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                            .sound(SoundType.WOOD)));

    public static final RegistryObject<Block> MAPLE_SLAB = registerBlock("maple_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final RegistryObject<Block> MAPLE_BUTTON = registerBlock("maple_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.of().strength(3f).noCollission(), BlockSetType.OAK, 20, true));

    public static final RegistryObject<Block> MAPLE_PRESSURE_PLATE = registerBlock("maple_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).forceSolidOn().instrument(NoteBlockInstrument.BASS)
                            .noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), BlockSetType.OAK));

    public static final RegistryObject<Block> MAPLE_FENCE = registerBlock("maple_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final RegistryObject<Block> MAPLE_FENCE_GATE = registerBlock("maple_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD), WoodType.OAK));

    public static final RegistryObject<Block> MAPLE_WALL = registerBlock("maple_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(3f).instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)));

    public static final RegistryObject<Block> MAPLE_DOOR = registerBlock("maple_door",
            () -> new DoorBlock(BlockBehaviour.Properties.of().strength(3f).noOcclusion(), BlockSetType.OAK));

    public static final RegistryObject<Block> MAPLE_TRAPDOOR = registerBlock("maple_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.of().strength(3f).noOcclusion(), BlockSetType.OAK));

    public static final RegistryObject<Block> HEARTSHAPED_CROP = BLOCKS.register("heartshaped_crop",
            () -> new HeartshapedCropBlock(BlockBehaviour.Properties.of().noCollission().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> TITAN_PORTAL = registerBlock("titan_portal",
            () -> new TitanPortalBlock(BlockBehaviour.Properties.of().strength(5.0f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.METAL)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
