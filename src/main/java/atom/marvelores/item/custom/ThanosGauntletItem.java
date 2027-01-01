package atom.marvelores.item.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.StringRepresentable;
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
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ThanosGauntletItem extends AxeItem {
    public static final String ACTIVE_STONE_TAG = "ActiveStone";

    public enum InfinityStones implements StringRepresentable {
        TIME("time"),
        POWER("power"),
        SPACE("space"),
        REALITY("reality"),
        SOUL("soul"),
        MIND("mind");

        private final String name;

        InfinityStones(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }

        public InfinityStones cycle() {
            InfinityStones[] vals = values();
            return vals[(this.ordinal() + 1) % vals.length];
        }

        public static InfinityStones byName(String name) {
            for (InfinityStones stone : values()) {
                if (stone.name.equalsIgnoreCase(name)) {
                    return stone;
                }
            }
            return TIME;
        }
    }

    public ThanosGauntletItem(Tier tier, float attackDamageModifier, float attackSpeedModifier, Properties properties) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
    }

    public static InfinityStones getActiveStone(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains(ACTIVE_STONE_TAG)) {
            return InfinityStones.byName(tag.getString(ACTIVE_STONE_TAG));
        }
        return InfinityStones.TIME;
    }

    public static void setActiveStone(ItemStack stack, InfinityStones stone) {
        stack.getOrCreateTag().putString(ACTIVE_STONE_TAG, stone.getSerializedName());
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 40;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.NONE;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTime) {
        if (getActiveStone(stack) == InfinityStones.POWER) {
            entity.playSound(SoundEvents.SPYGLASS_STOP_USING, 1.0F, 1.0F);
            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(stack.getItem(), InfinityStonePowers.ticks);
            }
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (getActiveStone(stack) == InfinityStones.POWER) {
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
        if (getActiveStone(stack) == InfinityStones.POWER && entity instanceof Player player) {
            InfinityStonePowers.tickPowerStone(level, player, stack, remainingUseTicks);
        }
    }

    public static boolean isFiringPowerBeam(LivingEntity entity) {
        if (!entity.isUsingItem()) {
            return false;
        }
        ItemStack stack = entity.getUseItem();
        return stack.getItem() instanceof ThanosGauntletItem
                && getActiveStone(stack) == InfinityStones.POWER;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);

        if (user.isShiftKeyDown()) {
            if (!level.isClientSide()) {
                InfinityStones current = getActiveStone(stack);
                InfinityStones next = current.cycle();
                setActiveStone(stack, next);
                user.displayClientMessage(Component.literal("Active stone : " + next.getSerializedName()), true);
            }
            return InteractionResultHolder.success(stack);
        }

        InfinityStones stone = getActiveStone(stack);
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
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.marvelores.thanos_gauntlet"));
        super.appendHoverText(stack, level, tooltipComponents, tooltipFlag);
    }
}
