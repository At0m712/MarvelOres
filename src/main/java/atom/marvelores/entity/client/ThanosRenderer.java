package atom.marvelores.entity.client;

import atom.marvelores.MarvelOres;
import atom.marvelores.entity.custom.ThanosEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public class ThanosRenderer extends MobEntityRenderer<ThanosEntity, ThanosRenderState, ThanosModel> {
    private static final Identifier THANOS_BEAM_LOCATION = Identifier.of(MarvelOres.MOD_ID, "textures/entity/thanos/thanos_beam.png");
    private static final RenderLayer BEAM_RENDER_LAYER = RenderLayers.entityCutout(THANOS_BEAM_LOCATION);

    public ThanosRenderer(EntityRendererFactory.Context context) {
        super(context, new ThanosModel(context.getPart(ModModelLayerLocations.THANOS)), 0.45f);
    }

    @Override
    public Identifier getTexture(ThanosRenderState state) {
        return Identifier.of(MarvelOres.MOD_ID, "textures/entity/thanos/thanos.png");
    }

    private Vec3d getPosition(LivingEntity entity, double yOffset, float partialTicks) {
        double sx = MathHelper.lerp(partialTicks, entity.lastRenderX, entity.getX());
        double sy = MathHelper.lerp(partialTicks, entity.lastRenderY, entity.getY()) + yOffset;
        double sz = MathHelper.lerp(partialTicks, entity.lastRenderZ, entity.getZ());
        return new Vec3d(sx, sy, sz);
    }

    @Override
    public void render(ThanosRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera) {
        super.render(state, matrices, queue, camera);
        Vec3d targetPosition = state.attackTargetPosition;
        if (targetPosition != null) {
            float texVOff = (state.age * 0.5F) % 1.0F;
            matrices.push();
            matrices.translate(0.0F, state.standingEyeHeight, 0.0F);
            renderBeam(matrices, queue, targetPosition.subtract(state.eyePosition), state.age, texVOff, 0.282F);
            matrices.pop();
        }
    }

    public static void renderBeam(MatrixStack matrices, OrderedRenderCommandQueue queue, Vec3d beamVector, float timeInTicks, float texVOff, float radius) {
        float length = (float) (beamVector.length() + 1.0);
        beamVector = beamVector.normalize();
        float xRot = (float) Math.acos(beamVector.y);
        float yRot = ((float) Math.PI / 2F) - (float) Math.atan2(beamVector.z, beamVector.x);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yRot * (180F / (float) Math.PI)));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(xRot * (180F / (float) Math.PI)));

        float rot = timeInTicks * 0.05F * -1.5F;
        int red = 170;
        int green = 30;
        int blue = 255;

        float wnx = MathHelper.cos(rot + 2.3561945F) * radius;
        float wnz = MathHelper.sin(rot + 2.3561945F) * radius;
        float enx = MathHelper.cos(rot + ((float) Math.PI / 4F)) * radius;
        float enz = MathHelper.sin(rot + ((float) Math.PI / 4F)) * radius;
        float wsx = MathHelper.cos(rot + 3.926991F) * radius;
        float wsz = MathHelper.sin(rot + 3.926991F) * radius;
        float esx = MathHelper.cos(rot + 5.4977875F) * radius;
        float esz = MathHelper.sin(rot + 5.4977875F) * radius;

        float minV = -1.0F + texVOff;
        float maxV = minV + length * 2.5F;

        queue.submitCustom(matrices, BEAM_RENDER_LAYER, (entry, buffer) -> {
            vertex(buffer, entry, wnx, length, wnz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, entry, wnx, 0.0F, wnz, red, green, blue, 0.4999F, minV);
            vertex(buffer, entry, enx, 0.0F, enz, red, green, blue, 0.0F, minV);
            vertex(buffer, entry, enx, length, enz, red, green, blue, 0.0F, maxV);

            vertex(buffer, entry, enx, length, enz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, entry, enx, 0.0F, enz, red, green, blue, 0.4999F, minV);
            vertex(buffer, entry, esx, 0.0F, esz, red, green, blue, 0.0F, minV);
            vertex(buffer, entry, esx, length, esz, red, green, blue, 0.0F, maxV);

            vertex(buffer, entry, esx, length, esz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, entry, esx, 0.0F, esz, red, green, blue, 0.0F, minV);
            vertex(buffer, entry, wsx, 0.0F, wsz, red, green, blue, 0.0F, minV);
            vertex(buffer, entry, wsx, length, wsz, red, green, blue, 0.0F, maxV);

            vertex(buffer, entry, wsx, length, wsz, red, green, blue, 0.4999F, maxV);
            vertex(buffer, entry, wsx, 0.0F, wsz, red, green, blue, 0.0F, minV);
            vertex(buffer, entry, wnx, 0.0F, wnz, red, green, blue, 0.0F, minV);
            vertex(buffer, entry, wnx, length, wnz, red, green, blue, 0.0F, maxV);

            float vBase = MathHelper.floor(timeInTicks) % 2 == 0 ? 0.5F : 0.0F;
            vertex(buffer, entry, wnx, length, wnz, red, green, blue, 0.5F, vBase + 0.5F);
            vertex(buffer, entry, enx, length, enz, red, green, blue, 1.0F, vBase + 0.5F);
            vertex(buffer, entry, esx, length, esz, red, green, blue, 1.0F, vBase);
            vertex(buffer, entry, wsx, length, wsz, red, green, blue, 0.5F, vBase);
        });
    }

    private static void vertex(VertexConsumer builder, MatrixStack.Entry entry, float x, float y, float z, int red, int green, int blue, float u, float v) {
        builder.vertex(entry, x, y, z)
                .color(red, green, blue, 255)
                .texture(u, v)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(15728880)
                .normal(entry, 0.0F, 1.0F, 0.0F);
    }

    @Override
    public ThanosRenderState createRenderState() {
        return new ThanosRenderState();
    }

    @Override
    public void updateRenderState(ThanosEntity entity, ThanosRenderState state, float tickProgress) {
        super.updateRenderState(entity, state, tickProgress);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.attack1AnimationState.copyFrom(entity.attack1AnimationState);
        state.attack2AnimationState.copyFrom(entity.attack2AnimationState);
        state.throwHelmetAnimationState.copyFrom(entity.throwHelmetAnimationState);
        state.hasHelmet = entity.hasHelmet();
        state.eyePosition = entity.getCameraPosVec(tickProgress);

        LivingEntity targetEntity = entity.getActiveAttackTarget();
        if (targetEntity != null) {
            state.attackTargetPosition = this.getPosition(targetEntity, targetEntity.getHeight() * 0.5, tickProgress);
        } else {
            state.attackTargetPosition = null;
        }
    }
}
