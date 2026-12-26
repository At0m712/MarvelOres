package atom.marvelores.item.custom;

import atom.marvelores.data.ModDataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;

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
            case TIME -> InfinityStonePowers.useTimeStone(level, user, itemStack);
            case POWER -> InfinityStonePowers.usePowerStone(level, user, itemStack);
            case SPACE -> InfinityStonePowers.useSpaceStone(level, user, itemStack);
            case REALITY -> InfinityStonePowers.useRealityStone(level, user, itemStack);
            case SOUL -> InfinityStonePowers.useSoulStone(level, user, itemStack);
            case MIND -> InfinityStonePowers.useMindStone(level, user, itemStack);
        };
    }
}