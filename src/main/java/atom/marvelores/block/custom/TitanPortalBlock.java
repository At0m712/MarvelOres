package atom.marvelores.block.custom;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.worldgen.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.portal.PortalInfo;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.ITeleporter;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Function;

public class TitanPortalBlock extends Block {
    public TitanPortalBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
            boolean isLeavingCustomDim = serverLevel.dimension() == ModDimensions.TITANDIM_LEVEL_KEY;
            ResourceKey<Level> targetDimKey = isLeavingCustomDim ? Level.OVERWORLD : ModDimensions.TITANDIM_LEVEL_KEY;
            ServerLevel targetLevel = serverLevel.getServer().getLevel(targetDimKey);
            if (targetLevel != null) {
                serverPlayer.changeDimension(targetLevel, new TitanTeleporter(isLeavingCustomDim));
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable BlockGetter level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.marvelores.titan_portal"));
        super.appendHoverText(stack, level, tooltip, flag);
    }

    private static class TitanTeleporter implements ITeleporter {
        private final boolean leaving;

        TitanTeleporter(boolean leaving) {
            this.leaving = leaving;
        }

        @Override
        public boolean isVanilla() {
            return false;
        }

        @Override
        public @Nullable PortalInfo getPortalInfo(Entity entity, ServerLevel destWorld, Function<ServerLevel, PortalInfo> defaultPortalInfo) {
            if (leaving) {
                BlockPos respawnPos = null;
                if (entity instanceof ServerPlayer serverPlayer) {
                    respawnPos = serverPlayer.getRespawnPosition();
                }
                if (respawnPos == null) {
                    respawnPos = destWorld.getSharedSpawnPos();
                }
                return new PortalInfo(Vec3.atBottomCenterOf(respawnPos), Vec3.ZERO, destWorld.getSharedSpawnAngle(), 0.0F);
            }

            BlockPos baseSpawnPos = ServerLevel.END_SPAWN_POINT.above(14);
            Vec3 exactSpawnPos = Vec3.atBottomCenterOf(baseSpawnPos);
            BlockPos platformCenter = BlockPos.containing(exactSpawnPos).below();
            BlockPos portalPos = platformCenter.west(2);

            if (!destWorld.getBlockState(portalPos.above()).is(ModBlocks.TITAN_PORTAL.get())) {
                ServerLevel.makeObsidianPlatform(destWorld);
                // Ensure platform centered at platformCenter
                for (int dx = -2; dx <= 2; dx++) {
                    for (int dz = -2; dz <= 2; dz++) {
                        BlockPos floorPos = platformCenter.offset(dx, 0, dz);
                        destWorld.setBlockAndUpdate(floorPos, Blocks.OBSIDIAN.defaultBlockState());
                        for (int dy = 1; dy <= 3; dy++) {
                            destWorld.setBlockAndUpdate(floorPos.above(dy), Blocks.AIR.defaultBlockState());
                        }
                    }
                }
                destWorld.setBlockAndUpdate(portalPos, Blocks.OBSIDIAN.defaultBlockState());
                destWorld.setBlockAndUpdate(portalPos.above(), ModBlocks.TITAN_PORTAL.get().defaultBlockState());

                ResourceLocation arenaId = new ResourceLocation(MarvelOres.MOD_ID, "arene_titan");
                destWorld.getStructureManager().get(arenaId).ifPresent(template -> {
                    Vec3i size = template.getSize();
                    BlockPos arenaOrigin = new BlockPos(
                            platformCenter.getX() - size.getX() - 6,
                            platformCenter.getY(),
                            platformCenter.getZ() - (size.getZ() / 2)
                    );

                    StructurePlaceSettings settings = new StructurePlaceSettings().setIgnoreEntities(false);
                    template.placeInWorld(destWorld, arenaOrigin, arenaOrigin, settings, destWorld.getRandom(), Block.UPDATE_CLIENTS);

                    ThanosEntity thanos = ModEntities.THANOS.get().create(destWorld);
                    if (thanos != null) {
                        thanos.moveTo(
                                arenaOrigin.getX() + size.getX() / 2.0,
                                arenaOrigin.getY() + 20,
                                arenaOrigin.getZ() + size.getZ() / 2.0,
                                0.0F, 0.0F
                        );
                        thanos.finalizeSpawn(destWorld, destWorld.getCurrentDifficultyAt(thanos.blockPosition()), MobSpawnType.STRUCTURE, null, null);
                        thanos.setPersistenceRequired();
                        destWorld.addFreshEntity(thanos);
                    }
                });
            }

            if (entity instanceof ServerPlayer) {
                exactSpawnPos = exactSpawnPos.subtract(0, 1, 0);
            }
            return new PortalInfo(exactSpawnPos, Vec3.ZERO, Direction.WEST.toYRot(), 0.0F);
        }
    }
}
