package atom.marvelores.item.custom;

import atom.marvelores.data.ModDataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;

import static atom.marvelores.data.ModDataComponents.InfinityStones.POWER;
import static atom.marvelores.data.ModDataComponents.InfinityStones.REALITY;

public class ThanosGauntletItem extends Item {
    public ThanosGauntletItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Properties properties) {
        super(properties.axe(material, attackDamage, attackSpeed));
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 3; i++) {
                EntityTypes.TNT.spawn(
                        serverLevel,
                        target.blockPosition(),
                        EntitySpawnReason.TRIGGERED
                );
            }
        }
        super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
        return 40;
    }

    @Override
    public ItemUseAnimation getUseAnimation(final ItemStack itemStack) {
        return ItemUseAnimation.NONE;
    }


    @Override
    public boolean releaseUsing(final ItemStack itemStack, final Level level, final LivingEntity entity, final int remainingTime) {

        ModDataComponents.InfinityStones current = itemStack.getOrDefault(
                ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);

        if (current == POWER) {
            this.stopUsing(entity);
            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(itemStack, InfinityStonePowers.ticks);
            }
            return true;
        }
        return false;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {
        ModDataComponents.InfinityStones current = itemStack.getOrDefault(
                ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);

        if (current == POWER) {
            this.stopUsing(entity);
            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(itemStack, InfinityStonePowers.ticks);
            }
        }
        return super.finishUsingItem(itemStack, level, entity);
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining) {
        super.onUseTick(level, livingEntity, itemStack, ticksRemaining);

        ModDataComponents.InfinityStones current = itemStack.getOrDefault(
                ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);

        if (current == POWER && livingEntity instanceof Player player) {
            InfinityStonePowers.tickPowerStone(level, player, itemStack, ticksRemaining);
        }
    }

    public static boolean isFiringPowerBeam(LivingEntity entity) {
        if (!entity.isUsingItem()) {
            return false;
        }
        ItemStack stack = entity.getUseItem();
        return stack.getItem() instanceof ThanosGauntletItem
                && stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME) == POWER;
    }

    private void stopUsing(final LivingEntity entity) {
        entity.playSound(SoundEvents.SPYGLASS_STOP_USING, 1.0F, 1.0F);
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        ItemStack itemStack = user.getItemInHand(hand);

        if (user.isShiftKeyDown()){
            if (!level.isClientSide()) {
                ModDataComponents.InfinityStones current = itemStack.getOrDefault(
                        ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);

                ModDataComponents.InfinityStones next = current.cycle();

                itemStack.set(ModDataComponents.STONES, next);
                user.sendOverlayMessage(Component.literal("Active stone : " + next.getSerializedName()));
            }
            return InteractionResult.SUCCESS;
        }

        ModDataComponents.InfinityStones stone = itemStack.getOrDefault(
                ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);

        return switch (stone){
            case TIME -> InfinityStonePowers.useTimeStone(level, user, itemStack, hand);
            case POWER -> InfinityStonePowers.usePowerStone(level, user, itemStack, hand);
            case SPACE -> InfinityStonePowers.useSpaceStone(level, user, itemStack, hand);
            case REALITY -> InfinityStonePowers.useRealityStone(level, user, itemStack);
            case SOUL -> InfinityStonePowers.useSoulStone(level, user, itemStack);
            case MIND -> InfinityStonePowers.useMindStone(level, user, itemStack, hand);
        };
    }
}