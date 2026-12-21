package atom.marvelores.entity.custom;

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
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ThanosEntity extends Monster {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState throwHelmetAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;



    public ThanosEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 1000;
    }
    private static final EntityDataAccessor<Boolean> HAS_HELMET =
            SynchedEntityData.defineId(ThanosEntity.class, EntityDataSerializers.BOOLEAN);

    private boolean isPlayingThrowHelmet = false;
    private int throwHelmetTicks = 0;
    private boolean hasThrowHelmet = false;


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HAS_HELMET, true);
    }

    public boolean hasHelmet() {
        return this.entityData.get(HAS_HELMET);
    }

    public void setHasHelmet(boolean hasHelmet) {
        this.entityData.set(HAS_HELMET, hasHelmet);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8f));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, (double)1.0F, false));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, Player.class, true));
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
        return SoundEvents.ZOMBIE_AMBIENT;
    }

    protected SoundEvent getHurtSound(final DamageSource source) {
        return SoundEvents.ZOMBIE_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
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
        this.playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 10.0F, this.getVoicePitch());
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
                .add(Attributes.KNOCKBACK_RESISTANCE, 5d)
                .add(Attributes.FOLLOW_RANGE, 24D);
    }

    private final ServerBossEvent bossEvent =
            new ServerBossEvent(this.uuid, Component.literal("Thanos"), BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.NOTCHED_12);


    public boolean isPowered() {
        return this.getHealth() <= this.getMaxHealth() / 2.0F;
    }

    /* BOSS BAR */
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
}

