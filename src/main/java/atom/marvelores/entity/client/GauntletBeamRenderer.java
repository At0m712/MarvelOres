package atom.marvelores.entity.client;

import atom.marvelores.item.custom.InfinityStonePowers;
import atom.marvelores.item.custom.ThanosGauntletItem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public class GauntletBeamRenderer {
    public static void render(WorldRenderContext context) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null || context.matrixStack() == null || context.consumers() == null) return;

        float partialTicks = context.tickCounter().getGameTimeDeltaPartialTick(false);
        Vec3 camPos = context.camera().getPosition();
        PoseStack poseStack = context.matrixStack();

        for (AbstractClientPlayer player : client.level.players()) {
            if (!ThanosGauntletItem.isFiringPowerBeam(player)) continue;

            Vec3 look = player.getViewVector(partialTicks);
            Vec3 right = look.cross(new Vec3(0.0, 1.0, 0.0)).normalize();
            Vec3 start = player.getEyePosition(partialTicks)
                    .add(look.scale(0.55))
                    .add(right.scale(0.45))
                    .add(0.0, -0.32, 0.0);
            Vec3 end = InfinityStonePowers.pickBeamHit(client.level, player, InfinityStonePowers.POWER_BEAM_RANGE, partialTicks).getLocation();

            float time = player.tickCount + partialTicks;
            float texVOff = (time * 0.5F) % 1.0F;

            poseStack.pushPose();
            poseStack.translate(start.x - camPos.x, start.y - camPos.y, start.z - camPos.z);
            ThanosRenderer.renderBeam(poseStack, context.consumers(), end.subtract(start), time, texVOff, 0.15F);
            poseStack.popPose();
        }
    }
}
