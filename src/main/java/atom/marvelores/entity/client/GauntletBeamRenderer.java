package atom.marvelores.entity.client;

import atom.marvelores.item.custom.InfinityStonePowers;
import atom.marvelores.item.custom.ThanosGauntletItem;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public class GauntletBeamRenderer {
    public static void render(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) return;

        float partialTicks = client.getRenderTickCounter().getTickProgress(false);
        Vec3d camPos = context.worldState().cameraRenderState.pos;
        MatrixStack matrices = context.matrices();

        for (AbstractClientPlayerEntity player : client.world.getPlayers()) {
            if (!ThanosGauntletItem.isFiringPowerBeam(player)) continue;

            Vec3d look = player.getRotationVec(partialTicks);
            Vec3d right = look.crossProduct(new Vec3d(0.0, 1.0, 0.0)).normalize();
            Vec3d start = player.getCameraPosVec(partialTicks)
                    .add(look.multiply(0.55))
                    .add(right.multiply(0.45))
                    .add(0.0, -0.32, 0.0);
            Vec3d end = InfinityStonePowers.pickBeamHit(client.world, player, InfinityStonePowers.POWER_BEAM_RANGE, partialTicks).getPos();

            float time = player.age + partialTicks;
            float texVOff = (time * 0.5F) % 1.0F;

            matrices.push();
            matrices.translate(start.x - camPos.x, start.y - camPos.y, start.z - camPos.z);
            ThanosRenderer.renderBeam(matrices, context.commandQueue(), end.subtract(start), time, texVOff, 0.15F);
            matrices.pop();
        }
    }
}
