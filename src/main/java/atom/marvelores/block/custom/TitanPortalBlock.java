package atom.marvelores.block.custom;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.sound.ModSounds;
import atom.marvelores.worldgen.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.EndPlatformFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.function.Consumer;

public class TitanPortalBlock  extends Block implements Portal {
    public TitanPortalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if(!level.isClientSide()) {
            player.teleport(getPortalDestination(((ServerLevel) level), player, pos));
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public @Nullable TeleportTransition getPortalDestination(ServerLevel currentLevel, Entity entity, BlockPos portalEntryPos) {
        ResourceKey<Level> currentDimension = currentLevel.dimension();
        boolean isLeavingCustomDim = currentDimension == ModDimensions.TITANDIM_LEVEL_KEY;

        LevelData.RespawnData respawnData = currentLevel.getRespawnData();
        ResourceKey<Level> targetDimensionKey = isLeavingCustomDim ? respawnData.dimension() : ModDimensions.TITANDIM_LEVEL_KEY;
        BlockPos baseSpawnPos = isLeavingCustomDim ? respawnData.pos() : ServerLevel.END_SPAWN_POINT.above(14);

        ServerLevel targetLevel = currentLevel.getServer().getLevel(targetDimensionKey);
        if (targetLevel == null) {
            return null;
        }

        Vec3 exactSpawnPos = Vec3.atBottomCenterOf(baseSpawnPos);
        float yRot, xRot;
        Set<Relative> relatives;

        if(isLeavingCustomDim) {
            // Returning from Custom Dimension
            if(entity instanceof ServerPlayer serverPlayer) {
                return serverPlayer.findRespawnPositionAndUseSpawnBlock(false, TeleportTransition.DO_NOTHING);
            }

            exactSpawnPos = Vec3.atBottomCenterOf(entity.adjustSpawnLocation(targetLevel, baseSpawnPos));
            yRot = respawnData.yaw();
            xRot = respawnData.pitch();
            relatives = Relative.union(Relative.DELTA, Relative.ROTATION);
        } else {
            // Entering our custom Dimension
            BlockPos platformCenter = BlockPos.containing(exactSpawnPos).below();
            BlockPos portalPos = platformCenter.west(2);

            if(!targetLevel.getBlockState(portalPos.above()).is(ModBlocks.TITAN_PORTAL)) {
                EndPlatformFeature.createEndPlatform(targetLevel, platformCenter, true);

                targetLevel.setBlockAndUpdate(portalPos, Blocks.OBSIDIAN.defaultBlockState());
                targetLevel.setBlockAndUpdate(portalPos.above(), ModBlocks.TITAN_PORTAL.defaultBlockState());

                Identifier arenaId = Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "arene_titan");
                targetLevel.getStructureTemplateManager().get(arenaId).ifPresent(template -> {
                    Vec3i size = template.getSize();

                    BlockPos arenaOrigin = new BlockPos(
                            platformCenter.getX() - size.getX() - 6,
                            platformCenter.getY(),
                            platformCenter.getZ() - (size.getZ() / 2)
                    );

                    StructurePlaceSettings settings = new StructurePlaceSettings()
                            .setIgnoreEntities(false);

                    template.placeInWorld(
                            targetLevel,
                            arenaOrigin,
                            arenaOrigin,
                            settings,
                            targetLevel.getRandom(),
                            Block.UPDATE_CLIENTS
                    );
                    ThanosEntity thanos = ModEntities.THANOS.create(targetLevel, EntitySpawnReason.STRUCTURE);
                    if (thanos != null) {
                        thanos.setPos(
                                arenaOrigin.getX() + size.getX() / 2.0,
                                arenaOrigin.getY() + 20,
                                arenaOrigin.getZ() + size.getZ() / 2.0
                        );
                        thanos.setPersistenceRequired();
                        targetLevel.addFreshEntity(thanos);
                    }
                });
            }


            yRot = Direction.WEST.toYRot();
            xRot = 0f;
            relatives = Relative.union(Relative.DELTA, Set.of(Relative.X_ROT));

            if(entity instanceof ServerPlayer) {
                exactSpawnPos = exactSpawnPos.subtract(0, 1, 0);
            }
        }

        return new TeleportTransition(
                targetLevel,
                exactSpawnPos,
                Vec3.ZERO,
                yRot,
                xRot,
                relatives,
                TeleportTransition.PLAY_PORTAL_SOUND.then(TeleportTransition.PLACE_PORTAL_TICKET));
    }
}
