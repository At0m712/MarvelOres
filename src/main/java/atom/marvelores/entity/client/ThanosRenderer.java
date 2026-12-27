package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;

import atom.marvelores.entity.custom.ThanosEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class ThanosRenderer extends MobRenderer<ThanosEntity, ThanosRenderState, ThanosModel> {
    private static final Identifier THANOS_BEAM_LOCATION = Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "textures/entity/thanos/thanos_beam.png");
    private static final RenderType BEAM_RENDER_TYPE;

    public ThanosRenderer(EntityRendererProvider.Context context) {
        super(context, new ThanosModel(context.bakeLayer(ModModelLayerLocations.THANOS)), 0.45f);
    }

    @Override
    public Identifier getTextureLocation(ThanosRenderState state) {
        return Identifier.fromNamespaceAndPath(MarvelOres.MOD_ID, "textures/entity/thanos/thanos.png");
    }


    private Vec3 getPosition(final LivingEntity entity, final double yOffset, final float partialTicks) {
        double sx = Mth.lerp((double)partialTicks, entity.xOld, entity.getX());
        double sy = Mth.lerp((double)partialTicks, entity.yOld, entity.getY()) + yOffset;
        double sz = Mth.lerp((double)partialTicks, entity.zOld, entity.getZ());
        return new Vec3(sx, sy, sz);
    }

    @Override
    public void submit(final ThanosRenderState state, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);
        Vec3 targetPosition = state.attackTargetPosition;
        if (targetPosition != null) {
            float texVOff = state.ageInTicks * 0.5F % 1.0F;
            poseStack.pushPose();
            poseStack.translate(0.0F, state.eyeHeight, 0.0F);
            renderBeam(poseStack, submitNodeCollector, targetPosition.subtract(state.eyePosition), state.ageInTicks,texVOff, 0.282F);
            poseStack.popPose();
        }
    }

    public static void renderBeam(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, Vec3 beamVector, final float timeInTicks, final float texVOff, final float radius) {
        float length = (float)(beamVector.length() + (double)1.0F);
        beamVector = beamVector.normalize();
        float xRot = (float)Math.acos(beamVector.y);
        float yRot = ((float)Math.PI / 2F) - (float)Math.atan2(beamVector.z, beamVector.x);
        poseStack.rotateDegrees(Axis.YP, yRot * (180F / (float)Math.PI));
        poseStack.rotateDegrees(Axis.XP, xRot * (180F / (float)Math.PI));
        float rot = timeInTicks * 0.05F * -1.5F;
        int red = 170;
        int green = 30;
        int blue = 255;
        float rr1 = 0.2F;
        float rr2 = radius;
        float wnx = Mth.cos((double)(rot + 2.3561945F)) * radius;
        float wnz = Mth.sin((double)(rot + 2.3561945F)) * radius;
        float enx = Mth.cos((double)(rot + ((float)Math.PI / 4F))) * radius;
        float enz = Mth.sin((double)(rot + ((float)Math.PI / 4F))) * radius;
        float wsx = Mth.cos((double)(rot + 3.926991F)) * radius;
        float wsz = Mth.sin((double)(rot + 3.926991F)) * radius;
        float esx = Mth.cos((double)(rot + 5.4977875F)) * radius;
        float esz = Mth.sin((double)(rot + 5.4977875F)) * radius;
        float wx = Mth.cos((double)(rot + (float)Math.PI)) * 0.2F;
        float wz = Mth.sin((double)(rot + (float)Math.PI)) * 0.2F;
        float ex = Mth.cos((double)(rot + 0.0F)) * 0.2F;
        float ez = Mth.sin((double)(rot + 0.0F)) * 0.2F;
        float nx = Mth.cos((double)(rot + ((float)Math.PI / 2F))) * 0.2F;
        float nz = Mth.sin((double)(rot + ((float)Math.PI / 2F))) * 0.2F;
        float sx = Mth.cos((double)(rot + ((float)Math.PI * 1.5F))) * 0.2F;
        float sz = Mth.sin((double)(rot + ((float)Math.PI * 1.5F))) * 0.2F;
        float minU = 0.0F;
        float maxU = 0.4999F;
        float minV = -1.0F + texVOff;
        float maxV = minV + length * 2.5F;
        submitNodeCollector.submitCustomGeometry(poseStack, BEAM_RENDER_TYPE, (pose, buffer) -> {
            vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, pose, wnx, 0.0F, wnz, red, green, blue, 0.4999F, minV);
            vertex(buffer, pose, enx, 0.0F, enz, red, green, blue, 0.0F, minV);
            vertex(buffer, pose, enx, length, enz, red, green, blue, 0.0F, maxV);

            vertex(buffer, pose, enx, length, enz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, pose, enx, 0.0F, enz, red, green, blue, 0.4999F, minV);
            vertex(buffer, pose, esx, 0.0F, esz, red, green, blue, 0.0F, minV);
            vertex(buffer, pose, esx, length, esz, red, green, blue, 0.0F, maxV);

            vertex(buffer, pose, esx, length, esz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, pose, esx, 0.0F, esz, red, green, blue, 0.4999F, minV);
            vertex(buffer, pose, wsx, 0.0F, wsz, red, green, blue, 0.0F, minV);
            vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.0F, maxV);

            vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, pose, wsx, 0.0F, wsz, red, green, blue, 0.4999F, minV);
            vertex(buffer, pose, wnx, 0.0F, wnz, red, green, blue, 0.0F, minV);
            vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.0F, maxV);

            float vBase = Mth.floor(timeInTicks) % 2 == 0 ? 0.5F : 0.0F;
            vertex(buffer, pose, wnx, length, wnz, red, green, blue, 0.5F, vBase + 0.5F);
            vertex(buffer, pose, enx, length, enz, red, green, blue, 1.0F, vBase + 0.5F);
            vertex(buffer, pose, esx, length, esz, red, green, blue, 1.0F, vBase);
            vertex(buffer, pose, wsx, length, wsz, red, green, blue, 0.5F, vBase);
        });
    }

    private static void vertex(final VertexConsumer builder, final PoseStack.Pose pose, final float x, final float y, final float z, final int red, final int green, final int blue, final float u, final float v) {
        builder.addVertex(pose, x, y, z).setColor(red, green, blue, 255).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(15728880).setNormal(pose, 0.0F, 1.0F, 0.0F);
    }

    @Override
    public ThanosRenderState createRenderState() {
        return new ThanosRenderState();
    }

    @Override
    public void extractRenderState(ThanosEntity entity, ThanosRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.attack1AnimationState.copyFrom(entity.attack1AnimationState);
        state.attack2AnimationState.copyFrom(entity.attack2AnimationState);
        state.throwHelmetAnimationState.copyFrom(entity.throwHelmetAnimationState);

        state.hasHelmet = entity.hasHelmet();

        state.eyePosition = entity.getEyePosition(partialTicks);
        LivingEntity targetEntity = entity.getActiveAttackTarget();

        if (targetEntity != null) {
            state.attackTargetPosition = this.getPosition(targetEntity, (double)targetEntity.getBbHeight() * (double)0.5F, partialTicks);
        } else {
            state.attackTargetPosition = null;
        }
    }

    static {
        BEAM_RENDER_TYPE = RenderTypes.entityCutout(THANOS_BEAM_LOCATION);
    }
}