package atom.marvelores.item.custom;

import atom.marvelores.data.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

import java.util.List;

import static atom.marvelores.data.ModDataComponents.InfinityStones.POWER;

public class ThanosGauntletItem extends AxeItem {
    public ThanosGauntletItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 40;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.NONE;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTime) {
        ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES.get(), ModDataComponents.InfinityStones.TIME);
        if (current == POWER) {
            entity.playSound(SoundEvents.SPYGLASS_STOP_USING, 1.0F, 1.0F);
            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(stack.getItem(), InfinityStonePowers.ticks);
            }
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES.get(), ModDataComponents.InfinityStones.TIME);
        if (current == POWER) {
            entity.playSound(SoundEvents.SPYGLASS_STOP_USING, 1.0F, 1.0F);
            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(stack.getItem(), InfinityStonePowers.ticks);
            }
        }
        return super.finishUsingItem(stack, level, entity);
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseTicks) {
        super.onUseTick(level, entity, stack, remainingUseTicks);
        ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES.get(), ModDataComponents.InfinityStones.TIME);
        if (current == POWER && entity instanceof Player player) {
            InfinityStonePowers.tickPowerStone(level, player, stack, remainingUseTicks);
        }
    }

    public static boolean isFiringPowerBeam(LivingEntity entity) {
        if (!entity.isUsingItem()) {
            return false;
        }
        ItemStack stack = entity.getUseItem();
        return stack.getItem() instanceof ThanosGauntletItem
                && stack.getOrDefault(ModDataComponents.STONES.get(), ModDataComponents.InfinityStones.TIME) == POWER;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);

        if (user.isShiftKeyDown()) {
            if (!level.isClientSide()) {
                ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES.get(), ModDataComponents.InfinityStones.TIME);
                ModDataComponents.InfinityStones next = current.cycle();
                stack.set(ModDataComponents.STONES.get(), next);
                user.displayClientMessage(Component.literal("Active stone : " + next.getSerializedName()), true);
            }
            return InteractionResultHolder.success(stack);
        }

        ModDataComponents.InfinityStones stone = stack.getOrDefault(ModDataComponents.STONES.get(), ModDataComponents.InfinityStones.TIME);
        return switch (stone) {
            case TIME -> InfinityStonePowers.useTimeStone(level, user, stack, hand);
            case POWER -> InfinityStonePowers.usePowerStone(level, user, stack, hand);
            case SPACE -> InfinityStonePowers.useSpaceStone(level, user, stack, hand);
            case REALITY -> InfinityStonePowers.useRealityStone(level, user, stack);
            case SOUL -> InfinityStonePowers.useSoulStone(level, user, stack);
            case MIND -> InfinityStonePowers.useMindStone(level, user, stack, hand);
        };
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.marvelores.thanos_gauntlet"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
