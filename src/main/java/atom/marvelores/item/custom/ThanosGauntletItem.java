package atom.marvelores.item.custom;

import atom.marvelores.data.ModDataComponents;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.consume.UseAction;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import java.util.function.Consumer;

import static atom.marvelores.data.ModDataComponents.InfinityStones.POWER;

public class ThanosGauntletItem extends Item {
    public ThanosGauntletItem(ToolMaterial material, float attackDamage, float attackSpeed, Settings settings) {
        super(settings.axe(material, attackDamage, attackSpeed));
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 40;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.NONE;
    }

    @Override
    public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);
        if (current == POWER) {
            user.playSound(SoundEvents.ITEM_SPYGLASS_STOP_USING, 1.0F, 1.0F);
            if (user instanceof PlayerEntity player) {
                player.getItemCooldownManager().set(stack, InfinityStonePowers.ticks);
            }
            return true;
        }
        return false;
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);
        if (current == POWER) {
            user.playSound(SoundEvents.ITEM_SPYGLASS_STOP_USING, 1.0F, 1.0F);
            if (user instanceof PlayerEntity player) {
                player.getItemCooldownManager().set(stack, InfinityStonePowers.ticks);
            }
        }
        return super.finishUsing(stack, world, user);
    }

    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        super.usageTick(world, user, stack, remainingUseTicks);
        ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);
        if (current == POWER && user instanceof PlayerEntity player) {
            InfinityStonePowers.tickPowerStone(world, player, stack, remainingUseTicks);
        }
    }

    public static boolean isFiringPowerBeam(LivingEntity entity) {
        if (!entity.isUsingItem()) {
            return false;
        }
        ItemStack stack = entity.getActiveItem();
        return stack.getItem() instanceof ThanosGauntletItem
                && stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME) == POWER;
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (user.isSneaking()) {
            if (!world.isClient()) {
                ModDataComponents.InfinityStones current = stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);
                ModDataComponents.InfinityStones next = current.cycle();
                stack.set(ModDataComponents.STONES, next);
                user.sendMessage(Text.literal("Active stone : " + next.asString()), true);
            }
            return ActionResult.SUCCESS;
        }

        ModDataComponents.InfinityStones stone = stack.getOrDefault(ModDataComponents.STONES, ModDataComponents.InfinityStones.TIME);
        return switch (stone) {
            case TIME -> InfinityStonePowers.useTimeStone(world, user, stack, hand);
            case POWER -> InfinityStonePowers.usePowerStone(world, user, stack, hand);
            case SPACE -> InfinityStonePowers.useSpaceStone(world, user, stack, hand);
            case REALITY -> InfinityStonePowers.useRealityStone(world, user, stack);
            case SOUL -> InfinityStonePowers.useSoulStone(world, user, stack);
            case MIND -> InfinityStonePowers.useMindStone(world, user, stack, hand);
        };
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
        textConsumer.accept(Text.translatable("tooltip.marvelores.thanos_gauntlet"));
        super.appendTooltip(stack, context, displayComponent, textConsumer, type);
    }
}
