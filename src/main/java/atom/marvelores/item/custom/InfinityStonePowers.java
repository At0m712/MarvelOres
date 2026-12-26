package atom.marvelores.item.custom;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class InfinityStonePowers {

    public static int ticks = 60;

    public static InteractionResult useTimeStone(Level level, Player user, ItemStack stack){
        return InteractionResult.PASS;
    }

    public static InteractionResult usePowerStone(Level level, Player user, ItemStack stack){
        return InteractionResult.PASS;
    }

    public static InteractionResult useSpaceStone(Level level, Player user, ItemStack stack){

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
        return InteractionResult.PASS;
    }

    public static InteractionResult useMindStone(Level level, Player user, ItemStack stack){
        return InteractionResult.PASS;
    }
}
