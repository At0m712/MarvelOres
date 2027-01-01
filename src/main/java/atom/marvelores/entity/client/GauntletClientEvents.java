package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;
import atom.marvelores.item.custom.InfinityStonePowers;
import atom.marvelores.item.custom.ThanosGauntletItem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = MarvelOres.MOD_ID, value = Dist.CLIENT)
public class GauntletClientEvents {
    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) return;
        Minecraft client = Minecraft.getInstance();
        if (client.level == null) return;

        float partialTicks = event.getPartialTick().getGameTimeDeltaPartialTick(false);
        Vec3 camPos = event.getCamera().getPosition();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = client.renderBuffers().bufferSource();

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
            ThanosRenderer.renderBeam(poseStack, buffers, end.subtract(start), time, texVOff, 0.15F);
            poseStack.popPose();
        }
        buffers.endBatch();
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null || !client.level.tickRateManager().isFrozen()) return;
        event.getGuiGraphics().fill(0, 0, event.getGuiGraphics().guiWidth(), event.getGuiGraphics().guiHeight(), 0x55556B60);
    }
}
