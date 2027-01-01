package atom.marvelores.entity.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class ThanosEntity extends Monster {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState throwHelmetAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    private static final EntityDataAccessor<Boolean> HAS_HELMET =
            SynchedEntityData.defineId(ThanosEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_ID_ATTACK_TARGET =
            SynchedEntityData.defineId(ThanosEntity.class, EntityDataSerializers.INT);

    private boolean isPlayingThrowHelmet = false;
    private int throwHelmetTicks = 0;
    private boolean hasThrowHelmet = false;

    private final ServerBossEvent bossEvent =
            new ServerBossEvent(Component.literal("Thanos"), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.NOTCHED_12);

    public ThanosEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 1000;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HAS_HELMET, true);
        builder.define(DATA_ID_ATTACK_TARGET, 0);
    }

    public boolean hasHelmet() {
        return this.entityData.get(HAS_HELMET);
    }

    public void setHasHelmet(boolean hasHelmet) {
        this.entityData.set(HAS_HELMET, hasHelmet);
    }

    private void setActiveAttackTarget(int entityId) {
        this.entityData.set(DATA_ID_ATTACK_TARGET, entityId);
    }

    public boolean hasActiveAttackTarget() {
        return this.entityData.get(DATA_ID_ATTACK_TARGET) != 0;
    }

    public @Nullable LivingEntity getActiveAttackTarget() {
        if (!this.hasActiveAttackTarget()) {
            return null;
        } else if (this.level().isClientSide()) {
            Entity entity = this.level().getEntity(this.entityData.get(DATA_ID_ATTACK_TARGET));
            return entity instanceof LivingEntity living ? living : null;
        } else {
            return this.getTarget();
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ThanosRangedAttackGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8f));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ZOMBIE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        } else {
            if (this.isPowered() && !this.hasThrowHelmet) {
                this.hasThrowHelmet = true;
                this.isPlayingThrowHelmet = true;
                this.throwHelmetTicks = 0;
                this.level().broadcastEntityEvent(this, (byte) 61);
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
    public boolean doHurtTarget(Entity target) {
        this.level().broadcastEntityEvent(this, (byte) 4);
        this.playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 10.0F, this.getVoicePitch());
        return super.doHurtTarget(target);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 4) {
            this.attack2AnimationState.start(this.tickCount);
        } else if (id == 62) {
            this.attack1AnimationState.start(this.tickCount);
        } else if (id == 61) {
            this.throwHelmetAnimationState.start(this.tickCount);
        } else {
            super.handleEntityEvent(id);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 600.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 8.0)
                .add(Attributes.ATTACK_KNOCKBACK, 3.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    public boolean isPowered() {
        return this.getHealth() <= this.getMaxHealth() / 2.0F;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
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
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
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
            double dist = this.thanos.distanceToSqr(target);
            return dist >= MIN_DISTANCE && dist <= MAX_DISTANCE && this.thanos.getSensing().hasLineOfSight(target);
        }

        @Override
        public boolean canContinueToUse() {
            return this.animationTicks < ANIMATION_DURATION && this.thanos.getTarget() != null;
        }

        @Override
        public void start() {
            this.animationTicks = 0;
            this.thanos.getNavigation().stop();
            this.thanos.level().broadcastEntityEvent(this.thanos, (byte) 62);
        }

        @Override
        public void tick() {
            LivingEntity target = this.thanos.getTarget();
            if (target != null) {
                this.thanos.getLookControl().setLookAt(target, 30.0F, 30.0F);
            }
            this.animationTicks++;

            if (this.animationTicks == IMPACT_TICK && target != null) {
                this.thanos.playSound(SoundEvents.WARDEN_SONIC_BOOM, 3.0F, 1.0F);
                this.thanos.setActiveAttackTarget(target.getId());
            }
            if (this.animationTicks >= IMPACT_TICK && (this.animationTicks - IMPACT_TICK) % 10 == 0 && target != null) {
                this.thanos.getNavigation().stop();
                this.thanos.getLookControl().setLookAt(target, 90.0F, 90.0F);
                if (!this.thanos.hasLineOfSight(target)) {
                    this.thanos.setTarget(null);
                } else {
                    this.thanos.setActiveAttackTarget(target.getId());
                    HitResult hit = this.pick(20.0, 1.0F);
                    if (hit instanceof EntityHitResult entityHit) {
                        entityHit.getEntity().hurt(this.thanos.damageSources().indirectMagic(this.thanos, this.thanos), 5.0F);
                    }
                }
            }
        }

        private HitResult pick(double range, float partialTicks) {
            Vec3 from = this.thanos.getEyePosition(partialTicks);
            Vec3 view = this.thanos.getViewVector(partialTicks);
            Vec3 to = from.add(view.scale(range));
            HitResult blockHit = this.thanos.level().clip(
                    new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.thanos));
            EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                    this.thanos.level(), this.thanos, from, blockHit.getLocation(), new AABB(from, to).inflate(1.0),
                    entity -> entity instanceof LivingEntity && entity.isAlive(), 0.3F);
            return entityHit != null ? entityHit : blockHit;
        }

        @Override
        public void stop() {
            this.cooldown = 100 + this.thanos.getRandom().nextInt(60);
            this.thanos.setActiveAttackTarget(0);
        }
    }
}
