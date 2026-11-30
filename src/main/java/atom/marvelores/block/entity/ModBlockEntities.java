package atom.marvelores.block.entity;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.block.entity.custom.AdamantiumFurnaceBlockEntity;
import atom.marvelores.block.entity.custom.CrusherBlockEntity;
import atom.marvelores.block.entity.custom.VibraniumFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MarvelOres.MOD_ID);

    public static final RegistryObject<BlockEntityType<CrusherBlockEntity>> CRUSHER_BE =
            BLOCK_ENTITIES.register("crusher_be", () -> BlockEntityType.Builder.of(CrusherBlockEntity::new, ModBlocks.CRUSHER.get()).build(null));

    public static final RegistryObject<BlockEntityType<VibraniumFurnaceBlockEntity>> VIBRANIUM_FURNACE_BE =
            BLOCK_ENTITIES.register("vibranium_furnace_be", () -> BlockEntityType.Builder.of(VibraniumFurnaceBlockEntity::new, ModBlocks.VIBRANIUM_FURNACE.get()).build(null));

    public static final RegistryObject<BlockEntityType<AdamantiumFurnaceBlockEntity>> ADAMANTIUM_FURNACE_BE =
            BLOCK_ENTITIES.register("adamantium_furnace_be", () -> BlockEntityType.Builder.of(AdamantiumFurnaceBlockEntity::new, ModBlocks.ADAMANTIUM_FURNACE.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
