package atom.marvelores.entity.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;

public class ThanosModel extends EntityModel<ThanosRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath("marvelores", "thanos"), "main"
    );

    private final ModelPart thanos;
    private final ModelPart head;
    private final ModelPart helmet;

    private final KeyframeAnimation idleAnimation;
    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation attack1Animation;
    private final KeyframeAnimation attack2Animation;
    private final KeyframeAnimation throwHelmetAnimation;

    public ThanosModel(ModelPart root) {
        super(root);
        this.thanos = root.getChild("thanos");
        ModelPart body = this.thanos.getChild("body");
        this.head = body.getChild("head");
        this.helmet = this.head.getChild("helmet");

        this.idleAnimation = ThanosAnimations.IDLE.bake(root);
        this.walkAnimation = ThanosAnimations.WALK.bake(root);
        this.attack1Animation = ThanosAnimations.ATTACK_1.bake(root);
        this.attack2Animation = ThanosAnimations.ATTACK_2.bake(root);
        this.throwHelmetAnimation = ThanosAnimations.THROW_HELMET.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition thanos = partdefinition.addOrReplaceChild("thanos",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 24.0F, 0.0F)
        );

        PartDefinition body = thanos.addOrReplaceChild("body",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, -16.0F, 0.0F)
        );

        body.addOrReplaceChild("pelvis",
                CubeListBuilder.create()
                        .texOffs(0, 50).addBox(-8.0F, -4.0F, -4.0F, 16.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(49, 50).addBox(-4.0F, 1.0F, -4.5F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(49, 58).addBox(-4.0F, 1.0F, 3.5F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F)
        );

        PartDefinition torso = body.addOrReplaceChild("torso",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-9.0F, -15.0F, -5.0F, 18.0F, 15.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 26).addBox(-9.5F, -14.0F, -5.5F, 19.0F, 12.0F, 11.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -4.0F, 0.0F)
        );

        PartDefinition left_arm = torso.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(0, 66).addBox(-3.0F, -2.75F, -5.5F, 7.0F, 6.0F, 11.0F, new CubeDeformation(0.0F))
                        .texOffs(41, 66).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(12.5F, -12.0F, 0.0F)
        );

        left_arm.addOrReplaceChild("left_forearm",
                CubeListBuilder.create()
                        .texOffs(68, 66).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 9.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(95, 66).addBox(-3.5F, 2.0F, -4.0F, 7.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 10.0F, 0.0F)
        );

        PartDefinition right_arm = torso.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(0, 66).mirror().addBox(-4.0F, -2.75F, -5.5F, 7.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false)
                        .texOffs(33, 84).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-12.5F, -12.0F, 0.0F)
        );

        PartDefinition right_forearm = right_arm.addOrReplaceChild("right_forearm",
                CubeListBuilder.create()
                        .texOffs(60, 84).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 10.0F, 0.0F)
        );

        right_forearm.addOrReplaceChild("gauntlet",
                CubeListBuilder.create()
                        .texOffs(87, 84).addBox(-3.5F, -4.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(118, 84).addBox(-4.0F, 0.5F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(118, 86).addBox(-4.0F, 0.5F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(118, 88).addBox(-4.0F, 0.5F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(118, 90).addBox(-4.0F, 0.5F, 2.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(118, 92).addBox(-4.0F, -2.0F, -0.75F, 1.0F, 1.5F, 1.5F, new CubeDeformation(0.0F))
                        .texOffs(118, 95).addBox(-0.5F, -0.5F, -4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 7.0F, 0.0F)
        );

        PartDefinition head = body.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(62, 0).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -19.0F, 0.0F)
        );

        head.addOrReplaceChild("helmet",
                CubeListBuilder.create()
                        .texOffs(62, 21).addBox(-5.5F, -6.0F, -5.5F, 11.0F, 5.0F, 11.0F, new CubeDeformation(0.0F))
                        .texOffs(62, 38).addBox(4.8F, -1.0F, -4.5F, 1.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(85, 38).addBox(-5.8F, -1.0F, -4.5F, 1.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(101, 22).addBox(-5.5F, -1.0F, 3.5F, 11.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -5.0F, 0.0F)
        );

        thanos.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 102).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(29, 102).addBox(-4.0F, 1.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(29, 102).addBox(-4.0F, 10.0F, -4.0F, 8.0F, 6.25F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.5F, -16.0F, 0.0F)
        );

        thanos.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(62, 102).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(91, 102).addBox(-4.0F, 1.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(29, 102).addBox(-4.0F, 10.0F, -4.0F, 8.0F, 6.25F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-4.5F, -16.0F, 0.0F)
        );

        thanos.addOrReplaceChild("bone",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F)
        );

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(ThanosRenderState state) {
        super.setupAnim(state);

        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F);
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F);

        this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);
        this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2.0F, 2.5F);
        this.attack1Animation.apply(state.attack1AnimationState, state.ageInTicks);
        this.attack2Animation.apply(state.attack2AnimationState, state.ageInTicks);
        this.throwHelmetAnimation.apply(state.throwHelmetAnimationState, state.ageInTicks);

        helmet.visible = state.hasHelmet;
    }
}