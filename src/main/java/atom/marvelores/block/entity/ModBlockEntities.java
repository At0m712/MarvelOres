package atom.marvelores.block.entity;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.entity.custom.AdamantiumFurnaceBlockEntity;
import atom.marvelores.block.entity.custom.CrusherBlockEntity;
import atom.marvelores.block.entity.custom.VibraniumFurnaceBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MarvelOres.MOD_ID);

    public static final Supplier<BlockEntityType<CrusherBlockEntity>> CRUSHER_BE =
            BLOCK_ENTITIES.register("crusher_be", () -> BlockEntityType.Builder.of(CrusherBlockEntity::new, ModBlocks.CRUSHER.get()).build(null));

    public static final Supplier<BlockEntityType<VibraniumFurnaceBlockEntity>> VIBRANIUM_FURNACE_BE =
            BLOCK_ENTITIES.register("vibranium_furnace_be", () -> BlockEntityType.Builder.of(VibraniumFurnaceBlockEntity::new, ModBlocks.VIBRANIUM_FURNACE.get()).build(null));

    public static final Supplier<BlockEntityType<AdamantiumFurnaceBlockEntity>> ADAMANTIUM_FURNACE_BE =
            BLOCK_ENTITIES.register("adamantium_furnace_be", () -> BlockEntityType.Builder.of(AdamantiumFurnaceBlockEntity::new, ModBlocks.ADAMANTIUM_FURNACE.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
