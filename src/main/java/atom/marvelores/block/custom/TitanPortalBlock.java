package atom.marvelores.block.custom;

import atom.marvelores.MarvelOres;
import atom.marvelores.block.ModBlocks;
import atom.marvelores.entity.ModEntities;
import atom.marvelores.entity.custom.ThanosEntity;
import atom.marvelores.world.dimension.ModDimensions;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Portal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.gen.feature.EndPlatformFeature;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class TitanPortalBlock extends Block implements Portal {
    public TitanPortalBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient() && world instanceof ServerWorld serverWorld) {
            TeleportTarget target = createTeleportTarget(serverWorld, player, pos);
            if (target != null) {
                player.teleportTo(target);
            }
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public @Nullable TeleportTarget createTeleportTarget(ServerWorld currentWorld, Entity entity, BlockPos portalEntryPos) {
        RegistryKey<World> currentDimension = currentWorld.getRegistryKey();
        boolean isLeavingCustomDim = currentDimension == ModDimensions.TITANDIM_LEVEL_KEY;

        WorldProperties.SpawnPoint spawnPoint = currentWorld.getSpawnPoint();
        RegistryKey<World> targetDimKey = isLeavingCustomDim ? spawnPoint.getDimension() : ModDimensions.TITANDIM_LEVEL_KEY;
        BlockPos baseSpawnPos = isLeavingCustomDim ? spawnPoint.getPos() : ServerWorld.END_SPAWN_POS.up(14);

        ServerWorld targetWorld = currentWorld.getServer().getWorld(targetDimKey);
        if (targetWorld == null) {
            return null;
        }

        Vec3d exactSpawnPos = Vec3d.ofBottomCenter(baseSpawnPos);
        float yaw;
        float pitch;
        Set<PositionFlag> flags;

        if (isLeavingCustomDim) {
            if (entity instanceof ServerPlayerEntity serverPlayer) {
                return serverPlayer.getRespawnTarget(false, TeleportTarget.NO_OP);
            }
            exactSpawnPos = Vec3d.ofBottomCenter(entity.getWorldSpawnPos(targetWorld, baseSpawnPos));
            yaw = spawnPoint.yaw();
            pitch = spawnPoint.pitch();
            flags = PositionFlag.combine(PositionFlag.DELTA, PositionFlag.ROT);
        } else {
            BlockPos platformCenter = BlockPos.ofFloored(exactSpawnPos).down();
            BlockPos portalPos = platformCenter.west(2);

            if (!targetWorld.getBlockState(portalPos.up()).isOf(ModBlocks.TITAN_PORTAL)) {
                EndPlatformFeature.generate(targetWorld, platformCenter, true);

                targetWorld.setBlockState(portalPos, Blocks.OBSIDIAN.getDefaultState());
                targetWorld.setBlockState(portalPos.up(), ModBlocks.TITAN_PORTAL.getDefaultState());

                Identifier arenaId = Identifier.of(MarvelOres.MOD_ID, "arene_titan");
                targetWorld.getStructureTemplateManager().getTemplate(arenaId).ifPresent(template -> {
                    Vec3i size = template.getSize();
                    BlockPos arenaOrigin = new BlockPos(
                            platformCenter.getX() - size.getX() - 6,
                            platformCenter.getY(),
                            platformCenter.getZ() - (size.getZ() / 2)
                    );

                    StructurePlacementData placementData = new StructurePlacementData().setIgnoreEntities(false);
                    template.place(targetWorld, arenaOrigin, arenaOrigin, placementData, targetWorld.getRandom(), Block.NOTIFY_LISTENERS);

                    ThanosEntity thanos = ModEntities.THANOS.create(targetWorld, SpawnReason.STRUCTURE);
                    if (thanos != null) {
                        thanos.setPosition(
                                arenaOrigin.getX() + size.getX() / 2.0,
                                arenaOrigin.getY() + 20,
                                arenaOrigin.getZ() + size.getZ() / 2.0
                        );
                        thanos.setPersistent();
                        targetWorld.spawnEntity(thanos);
                    }
                });
            }

            yaw = Direction.WEST.getPositiveHorizontalDegrees();
            pitch = 0f;
            flags = PositionFlag.combine(PositionFlag.DELTA, Set.of(PositionFlag.X_ROT));

            if (entity instanceof ServerPlayerEntity) {
                exactSpawnPos = exactSpawnPos.subtract(0, 1, 0);
            }
        }

        return new TeleportTarget(
                targetWorld,
                exactSpawnPos,
                Vec3d.ZERO,
                yaw,
                pitch,
                flags,
                TeleportTarget.SEND_TRAVEL_THROUGH_PORTAL_PACKET.then(TeleportTarget.ADD_PORTAL_CHUNK_TICKET)
        );
    }
}
