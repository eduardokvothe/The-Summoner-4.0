package com.thesummoner.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class ScarabMiteModel extends EntityModel<LivingEntityRenderState> {

    private final ModelPart head;
    private final ModelPart leftMandible;
    private final ModelPart rightMandible;
    private final ModelPart leftElytron;
    private final ModelPart rightElytron;
    private final ModelPart abdomen;
    private final ModelPart stinger;
    private final ModelPart legLeft1;
    private final ModelPart legLeft2;
    private final ModelPart legLeft3;
    private final ModelPart legRight1;
    private final ModelPart legRight2;
    private final ModelPart legRight3;

    public ScarabMiteModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.leftMandible = this.head.getChild("left_mandible");
        this.rightMandible = this.head.getChild("right_mandible");
        this.leftElytron = root.getChild("left_elytron");
        this.rightElytron = root.getChild("right_elytron");
        this.abdomen = root.getChild("abdomen");
        this.stinger = this.abdomen.getChild("stinger");
        this.legLeft1 = root.getChild("leg_left_1");
        this.legLeft2 = root.getChild("leg_left_2");
        this.legLeft3 = root.getChild("leg_left_3");
        this.legRight1 = root.getChild("leg_right_1");
        this.legRight2 = root.getChild("leg_right_2");
        this.legRight3 = root.getChild("leg_right_3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Cabeça blindada + chifre dourado de escaravelho + olhos compostos + mandíbulas
        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 20.3F, -2.8F)
        );

        PartDefinition hornBase = head.addOrReplaceChild(
                "horn_base",
                CubeListBuilder.create()
                        .texOffs(14, 0)
                        .addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -1.3F, -1.5F, -0.35F, 0.0F, 0.0F)
        );

        hornBase.addOrReplaceChild(
                "horn_tip",
                CubeListBuilder.create()
                        .texOffs(24, 0)
                        .addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -0.6F, -2.4F)
        );

        head.addOrReplaceChild(
                "left_eye",
                CubeListBuilder.create()
                        .texOffs(12, 17)
                        .addBox(1.5F, -0.8F, -2.6F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "right_eye",
                CubeListBuilder.create()
                        .texOffs(12, 17)
                        .addBox(-2.5F, -0.8F, -2.6F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "left_mandible",
                CubeListBuilder.create()
                        .texOffs(18, 17)
                        .addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.1F, 0.9F, -2.7F, 0.0F, 0.22F, 0.0F)
        );

        head.addOrReplaceChild(
                "right_mandible",
                CubeListBuilder.create()
                        .texOffs(18, 17)
                        .addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.1F, 0.9F, -2.7F, 0.0F, -0.22F, 0.0F)
        );

        // Protórax metálico azul royal
        root.addOrReplaceChild(
                "thorax",
                CubeListBuilder.create()
                        .texOffs(0, 7)
                        .addBox(-3.0F, -1.5F, -2.0F, 6.0F, 3.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 20.2F, -0.8F)
        );

        // Abdômen interno luminoso + ferrão paralisante
        PartDefinition abdomen = root.addOrReplaceChild(
                "abdomen",
                CubeListBuilder.create()
                        .texOffs(38, 7)
                        .addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 20.4F, 1.0F)
        );

        abdomen.addOrReplaceChild(
                "stinger",
                CubeListBuilder.create()
                        .texOffs(0, 17)
                        .addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 0.1F, 4.8F, -0.15F, 0.0F, 0.0F)
        );

        // Élitros articulados (abrem ao planar no ar)
        root.addOrReplaceChild(
                "left_elytron",
                CubeListBuilder.create()
                        .texOffs(20, 7)
                        .addBox(0.0F, -0.5F, 0.0F, 3.0F, 3.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offset(0.05F, 18.4F, 0.9F)
        );

        root.addOrReplaceChild(
                "right_elytron",
                CubeListBuilder.create()
                        .texOffs(20, 7)
                        .addBox(-3.0F, -0.5F, 0.0F, 3.0F, 3.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offset(-0.05F, 18.4F, 0.9F)
        );

        // 6 patas articuladas de besouro
        CubeListBuilder leftLeg = CubeListBuilder.create()
                .texOffs(26, 17)
                .addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE);

        CubeListBuilder rightLeg = CubeListBuilder.create()
                .texOffs(26, 17)
                .addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE);

        root.addOrReplaceChild("leg_left_1", leftLeg, PartPose.offsetAndRotation(2.5F, 21.8F, -2.0F, 0.0F, 0.38F, 0.50F));
        root.addOrReplaceChild("leg_left_2", leftLeg, PartPose.offsetAndRotation(2.7F, 21.8F, 0.4F, 0.0F, 0.0F, 0.50F));
        root.addOrReplaceChild("leg_left_3", leftLeg, PartPose.offsetAndRotation(2.5F, 21.8F, 2.8F, 0.0F, -0.38F, 0.50F));

        root.addOrReplaceChild("leg_right_1", rightLeg, PartPose.offsetAndRotation(-2.5F, 21.8F, -2.0F, 0.0F, -0.38F, -0.50F));
        root.addOrReplaceChild("leg_right_2", rightLeg, PartPose.offsetAndRotation(-2.7F, 21.8F, 0.4F, 0.0F, 0.0F, -0.50F));
        root.addOrReplaceChild("leg_right_3", rightLeg, PartPose.offsetAndRotation(-2.5F, 21.8F, 2.8F, 0.0F, 0.38F, -0.50F));

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F) * 0.5F;
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F) * 0.5F;

        float pinch = Mth.sin(state.ageInTicks * 0.25F) * 0.14F;
        this.leftMandible.yRot = 0.22F + pinch;
        this.rightMandible.yRot = -0.22F - pinch;

        // Pulso do ferrão paralisante
        this.stinger.xRot = -0.15F + Mth.sin(state.ageInTicks * 0.2F) * 0.12F;

        // Abertura dos élitros quando o escaravelho plana no ar
        float glideFactor = state.isOnGround ? 0.0F : 1.0F;
        float flutter = state.isOnGround ? 0.0F : Mth.sin(state.ageInTicks * 1.1F) * 0.08F;
        this.leftElytron.zRot = -0.55F * glideFactor - flutter;
        this.leftElytron.yRot = 0.28F * glideFactor;
        this.rightElytron.zRot = 0.55F * glideFactor + flutter;
        this.rightElytron.yRot = -0.28F * glideFactor;

        // Marcha alternada em tripé de 6 patas
        float swingA = Mth.cos(state.walkAnimationPos * 1.5F) * 0.65F * state.walkAnimationSpeed;
        float swingB = Mth.cos(state.walkAnimationPos * 1.5F + (float) Math.PI) * 0.65F * state.walkAnimationSpeed;

        this.legLeft1.yRot = 0.38F + swingA;
        this.legRight2.yRot = swingA;
        this.legLeft3.yRot = -0.38F + swingA;

        this.legRight1.yRot = -0.38F + swingB;
        this.legLeft2.yRot = swingB;
        this.legRight3.yRot = 0.38F + swingB;
    }
}
