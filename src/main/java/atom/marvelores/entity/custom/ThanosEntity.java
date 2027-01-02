package atom.marvelores.entity.custom;

import atom.marvelores.sound.ModSounds;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

import static net.minecraft.world.entity.projectile.ProjectileUtil.getEntityHitResult;

public class ThanosEntity extends Monster {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState throwHelmetAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    private boolean hasPlayedSpawnSound = false;



    public ThanosEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 1000;
    }
    private static final EntityDataAccessor<Boolean> HAS_HELMET =
            SynchedEntityData.defineId(ThanosEntity.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Integer> DATA_ID_ATTACK_TARGET =
            SynchedEntityData.defineId(ThanosEntity.class, EntityDataSerializers.INT);

    private boolean isPlayingThrowHelmet = false;
    private int throwHelmetTicks = 0;
    private boolean hasThrowHelmet = false;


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

    private void setActiveAttackTarget(final int entityId) {
        this.entityData.set(DATA_ID_ATTACK_TARGET, entityId);
    }

    public boolean hasActiveAttackTarget() {
        return (Integer)this.entityData.get(DATA_ID_ATTACK_TARGET) != 0;
    }

    public @Nullable LivingEntity getActiveAttackTarget() {
        if (!this.hasActiveAttackTarget()) {
            return null;
        } else if (this.level().isClientSide()) {
            Entity entity = this.level().getEntity((Integer) this.entityData.get(DATA_ID_ATTACK_TARGET));
            if (entity instanceof LivingEntity) {
                LivingEntity livingEntity = (LivingEntity) entity;
                return livingEntity;
            } else {
                return null;
            }
        } else {
            return this.getTarget();
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ThanosRangedAttackGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8f));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, (double)1.0F, false));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal(this, Player.class, true));
    }


    // ANIMATIONS
    private void setupAnimationStates() {
        if(this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    protected SoundEvent getAmbientSound() {
        return ModSounds.THANOS_AMBIENT;
    }

    protected SoundEvent getHurtSound(final DamageSource source) {
        return ModSounds.THANOS_HURT;
    }

    protected SoundEvent getDeathSound() {
        return ModSounds.THANOS_DEATH;
    }

    protected SoundEvent getStepSound() {
        return SoundEvents.ZOMBIE_STEP;
    }

    @Override
    public void tick() {
        super.tick();

        if(this.level().isClientSide()) {
            this.setupAnimationStates();
        }
        if(!this.level().isClientSide()){
            if (this.isPowered() && !this.hasThrowHelmet){
                this.hasThrowHelmet = true;
                this.isPlayingThrowHelmet = true;
                this.throwHelmetTicks = 0;
                this.level().broadcastEntityEvent(this, (byte)61);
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

    public boolean doHurtTarget(final ServerLevel level, final Entity target) {
        level.broadcastEntityEvent(this, (byte)4);
        this.playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 3.0F, 1.0F);
        this.playSound(ModSounds.THANOS_MELEE, 2.0F, 1.0F);
        return super.doHurtTarget(level, target);
    }


    public void handleEntityEvent(final @EntityEvent.Value byte id) {
        if (id == 4) {
            this.attack2AnimationState.start(this.tickCount);
        } else if (id == 62) {
            this.attack1AnimationState.start(this.tickCount);
         }else if (id == 61) {
            this.throwHelmetAnimationState.start(this.tickCount);
        }
        else {
            super.handleEntityEvent(id);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 600d)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 8d)
                .add(Attributes.ATTACK_KNOCKBACK, 3d)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1d)
                .add(Attributes.FOLLOW_RANGE, 24D);
    }

    private final ServerBossEvent bossEvent =
            new ServerBossEvent(this.uuid, Component.literal("Thanos"), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.NOTCHED_12);


    public boolean isPowered() {
        return this.getHealth() <= this.getMaxHealth() / 2.0F;
    }

    /* BOSS BAR */
    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
        if (!this.hasPlayedSpawnSound) {
            this.hasPlayedSpawnSound = true;
            this.playSound(ModSounds.THANOS_SPAWN, 4.0F, 1.0F);
        }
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

        private static final double MIN_DISTANCE = 6.0D * 6.0D;
        private static final double MAX_DISTANCE = 20.0D * 20.0D;
        private static final int ANIMATION_DURATION = 40;
        private static final int IMPACT_TICK = 10;

        public ThanosRangedAttackGoal(ThanosEntity thanos) {
            this.thanos = thanos;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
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
            double distance = this.thanos.distanceToSqr(target);
            return distance >= MIN_DISTANCE
                    && distance <= MAX_DISTANCE
                    && this.thanos.getSensing().hasLineOfSight(target);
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
            if (this.animationTicks >= IMPACT_TICK && (this.animationTicks - IMPACT_TICK) % 10 == 0) {
                if (target != null) {
                    this.thanos.getNavigation().stop();
                    this.thanos.getLookControl().setLookAt(target, 90.0F, 90.0F);
                    if (!this.thanos.hasLineOfSight(target)) {
                        this.thanos.setTarget((LivingEntity) null);
                    } else {
                        this.thanos.setActiveAttackTarget(target.getId());
                        ServerLevel serverLevel = getServerLevel(this.thanos);
                        HitResult hit = this.pick(20.0D, 1.0F, false);
                        if (hit instanceof EntityHitResult entityHit){
                        entityHit.getEntity().hurtServer(serverLevel, this.thanos.damageSources().indirectMagic(this.thanos, this.thanos), 5.0F);
                    }
                    }
                }
            }
        }

        public HitResult pick(final double range, final float a, final boolean withLiquids) {
            Vec3 from = this.thanos.getEyePosition(a);
            Vec3 viewVector = this.thanos.getViewVector(a);
            Vec3 to = from.add(viewVector.x * range, viewVector.y * range, viewVector.z * range);
            HitResult blockHit = this.thanos.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, withLiquids ? net.minecraft.world.level.ClipContext.Fluid.ANY : net.minecraft.world.level.ClipContext.Fluid.NONE, this.thanos));

            HitResult entityHit = getEntityHitResult(this.thanos.level(), this.thanos, from, blockHit.getLocation(), new AABB(from, to).inflate(1.0D), entity -> entity instanceof LivingEntity && entity.isAlive(), 0.3F);
            if (entityHit != null){
                return entityHit;
            } else {
            return blockHit;
            }
        }


        @Override
        public void stop() {
            this.cooldown = 100 + this.thanos.getRandom().nextInt(60);
            this.thanos.setActiveAttackTarget(0);
        }
    }
}

