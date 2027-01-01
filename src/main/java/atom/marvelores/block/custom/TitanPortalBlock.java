package atom.marvelores.block.custom;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.worldgen.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Portal;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.EndPlatformFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class TitanPortalBlock extends Block implements Portal {
    public TitanPortalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            DimensionTransition transition = getPortalDestination(serverLevel, player, pos);
            if (transition != null) {
                player.changeDimension(transition);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public @Nullable DimensionTransition getPortalDestination(ServerLevel currentLevel, Entity entity, BlockPos portalEntryPos) {
        ResourceKey<Level> currentDimension = currentLevel.dimension();
        boolean isLeavingCustomDim = currentDimension == ModDimensions.TITANDIM_LEVEL_KEY;

        ResourceKey<Level> targetDimKey = isLeavingCustomDim ? Level.OVERWORLD : ModDimensions.TITANDIM_LEVEL_KEY;
        ServerLevel targetLevel = currentLevel.getServer().getLevel(targetDimKey);
        if (targetLevel == null) {
            return null;
        }

        if (isLeavingCustomDim) {
            if (entity instanceof ServerPlayer serverPlayer) {
                return serverPlayer.findRespawnPositionAndUseSpawnBlock(false, DimensionTransition.DO_NOTHING);
            }
            BlockPos spawnPos = targetLevel.getSharedSpawnPos();
            return new DimensionTransition(targetLevel, Vec3.atBottomCenterOf(spawnPos), Vec3.ZERO,
                    targetLevel.getSharedSpawnAngle(), 0f, DimensionTransition.PLAY_PORTAL_SOUND.then(DimensionTransition.PLACE_PORTAL_TICKET));
        } else {
            BlockPos baseSpawnPos = ServerLevel.END_SPAWN_POINT.above(14);
            Vec3 exactSpawnPos = Vec3.atBottomCenterOf(baseSpawnPos);
            BlockPos platformCenter = BlockPos.containing(exactSpawnPos).below();
            BlockPos portalPos = platformCenter.west(2);

            if (!targetLevel.getBlockState(portalPos.above()).is(ModBlocks.TITAN_PORTAL.get())) {
                EndPlatformFeature.createEndPlatform(targetLevel, platformCenter, true);
                targetLevel.setBlockAndUpdate(portalPos, Blocks.OBSIDIAN.defaultBlockState());
                targetLevel.setBlockAndUpdate(portalPos.above(), ModBlocks.TITAN_PORTAL.get().defaultBlockState());

                ResourceLocation arenaId = ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "arene_titan");
                targetLevel.getStructureManager().get(arenaId).ifPresent(template -> {
                    Vec3i size = template.getSize();
                    BlockPos arenaOrigin = new BlockPos(
                            platformCenter.getX() - size.getX() - 6,
                            platformCenter.getY(),
                            platformCenter.getZ() - (size.getZ() / 2)
                    );

                    StructurePlaceSettings settings = new StructurePlaceSettings().setIgnoreEntities(false);
                    template.placeInWorld(targetLevel, arenaOrigin, arenaOrigin, settings, targetLevel.getRandom(), Block.UPDATE_CLIENTS);

                    ThanosEntity thanos = ModEntities.THANOS.get().create(targetLevel);
                    if (thanos != null) {
                        thanos.moveTo(
                                arenaOrigin.getX() + size.getX() / 2.0,
                                arenaOrigin.getY() + 20,
                                arenaOrigin.getZ() + size.getZ() / 2.0,
                                0.0F, 0.0F
                        );
                        thanos.finalizeSpawn(targetLevel, targetLevel.getCurrentDifficultyAt(thanos.blockPosition()), MobSpawnType.STRUCTURE, null);
                        thanos.setPersistenceRequired();
                        targetLevel.addFreshEntity(thanos);
                    }
                });
            }

            if (entity instanceof ServerPlayer) {
                exactSpawnPos = exactSpawnPos.subtract(0, 1, 0);
            }

            return new DimensionTransition(
                    targetLevel,
                    exactSpawnPos,
                    Vec3.ZERO,
                    Direction.WEST.toYRot(),
                    0f,
                    DimensionTransition.PLAY_PORTAL_SOUND.then(DimensionTransition.PLACE_PORTAL_TICKET)
            );
        }
    }
}
