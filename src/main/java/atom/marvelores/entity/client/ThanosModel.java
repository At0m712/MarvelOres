package atom.marvelores.entity.client;

import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.util.Identifier;

public class ThanosModel extends EntityModel<ThanosRenderState> {

    public static final EntityModelLayer LAYER_LOCATION = new EntityModelLayer(
            Identifier.of("marvelores", "thanos"), "main"
    );

    private final ModelPart thanos;
    private final ModelPart head;
    private final ModelPart helmet;

    private final Animation idleAnimation;
    private final Animation walkAnimation;
    private final Animation attack1Animation;
    private final Animation attack2Animation;
    private final Animation throwHelmetAnimation;

    public ThanosModel(ModelPart root) {
        super(root);
        this.thanos = root.getChild("thanos");
        ModelPart body = this.thanos.getChild("body");
        this.head = body.getChild("head");
        this.helmet = this.head.getChild("helmet");

        this.idleAnimation = ThanosAnimations.IDLE.createAnimation(root);
        this.walkAnimation = ThanosAnimations.WALK.createAnimation(root);
        this.attack1Animation = ThanosAnimations.ATTACK_1.createAnimation(root);
        this.attack2Animation = ThanosAnimations.ATTACK_2.createAnimation(root);
        this.throwHelmetAnimation = ThanosAnimations.THROW_HELMET.createAnimation(root);
    }

    public static TexturedModelData createBodyLayer() {
        ModelData ModelData = new ModelData();
        ModelPartData ModelPartData = ModelData.getRoot();

        ModelPartData thanos = ModelPartData.addChild("thanos",
                ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 24.0F, 0.0F)
        );

        ModelPartData body = thanos.addChild("body",
                ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, -16.0F, 0.0F)
        );

        body.addChild("pelvis",
                ModelPartBuilder.create()
                        .uv(0, 50).cuboid(-8.0F, -4.0F, -4.0F, 16.0F, 5.0F, 8.0F, new Dilation(0.0F))
                        .uv(49, 50).cuboid(-4.0F, 1.0F, -4.5F, 8.0F, 6.0F, 1.0F, new Dilation(0.0F))
                        .uv(49, 58).cuboid(-4.0F, 1.0F, 3.5F, 8.0F, 6.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, 0.0F, 0.0F)
        );

        ModelPartData torso = body.addChild("torso",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-9.0F, -15.0F, -5.0F, 18.0F, 15.0F, 10.0F, new Dilation(0.0F))
                        .uv(0, 26).cuboid(-9.5F, -14.0F, -5.5F, 19.0F, 12.0F, 11.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, -4.0F, 0.0F)
        );

        ModelPartData left_arm = torso.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(0, 66).cuboid(-3.0F, -2.75F, -5.5F, 7.0F, 6.0F, 11.0F, new Dilation(0.0F))
                        .uv(41, 66).cuboid(-3.0F, 0.0F, -3.5F, 6.0F, 10.0F, 7.0F, new Dilation(0.0F)),
                ModelTransform.origin(12.5F, -12.0F, 0.0F)
        );

        left_arm.addChild("left_forearm",
                ModelPartBuilder.create()
                        .uv(68, 66).cuboid(-3.0F, 0.0F, -3.5F, 6.0F, 9.0F, 7.0F, new Dilation(0.0F))
                        .uv(95, 66).cuboid(-3.5F, 2.0F, -4.0F, 7.0F, 6.0F, 8.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, 10.0F, 0.0F)
        );

        ModelPartData right_arm = torso.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(0, 66).mirrored().cuboid(-4.0F, -2.75F, -5.5F, 7.0F, 6.0F, 11.0F, new Dilation(0.0F)).mirrored(false)
                        .uv(33, 84).cuboid(-3.0F, 0.0F, -3.5F, 6.0F, 10.0F, 7.0F, new Dilation(0.0F)),
                ModelTransform.origin(-12.5F, -12.0F, 0.0F)
        );

        ModelPartData right_forearm = right_arm.addChild("right_forearm",
                ModelPartBuilder.create()
                        .uv(60, 84).cuboid(-3.0F, 0.0F, -3.5F, 6.0F, 9.0F, 7.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, 10.0F, 0.0F)
        );

        right_forearm.addChild("gauntlet",
                ModelPartBuilder.create()
                        .uv(87, 84).cuboid(-3.5F, -4.5F, -4.0F, 7.0F, 8.0F, 8.0F, new Dilation(0.0F))
                        .uv(118, 84).cuboid(-4.0F, 0.5F, -3.2F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                        .uv(118, 86).cuboid(-4.0F, 0.5F, -1.4F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                        .uv(118, 88).cuboid(-4.0F, 0.5F, 0.4F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                        .uv(118, 90).cuboid(-4.0F, 0.5F, 2.2F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                        .uv(118, 92).cuboid(-4.0F, -2.0F, -0.75F, 1.0F, 1.5F, 1.5F, new Dilation(0.0F))
                        .uv(118, 95).cuboid(-0.5F, -0.5F, -4.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, 7.0F, 0.0F)
        );

        ModelPartData head = body.addChild("head",
                ModelPartBuilder.create()
                        .uv(62, 0).cuboid(-5.0F, -10.0F, -5.0F, 10.0F, 10.0F, 10.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, -19.0F, 0.0F)
        );

        head.addChild("helmet",
                ModelPartBuilder.create()
                        .uv(62, 21).cuboid(-5.5F, -6.0F, -5.5F, 11.0F, 5.0F, 11.0F, new Dilation(0.0F))
                        .uv(62, 38).cuboid(4.8F, -1.0F, -4.5F, 1.0F, 6.0F, 9.0F, new Dilation(0.0F))
                        .uv(85, 38).cuboid(-5.8F, -1.0F, -4.5F, 1.0F, 6.0F, 9.0F, new Dilation(0.0F))
                        .uv(101, 22).cuboid(-5.5F, -1.0F, 3.5F, 11.0F, 6.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.0F, -5.0F, 0.0F)
        );

        thanos.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(0, 102).cuboid(-3.5F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new Dilation(0.0F))
                        .uv(29, 102).cuboid(-4.0F, 1.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F))
                        .uv(29, 102).cuboid(-4.0F, 10.0F, -4.0F, 8.0F, 6.25F, 8.0F, new Dilation(0.0F)),
                ModelTransform.origin(4.5F, -16.0F, 0.0F)
        );

        thanos.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(62, 102).cuboid(-3.5F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new Dilation(0.0F))
                        .uv(91, 102).cuboid(-4.0F, 1.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F))
                        .uv(29, 102).cuboid(-4.0F, 10.0F, -4.0F, 8.0F, 6.25F, 8.0F, new Dilation(0.0F)),
                ModelTransform.origin(-4.5F, -16.0F, 0.0F)
        );

        thanos.addChild("bone",
                ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F)
        );

        return TexturedModelData.of(ModelData, 128, 128);
    }

    @Override
    public void setAngles(ThanosRenderState state) {
        super.setAngles(state);

        this.head.yaw = state.relativeHeadYaw * ((float) Math.PI / 180.0F);
        this.head.pitch = state.pitch * ((float) Math.PI / 180.0F);

        this.idleAnimation.apply(state.idleAnimationState, state.age);
        this.walkAnimation.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude, 2.0F, 2.5F);
        this.attack1Animation.apply(state.attack1AnimationState, state.age);
        this.attack2Animation.apply(state.attack2AnimationState, state.age);
        this.throwHelmetAnimation.apply(state.throwHelmetAnimationState, state.age);

        helmet.visible = state.hasHelmet;
    }
}