package atom.marvelores.entity.custom;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class ThanosEntity extends HostileEntity {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState throwHelmetAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    private static final TrackedData<Boolean> HAS_HELMET =
            DataTracker.registerData(ThanosEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Integer> DATA_ID_ATTACK_TARGET =
            DataTracker.registerData(ThanosEntity.class, TrackedDataHandlerRegistry.INTEGER);

    private boolean isPlayingThrowHelmet = false;
    private int throwHelmetTicks = 0;
    private boolean hasThrowHelmet = false;

    private final ServerBossBar bossBar =
            new ServerBossBar(Text.literal("Thanos"), BossBar.Color.PURPLE, BossBar.Style.NOTCHED_12);

    public ThanosEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 1000;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(HAS_HELMET, true);
        builder.add(DATA_ID_ATTACK_TARGET, 0);
    }

    public boolean hasHelmet() {
        return this.dataTracker.get(HAS_HELMET);
    }

    public void setHasHelmet(boolean hasHelmet) {
        this.dataTracker.set(HAS_HELMET, hasHelmet);
    }

    private void setActiveAttackTarget(int entityId) {
        this.dataTracker.set(DATA_ID_ATTACK_TARGET, entityId);
    }

    public boolean hasActiveAttackTarget() {
        return this.dataTracker.get(DATA_ID_ATTACK_TARGET) != 0;
    }

    public @Nullable LivingEntity getActiveAttackTarget() {
        if (!this.hasActiveAttackTarget()) {
            return null;
        } else if (this.getEntityWorld().isClient()) {
            Entity entity = this.getEntityWorld().getEntityById(this.dataTracker.get(DATA_ID_ATTACK_TARGET));
            return entity instanceof LivingEntity living ? living : null;
        } else {
            return this.getTarget();
        }
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new ThanosRangedAttackGoal(this));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 8f));
        this.goalSelector.add(3, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(4, new LookAroundGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.age);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_ZOMBIE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ZOMBIE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_ZOMBIE_DEATH;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getEntityWorld().isClient()) {
            this.setupAnimationStates();
        } else {
            if (this.isPowered() && !this.hasThrowHelmet) {
                this.hasThrowHelmet = true;
                this.isPlayingThrowHelmet = true;
                this.throwHelmetTicks = 0;
                this.getEntityWorld().sendEntityStatus(this, (byte) 61);
            }
            if (this.isPlayingThrowHelmet) {
                this.throwHelmetTicks++;
                if (this.throwHelmetTicks == 70) {
                    this.setHasHelmet(false);
                    this.isPlayingThrowHelmet = false;
                }
            }
        }
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        world.sendEntityStatus(this, (byte) 4);
        this.playSound(SoundEvents.ENTITY_WARDEN_ATTACK_IMPACT, 10.0F, this.getSoundPitch());
        return super.tryAttack(world, target);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 4) {
            this.attack2AnimationState.start(this.age);
        } else if (status == 62) {
            this.attack1AnimationState.start(this.age);
        } else if (status == 61) {
            this.throwHelmetAnimationState.start(this.age);
        } else {
            super.handleStatus(status);
        }
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.MAX_HEALTH, 600.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.3)
                .add(EntityAttributes.ATTACK_DAMAGE, 8.0)
                .add(EntityAttributes.ATTACK_KNOCKBACK, 3.0)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.FOLLOW_RANGE, 24.0);
    }

    public boolean isPowered() {
        return this.getHealth() <= this.getMaxHealth() / 2.0F;
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    protected void mobTick(ServerWorld world) {
        super.mobTick(world);
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
    }

    static class ThanosRangedAttackGoal extends Goal {
        private final ThanosEntity thanos;
        private int cooldown = 0;
        private int animationTicks = 0;

        private static final double MIN_DISTANCE = 6.0 * 6.0;
        private static final double MAX_DISTANCE = 20.0 * 20.0;
        private static final int ANIMATION_DURATION = 40;
        private static final int IMPACT_TICK = 10;

        public ThanosRangedAttackGoal(ThanosEntity thanos) {
            this.thanos = thanos;
            this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
        }

        @Override
        public boolean canStart() {
            if (this.cooldown > 0) {
                this.cooldown--;
                return false;
            }
            if (this.thanos.isPlayingThrowHelmet) {
                return false;
            }
            LivingEntity target = this.thanos.getTarget();
            if (target == null || !target.isAlive()) {
                return false;
            }
            double dist = this.thanos.squaredDistanceTo(target);
            return dist >= MIN_DISTANCE && dist <= MAX_DISTANCE && this.thanos.getVisibilityCache().canSee(target);
        }

        @Override
        public boolean shouldContinue() {
            return this.animationTicks < ANIMATION_DURATION && this.thanos.getTarget() != null;
        }

        @Override
        public void start() {
            this.animationTicks = 0;
            this.thanos.getNavigation().stop();
            this.thanos.getEntityWorld().sendEntityStatus(this.thanos, (byte) 62);
        }

        @Override
        public void tick() {
            LivingEntity target = this.thanos.getTarget();
            if (target != null) {
                this.thanos.getLookControl().lookAt(target, 30.0F, 30.0F);
            }

            this.animationTicks++;

            if (this.animationTicks == IMPACT_TICK && target != null) {
                this.thanos.playSound(SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 3.0F, 1.0F);
                this.thanos.setActiveAttackTarget(target.getId());
            }
            if (this.animationTicks >= IMPACT_TICK && (this.animationTicks - IMPACT_TICK) % 10 == 0 && target != null) {
                this.thanos.getNavigation().stop();
                this.thanos.getLookControl().lookAt(target, 90.0F, 90.0F);
                if (!this.thanos.canSee(target)) {
                    this.thanos.setTarget(null);
                } else {
                    this.thanos.setActiveAttackTarget(target.getId());
                    if (this.thanos.getEntityWorld() instanceof ServerWorld serverWorld) {
                        HitResult hit = this.raycast(20.0);
                        if (hit instanceof EntityHitResult entityHit) {
                            entityHit.getEntity().damage(serverWorld, this.thanos.getDamageSources().indirectMagic(this.thanos, this.thanos), 5.0F);
                        }
                    }
                }
            }
        }

        private HitResult raycast(double range) {
            Vec3d from = this.thanos.getEyePos();
            Vec3d view = this.thanos.getRotationVec(1.0F);
            Vec3d to = from.add(view.multiply(range));
            HitResult blockHit = this.thanos.getEntityWorld().raycast(
                    new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this.thanos));
            EntityHitResult entityHit = ProjectileUtil.raycast(
                    this.thanos, from, blockHit.getPos(), new Box(from, to).expand(1.0),
                    entity -> entity instanceof LivingEntity && entity.isAlive(), range * range);
            return entityHit != null ? entityHit : blockHit;
        }

        @Override
        public void stop() {
            this.cooldown = 100 + this.thanos.getRandom().nextInt(60);
            this.thanos.setActiveAttackTarget(0);
        }
    }
}
