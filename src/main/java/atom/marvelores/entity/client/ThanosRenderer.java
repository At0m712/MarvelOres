package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;
import atom.marvelores.entity.custom.ThanosEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class ThanosRenderer extends MobRenderer<ThanosEntity, ThanosModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "textures/entity/thanos/thanos.png");
    private static final ResourceLocation BEAM_LOCATION = ResourceLocation.fromNamespaceAndPath(MarvelOres.MOD_ID, "textures/entity/thanos/thanos_beam.png");
    private static final RenderType BEAM_RENDER_TYPE = RenderType.entityCutoutNoCull(BEAM_LOCATION);

    public ThanosRenderer(EntityRendererProvider.Context context) {
        super(context, new ThanosModel(context.bakeLayer(ModModelLayerLocations.THANOS)), 0.45f);
    }

    @Override
    public ResourceLocation getTextureLocation(ThanosEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(ThanosEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, bufferSource, packedLight);
        LivingEntity target = entity.getActiveAttackTarget();
        if (target != null) {
            float time = entity.tickCount + partialTicks;
            float texVOff = (time * 0.5F) % 1.0F;
            Vec3 targetPos = new Vec3(
                    Mth.lerp(partialTicks, target.xOld, target.getX()),
                    Mth.lerp(partialTicks, target.yOld, target.getY()) + target.getBbHeight() * 0.5,
                    Mth.lerp(partialTicks, target.zOld, target.getZ())
            );
            Vec3 startPos = entity.getEyePosition(partialTicks);
            poseStack.pushPose();
            poseStack.translate(0.0F, entity.getEyeHeight(), 0.0F);
            renderBeam(poseStack, bufferSource, targetPos.subtract(startPos), time, texVOff, 0.282F);
            poseStack.popPose();
        }
    }

    public static void renderBeam(PoseStack poseStack, MultiBufferSource bufferSource, Vec3 beamVector, float timeInTicks, float texVOff, float radius) {
        float length = (float) (beamVector.length() + 1.0);
        beamVector = beamVector.normalize();
        float xRot = (float) Math.acos(beamVector.y);
        float yRot = ((float) Math.PI / 2F) - (float) Math.atan2(beamVector.z, beamVector.x);
        poseStack.mulPose(Axis.YP.rotationDegrees(yRot * (180F / (float) Math.PI)));
        poseStack.mulPose(Axis.XP.rotationDegrees(xRot * (180F / (float) Math.PI)));

        float rot = timeInTicks * 0.05F * -1.5F;
        int red = 170, green = 30, blue = 255;

        float wnx = Mth.cos(rot + 2.3561945F) * radius;
        float wnz = Mth.sin(rot + 2.3561945F) * radius;
        float enx = Mth.cos(rot + ((float) Math.PI / 4F)) * radius;
        float enz = Mth.sin(rot + ((float) Math.PI / 4F)) * radius;
        float wsx = Mth.cos(rot + 3.926991F) * radius;
        float wsz = Mth.sin(rot + 3.926991F) * radius;
        float esx = Mth.cos(rot + 5.4977875F) * radius;
        float esz = Mth.sin(rot + 5.4977875F) * radius;

        float minV = -1.0F + texVOff;
        float maxV = minV + length * 2.5F;

        PoseStack.Pose pose = poseStack.last();
        VertexConsumer buffer = bufferSource.getBuffer(BEAM_RENDER_TYPE);

        vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.4999F, maxV);
        vertex(buffer, pose, wnx, 0.0F, wnz, red, green, blue, 0.4999F, minV);
        vertex(buffer, pose, enx, 0.0F, enz, red, green, blue, 0.0F, minV);
        vertex(buffer, pose, enx, length, enz, red, green, blue, 0.0F, maxV);

        vertex(buffer, pose, enx, length, enz, red, green, blue, 0.4999F, maxV);
        vertex(buffer, pose, enx, 0.0F, enz, red, green, blue, 0.4999F, minV);
        vertex(buffer, pose, esx, 0.0F, esz, red, green, blue, 0.0F, minV);
        vertex(buffer, pose, esx, length, esz, red, green, blue, 0.0F, maxV);

        vertex(buffer, pose, esx, length, esz, red, green, blue, 0.4999F, maxV);
        vertex(buffer, pose, esx, 0.0F, esz, red, green, blue, 0.0F, minV);
        vertex(buffer, pose, wsx, 0.0F, wsz, red, green, blue, 0.0F, minV);
        vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.0F, maxV);

        vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.4999F, maxV);
        vertex(buffer, pose, wsx, 0.0F, wsz, red, green, blue, 0.0F, minV);
        vertex(buffer, pose, wnx, 0.0F, wnz, red, green, blue, 0.0F, minV);
        vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.0F, maxV);

        float vBase = Mth.floor(timeInTicks) % 2 == 0 ? 0.5F : 0.0F;
        vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.5F, vBase + 0.5F);
        vertex(buffer, pose, enx, length, enz, red, green, blue, 1.0F, vBase + 0.5F);
        vertex(buffer, pose, esx, length, esz, red, green, blue, 1.0F, vBase);
        vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.5F, vBase);
    }

    private static void vertex(VertexConsumer builder, PoseStack.Pose pose, float x, float y, float z, int red, int green, int blue, float u, float v) {
        builder.addVertex(pose, x, y, z)
                .setColor(red, green, blue, 255)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(15728880)
                .setNormal(pose, 0.0F, 1.0F, 0.0F);
    }
}
