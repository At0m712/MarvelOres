package atom.marvelores.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

import java.util.List;

import static net.minecraft.world.entity.projectile.ProjectileUtil.getEntityHitResult;


public class InfinityStonePowers {

    public static int ticks = 60;
    public static final int POWER_BEAM_RANGE = 40;

    private static int frozenTicksRemaining = 0;

    public static void tickPowerStone(Level level, Player user, ItemStack stack, int remainingUseTicks) {
        int elapsedTicks = stack.getUseDuration(user) - remainingUseTicks;

        if (level instanceof ServerLevel serverLevel) {
            if (elapsedTicks == 0) {
                level.playSound(null, user.blockPosition(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 1.5F, 1.0F);
            }

            if (elapsedTicks % 5 == 0) {
                HitResult hit = pickBeamHit(level, user, 50.0D, 1.0F);

                if (hit instanceof EntityHitResult entityHit) {
                    entityHit.getEntity().hurtServer(serverLevel, user.damageSources().magic(), 20.0F);
                }
            }
        }
    }

    public static HitResult pickBeamHit(Level level, Entity shooter, double range, float partialTicks) {

        HitResult blockHit = shooter.pick(range, partialTicks, false);

        Vec3 start = shooter.getEyePosition(partialTicks);
        Vec3 end = blockHit.getLocation();
        AABB box = new AABB(start, end).inflate(1.0D);

        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                level, shooter, start, end, box,
                entity -> entity instanceof LivingEntity && entity.isAlive(),
                0.3F
        );

        if (entityHit != null) {
            return entityHit;
        }
        return blockHit;
    }

    public static void publistartTimeStop(MinecraftServer server, int durationTicks){
        if (!server.tickRateManager().isFrozen()){
            frozenTicksRemaining = durationTicks;
            server.tickRateManager().setFrozen(true);
        }
    }

    public static void tick(MinecraftServer server){
        if(frozenTicksRemaining > 0){
            frozenTicksRemaining--;
            if(frozenTicksRemaining == 0){
                server.tickRateManager().setFrozen(false);
            }
        }
    }

    public static InteractionResult useTimeStone(Level level, Player user, ItemStack stack, InteractionHand hand){
        user.startUsingItem(hand);

        if(!level.isClientSide() && level instanceof ServerLevel serverLevel){
            if(!serverLevel.getServer().tickRateManager().isFrozen()){
                publistartTimeStop(serverLevel.getServer(), 200);
                user.getCooldowns().addCooldown(stack, 400);
            }else {
                return InteractionResult.PASS;
            }
        }
        return InteractionResult.SUCCESS;
    }

    public static InteractionResult usePowerStone(Level level, Player user, ItemStack stack, InteractionHand hand){
        user.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    public static InteractionResult useSpaceStone(Level level, Player user, ItemStack stack,InteractionHand hand){

        user.startUsingItem(hand);
        if(!level.isClientSide()){
            HitResult hit = user.pick(50.0D, 1.0F, false);
            Vec3 targetPos = hit.getLocation();


            if (hit.getType() == HitResult.Type.BLOCK){
                user.teleportTo(targetPos.x, targetPos.y, targetPos.z);
                user.resetFallDistance();
                user.getCooldowns().addCooldown(stack, ticks);
            }
        }

        return InteractionResult.SUCCESS;
    }

    public static InteractionResult useRealityStone(Level level, Player user, ItemStack stack){
        return InteractionResult.PASS;
    }

    public static InteractionResult useSoulStone(Level level, Player user, ItemStack stack){

        if (!level.isClientSide() && level instanceof ServerLevel serverLevel){
            AABB searchBox = user.getBoundingBox().inflate(60.0D);
            List<LivingEntity> enemies = level.getEntitiesOfClass(LivingEntity.class, searchBox, entity -> entity instanceof Enemy && entity.isAlive());
            for (LivingEntity target : enemies){
                target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 600, 0, false, false));
            }
            level.playSound(null, user.blockPosition(), SoundEvents.SOUL_ESCAPE.value(),SoundSource.PLAYERS, 1.0F, 1.0F);
            user.getCooldowns().addCooldown(stack, 200);
        }
        return InteractionResult.SUCCESS;
    }

    public static InteractionResult useMindStone(Level level, Player user, ItemStack stack, InteractionHand hand){

        user.startUsingItem(hand);
        if(!level.isClientSide()){
        Vec3 from = user.getEyePosition();
        Vec3 to = from.add(user.getLookAngle().scale(20.0D));

        EntityHitResult entityHit = getEntityHitResult(level, user, from, to, new AABB(from, to).inflate(1.0D), entity -> entity instanceof LivingEntity && entity.isAlive(), 0.3F);

        if (entityHit != null){
            if (entityHit != null && entityHit.getEntity() instanceof Mob mob){
                mob.setTarget(null);
                user.getCooldowns().addCooldown(stack, ticks);
                return InteractionResult.SUCCESS;
            }
        }
        }
        return InteractionResult.PASS;
    }

}
