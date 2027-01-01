package atom.marvelores.entity.client;

import atom.marvelores.entity.custom.ThanosEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class ThanosModel extends HierarchicalModel<ThanosEntity> {
    private final ModelPart root;
    private final ModelPart thanos;
    private final ModelPart head;
    private final ModelPart helmet;

    public ThanosModel(ModelPart root) {
        this.root = root;
        this.thanos = root.getChild("thanos");
        ModelPart body = this.thanos.getChild("body");
        this.head = body.getChild("head");
        this.helmet = this.head.getChild("helmet");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition thanos = partdefinition.addOrReplaceChild("thanos",
                CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = thanos.addOrReplaceChild("body",
                CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 0.0F));
        body.addOrReplaceChild("pelvis", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-8.0F, -4.0F, -4.0F, 16.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(49, 50).addBox(-4.0F, 1.0F, -4.5F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(49, 58).addBox(-4.0F, 1.0F, 3.5F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9.0F, -15.0F, -5.0F, 18.0F, 15.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(-9.5F, -14.0F, -5.5F, 19.0F, 12.0F, 11.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -4.0F, 0.0F));
        PartDefinition leftArm = torso.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 66).addBox(-3.0F, -2.75F, -5.5F, 7.0F, 6.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(41, 66).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(12.5F, -12.0F, 0.0F));
        leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(68, 66).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 9.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(95, 66).addBox(-3.5F, 2.0F, -4.0F, 7.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 10.0F, 0.0F));
        PartDefinition rightArm = torso.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 66).mirror().addBox(-4.0F, -2.75F, -5.5F, 7.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(33, 84).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-12.5F, -12.0F, 0.0F));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(60, 84).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 10.0F, 0.0F));
        rightForearm.addOrReplaceChild("gauntlet", CubeListBuilder.create()
                .texOffs(87, 84).addBox(-3.5F, -4.5F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(118, 84).addBox(-4.0F, 0.5F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 86).addBox(-4.0F, 0.5F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 88).addBox(-4.0F, 0.5F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 90).addBox(-4.0F, 0.5F, 2.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 92).addBox(-4.0F, -2.0F, -0.75F, 1.0F, 1.5F, 1.5F, new CubeDeformation(0.0F))
                .texOffs(118, 95).addBox(-0.5F, -0.5F, -4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 7.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -19.0F, 0.0F));
        head.addOrReplaceChild("helmet", CubeListBuilder.create()
                .texOffs(62, 21).addBox(-5.5F, -6.0F, -5.5F, 11.0F, 5.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(62, 38).addBox(4.8F, -1.0F, -4.5F, 1.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(85, 38).addBox(-5.8F, -1.0F, -4.5F, 1.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(101, 22).addBox(-5.5F, -1.0F, 3.5F, 11.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -5.0F, 0.0F));
        thanos.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 102).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(29, 102).addBox(-4.0F, 1.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(29, 102).addBox(-4.0F, 10.0F, -4.0F, 8.0F, 6.25F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.5F, -16.0F, 0.0F));
        thanos.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(62, 102).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(91, 102).addBox(-4.0F, 1.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(29, 102).addBox(-4.0F, 10.0F, -4.0F, 8.0F, 6.25F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-4.5F, -16.0F, 0.0F));
        thanos.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(ThanosEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);

        this.animate(entity.idleAnimationState, ThanosAnimations.IDLE, ageInTicks, 1.0F);
        this.animateWalk(ThanosAnimations.WALK, limbSwing, limbSwingAmount, 2.0F, 2.5F);
        this.animate(entity.attack1AnimationState, ThanosAnimations.ATTACK_1, ageInTicks, 1.0F);
        this.animate(entity.attack2AnimationState, ThanosAnimations.ATTACK_2, ageInTicks, 1.0F);
        this.animate(entity.throwHelmetAnimationState, ThanosAnimations.THROW_HELMET, ageInTicks, 1.0F);

        this.helmet.visible = entity.hasHelmet();
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.thanos.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
