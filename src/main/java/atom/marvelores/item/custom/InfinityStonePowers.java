package atom.marvelores.item.custom;

import atom.marvelores.entity.custom.ThanosEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class InfinityStonePowers {
    public static int ticks = 60;
    public static final int POWER_BEAM_RANGE = 40;

    private static int frozenTicksRemaining = 0;
    private static final List<TransformedMob> TRANSFORMED_MOBS = new ArrayList<>();

    public static void tickPowerStone(World world, PlayerEntity user, ItemStack stack, int remainingUseTicks) {
        int elapsedTicks = stack.getMaxUseTime(user) - remainingUseTicks;

        if (world instanceof ServerWorld serverWorld) {
            if (elapsedTicks == 0) {
                world.playSound(null, user.getBlockPos(), SoundEvents.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.PLAYERS, 1.5F, 1.0F);
            }
            if (elapsedTicks % 5 == 0) {
                HitResult hit = pickBeamHit(world, user, 50.0, 1.0F);
                if (hit instanceof EntityHitResult entityHit) {
                    entityHit.getEntity().damage(serverWorld, user.getDamageSources().magic(), 20.0F);
                }
            }
        }
    }

    public static HitResult pickBeamHit(World world, Entity shooter, double range, float partialTicks) {
        HitResult blockHit = shooter.raycast(range, partialTicks, false);
        Vec3d start = shooter.getCameraPosVec(partialTicks);
        Vec3d end = blockHit.getPos();
        Box box = new Box(start, end).expand(1.0);

        EntityHitResult entityHit = ProjectileUtil.raycast(
                shooter, start, end, box,
                entity -> entity instanceof LivingEntity && entity.isAlive(),
                range * range
        );
        return entityHit != null ? entityHit : blockHit;
    }

    public static void startTimeStop(MinecraftServer server, int durationTicks) {
        if (!server.getTickManager().isFrozen()) {
            frozenTicksRemaining = durationTicks;
            server.getTickManager().setFrozen(true);
        }
    }

    public static void tick(MinecraftServer server) {
        if (frozenTicksRemaining > 0) {
            frozenTicksRemaining--;
            if (frozenTicksRemaining == 0) {
                server.getTickManager().setFrozen(false);
            }
        }
        tickRealityStone();
    }

    private static class TransformedMob {
        final ChickenEntity chicken;
        final EntityType<?> oldType;
        int ticksLeft;

        TransformedMob(ChickenEntity chicken, EntityType<?> oldType, int ticksLeft) {
            this.chicken = chicken;
            this.oldType = oldType;
            this.ticksLeft = ticksLeft;
        }
    }

    private static void tickRealityStone() {
        for (int i = TRANSFORMED_MOBS.size() - 1; i >= 0; i--) {
            TransformedMob mob = TRANSFORMED_MOBS.get(i);
            mob.ticksLeft--;

            if (!mob.chicken.isAlive()) {
                TRANSFORMED_MOBS.remove(i);
                continue;
            }

            if (mob.ticksLeft <= 0) {
                if (mob.chicken.getEntityWorld() instanceof ServerWorld world) {
                    Entity oldMob = mob.oldType.create(world, SpawnReason.CONVERSION);
                    if (oldMob instanceof LivingEntity living) {
                        living.refreshPositionAndAngles(mob.chicken.getX(), mob.chicken.getY(), mob.chicken.getZ(), mob.chicken.getYaw(), mob.chicken.getPitch());
                        living.setHealth(Math.min(mob.chicken.getHealth(), living.getMaxHealth()));
                        mob.chicken.discard();
                        world.spawnEntity(living);
                    }
                }
                TRANSFORMED_MOBS.remove(i);
            }
        }
    }

    public static ActionResult useTimeStone(World world, PlayerEntity user, ItemStack stack, Hand hand) {
        user.setCurrentHand(hand);
        if (!world.isClient() && world instanceof ServerWorld serverWorld) {
            if (!serverWorld.getServer().getTickManager().isFrozen()) {
                startTimeStop(serverWorld.getServer(), 200);
                user.getItemCooldownManager().set(stack, 400);
            } else {
                return ActionResult.PASS;
            }
        }
        return ActionResult.SUCCESS;
    }

    public static ActionResult usePowerStone(World world, PlayerEntity user, ItemStack stack, Hand hand) {
        user.setCurrentHand(hand);
        return ActionResult.CONSUME;
    }

    public static ActionResult useSpaceStone(World world, PlayerEntity user, ItemStack stack, Hand hand) {
        user.setCurrentHand(hand);
        if (!world.isClient()) {
            HitResult hit = user.raycast(50.0, 1.0F, false);
            Vec3d targetPos = hit.getPos();
            if (hit.getType() == HitResult.Type.BLOCK) {
                user.requestTeleport(targetPos.x, targetPos.y, targetPos.z);
                user.onLanding();
                user.getItemCooldownManager().set(stack, ticks);
            }
        }
        return ActionResult.SUCCESS;
    }

    public static ActionResult useRealityStone(World world, PlayerEntity user, ItemStack stack) {
        if (!world.isClient() && world instanceof ServerWorld serverWorld) {
            HitResult hit = pickBeamHit(world, user, 25.0, 1.0F);
            if (hit instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof LivingEntity target) {
                if (target instanceof PlayerEntity || target instanceof ChickenEntity || target instanceof EnderDragonEntity || target instanceof WitherEntity || target instanceof ThanosEntity) {
                    return ActionResult.PASS;
                }
                ChickenEntity chicken = EntityType.CHICKEN.create(serverWorld, SpawnReason.CONVERSION);
                if (chicken != null) {
                    chicken.refreshPositionAndAngles(target.getX(), target.getY(), target.getZ(), target.getYaw(), target.getPitch());
                    EntityAttributeInstance maxHealth = chicken.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                    if (maxHealth != null) {
                        maxHealth.setBaseValue(target.getMaxHealth());
                    }
                    chicken.setHealth(target.getHealth());
                    target.discard();
                    serverWorld.spawnEntity(chicken);
                    TRANSFORMED_MOBS.add(new TransformedMob(chicken, target.getType(), 200));
                    user.getItemCooldownManager().set(stack, ticks);
                    return ActionResult.SUCCESS;
                }
            }
        }
        return ActionResult.PASS;
    }

    public static ActionResult useSoulStone(World world, PlayerEntity user, ItemStack stack) {
        if (!world.isClient()) {
            Box searchBox = user.getBoundingBox().expand(60.0);
            List<LivingEntity> enemies = world.getEntitiesByClass(LivingEntity.class, searchBox,
                    entity -> entity instanceof Monster && entity.isAlive());
            for (LivingEntity target : enemies) {
                target.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 600, 0, false, false));
            }
            world.playSound(null, user.getBlockPos(), SoundEvents.PARTICLE_SOUL_ESCAPE.value(), SoundCategory.PLAYERS, 1.0F, 1.0F);
            user.getItemCooldownManager().set(stack, 200);
        }
        return ActionResult.SUCCESS;
    }

    public static ActionResult useMindStone(World world, PlayerEntity user, ItemStack stack, Hand hand) {
        user.setCurrentHand(hand);
        if (!world.isClient()) {
            Vec3d from = user.getEyePos();
            Vec3d to = from.add(user.getRotationVector().multiply(20.0));
            EntityHitResult entityHit = ProjectileUtil.raycast(user, from, to, new Box(from, to).expand(1.0),
                    entity -> entity instanceof LivingEntity && entity.isAlive(), 400.0);
            if (entityHit != null && entityHit.getEntity() instanceof MobEntity mob) {
                mob.setTarget(null);
                user.getItemCooldownManager().set(stack, ticks);
                return ActionResult.SUCCESS;
            }
        }
        return ActionResult.PASS;
    }
}
