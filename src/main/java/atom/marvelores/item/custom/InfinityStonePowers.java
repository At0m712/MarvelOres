package atom.marvelores.item.custom;

import atom.marvelores.entity.custom.ThanosEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InfinityStonePowers {
    public static int ticks = 60;
    public static final int POWER_BEAM_RANGE = 40;

    private static int frozenTicksRemaining = 0;
    private static UUID frozenCasterId = null;
    private static int clientTimeStopTicks = 0;
    private static final List<TransformedMob> TRANSFORMED_MOBS = new ArrayList<>();

    public static boolean isClientTimeStopped() {
        return clientTimeStopTicks > 0;
    }

    public static void tickClient() {
        if (clientTimeStopTicks > 0) {
            clientTimeStopTicks--;
        }
    }

    public static void tickPowerStone(Level level, Player user, ItemStack stack, int remainingUseTicks) {
        int elapsedTicks = stack.getUseDuration() - remainingUseTicks;

        if (!level.isClientSide()) {
            if (elapsedTicks == 0) {
                level.playSound(null, user.blockPosition(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 1.5F, 1.0F);
            }
            if (elapsedTicks % 5 == 0) {
                HitResult hit = pickBeamHit(level, user, 50.0, 1.0F);
                if (hit instanceof EntityHitResult entityHit) {
                    entityHit.getEntity().hurt(user.damageSources().magic(), 20.0F);
                }
            }
        }
    }

    public static HitResult pickBeamHit(Level level, Entity shooter, double range, float partialTicks) {
        HitResult blockHit = shooter.pick(range, partialTicks, false);
        Vec3 start = shooter.getEyePosition(partialTicks);
        Vec3 end = blockHit.getLocation();
        AABB box = new AABB(start, end).inflate(1.0);

        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                level, shooter, start, end, box,
                entity -> entity instanceof LivingEntity && entity.isAlive(),
                0.3F
        );
        return entityHit != null ? entityHit : blockHit;
    }

    public static void startTimeStop(Player caster, int durationTicks) {
        if (frozenTicksRemaining <= 0) {
            frozenTicksRemaining = durationTicks;
            frozenCasterId = caster.getUUID();
        }
    }

    public static void tick(MinecraftServer server) {
        if (frozenTicksRemaining > 0) {
            frozenTicksRemaining--;
            for (ServerLevel level : server.getAllLevels()) {
                for (Entity entity : level.getAllEntities()) {
                    if (entity instanceof Player) continue;
                    if (entity instanceof LivingEntity living) {
                        living.setDeltaMovement(Vec3.ZERO);
                        living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 255, false, false));
                        if (living instanceof Mob mob) {
                            mob.getNavigation().stop();
                        }
                    } else {
                        entity.setDeltaMovement(Vec3.ZERO);
                    }
                }
            }
            if (frozenTicksRemaining == 0) {
                frozenCasterId = null;
            }
        }
        tickRealityStone();
    }

    private static class TransformedMob {
        final Chicken chicken;
        final EntityType<?> oldType;
        int ticksLeft;

        TransformedMob(Chicken chicken, EntityType<?> oldType, int ticksLeft) {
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
                if (mob.chicken.level() instanceof ServerLevel level) {
                    Entity oldMob = mob.oldType.create(level);
                    if (oldMob instanceof LivingEntity living) {
                        living.moveTo(mob.chicken.getX(), mob.chicken.getY(), mob.chicken.getZ(), mob.chicken.getYRot(), mob.chicken.getXRot());
                        living.setHealth(Math.min(mob.chicken.getHealth(), living.getMaxHealth()));
                        mob.chicken.discard();
                        level.addFreshEntity(living);
                    }
                }
                TRANSFORMED_MOBS.remove(i);
            }
        }
    }

    public static InteractionResultHolder<ItemStack> useTimeStone(Level level, Player user, ItemStack stack, InteractionHand hand) {
        user.startUsingItem(hand);
        if (level.isClientSide()) {
            if (clientTimeStopTicks <= 0) {
                clientTimeStopTicks = 200;
            }
        } else {
            if (frozenTicksRemaining <= 0) {
                startTimeStop(user, 200);
                user.getCooldowns().addCooldown(stack.getItem(), 400);
            } else {
                return InteractionResultHolder.pass(stack);
            }
        }
        return InteractionResultHolder.success(stack);
    }

    public static InteractionResultHolder<ItemStack> usePowerStone(Level level, Player user, ItemStack stack, InteractionHand hand) {
        user.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    public static InteractionResultHolder<ItemStack> useSpaceStone(Level level, Player user, ItemStack stack, InteractionHand hand) {
        user.startUsingItem(hand);
        if (!level.isClientSide()) {
            HitResult hit = user.pick(50.0, 1.0F, false);
            Vec3 targetPos = hit.getLocation();
            if (hit.getType() == HitResult.Type.BLOCK) {
                user.teleportTo(targetPos.x, targetPos.y, targetPos.z);
                user.resetFallDistance();
                user.getCooldowns().addCooldown(stack.getItem(), ticks);
            }
        }
        return InteractionResultHolder.success(stack);
    }

    public static InteractionResultHolder<ItemStack> useRealityStone(Level level, Player user, ItemStack stack) {
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            HitResult hit = pickBeamHit(level, user, 25.0, 1.0F);
            if (hit instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof LivingEntity target) {
                if (target instanceof Player || target instanceof Chicken || target instanceof EnderDragon || target instanceof WitherBoss || target instanceof ThanosEntity) {
                    return InteractionResultHolder.pass(stack);
                }
                Chicken chicken = EntityType.CHICKEN.create(serverLevel);
                if (chicken != null) {
                    chicken.moveTo(target.getX(), target.getY(), target.getZ(), target.getYRot(), target.getXRot());
                    AttributeInstance maxHealth = chicken.getAttribute(Attributes.MAX_HEALTH);
                    if (maxHealth != null) {
                        maxHealth.setBaseValue(target.getMaxHealth());
                    }
                    chicken.setHealth(target.getHealth());
                    target.discard();
                    serverLevel.addFreshEntity(chicken);
                    TRANSFORMED_MOBS.add(new TransformedMob(chicken, target.getType(), 200));
                    user.getCooldowns().addCooldown(stack.getItem(), ticks);
                    return InteractionResultHolder.success(stack);
                }
            }
        }
        return InteractionResultHolder.pass(stack);
    }

    public static InteractionResultHolder<ItemStack> useSoulStone(Level level, Player user, ItemStack stack) {
        if (!level.isClientSide()) {
            AABB searchBox = user.getBoundingBox().inflate(60.0);
            List<LivingEntity> enemies = level.getEntitiesOfClass(LivingEntity.class, searchBox,
                    entity -> entity instanceof Enemy && entity.isAlive());
            for (LivingEntity target : enemies) {
                target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 600, 0, false, false));
            }
            level.playSound(null, user.blockPosition(), SoundEvents.SOUL_ESCAPE, SoundSource.PLAYERS, 1.0F, 1.0F);
            user.getCooldowns().addCooldown(stack.getItem(), 200);
        }
        return InteractionResultHolder.success(stack);
    }

    public static InteractionResultHolder<ItemStack> useMindStone(Level level, Player user, ItemStack stack, InteractionHand hand) {
        user.startUsingItem(hand);
        if (!level.isClientSide()) {
            Vec3 from = user.getEyePosition();
            Vec3 to = from.add(user.getLookAngle().scale(20.0));
            EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(level, user, from, to,
                    new AABB(from, to).inflate(1.0), entity -> entity instanceof LivingEntity && entity.isAlive(), 0.3F);
            if (entityHit != null && entityHit.getEntity() instanceof Mob mob) {
                mob.setTarget(null);
                user.getCooldowns().addCooldown(stack.getItem(), ticks);
                return InteractionResultHolder.success(stack);
            }
        }
        return InteractionResultHolder.pass(stack);
    }
}
