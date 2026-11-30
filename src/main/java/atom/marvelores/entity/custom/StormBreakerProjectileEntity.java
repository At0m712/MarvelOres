package atom.marvelores.entity.custom;

import atom.marvelores.entity.ModEntities;
import atom.marvelores.item.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class StormBreakerProjectileEntity extends AbstractArrow {
    private boolean isReturning = false;
    private ItemStack itemStack = new ItemStack(ModItems.URU_AXE.get());

    public StormBreakerProjectileEntity(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    public StormBreakerProjectileEntity(Level level, LivingEntity player, ItemStack stack) {
        super(ModEntities.STORMBREAKER.get(), player, level);
        this.itemStack = stack.copyWithCount(1);
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    @Override
    protected ItemStack getPickupItem() {
        return this.itemStack.copy();
    }

    @Override
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.ANVIL_LAND;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.put("StormBreakerItem", this.itemStack.save(new CompoundTag()));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("StormBreakerItem", 10)) {
            this.itemStack = ItemStack.of(tag.getCompound("StormBreakerItem"));
        }
    }

    @Override
    public void tick() {
        Entity owner = this.getOwner();
        if (this.isReturning && owner != null && owner.isAlive()) {
            this.setNoPhysics(true);
            Vec3 target = owner.getEyePosition().subtract(this.position());
            double distance = target.length();
            if (distance < 1.5) {
                Level level = this.level();
                if (owner instanceof Player player && !level.isClientSide()) {
                    if (!player.getInventory().add(this.getPickupItem())) {
                        this.spawnAtLocation(this.getPickupItem());
                    }
                    level.playSound(null, player.getX(), player.getY(), player.getZ(),
                            SoundEvents.ARMOR_EQUIP_IRON, SoundSource.PLAYERS, 1.0f, 1.0f);
                    this.discard();
                    return;
                }
            } else {
                Vec3 desiredVelocity = target.normalize().scale(1.8);
                this.setDeltaMovement(this.getDeltaMovement().scale(0.8).add(desiredVelocity.scale(0.2)));
            }
        }
        super.tick();
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        Entity entity = entityHitResult.getEntity();
        if (entity == this.getOwner() || this.isReturning) {
            return;
        }
        Level level = this.level();
        if (!level.isClientSide()) {
            entity.hurt(this.damageSources().thrown(this, this.getOwner()), 40.0f);
            level.playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 1.0f, 1.0f);
            if (this.getOwner() != null) {
                this.isReturning = true;
                level.playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.TRIDENT_RETURN, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        Level level = this.level();
        if (!level.isClientSide() && this.getOwner() != null) {
            this.isReturning = true;
            level.playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.TRIDENT_RETURN, SoundSource.PLAYERS, 1.0f, 1.0f);
        }
    }
}
