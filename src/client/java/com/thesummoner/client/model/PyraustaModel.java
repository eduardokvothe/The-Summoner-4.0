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

public class PyraustaModel extends EntityModel<LivingEntityRenderState> {

    private final ModelPart head;
    private final ModelPart leftAntenna;
    private final ModelPart rightAntenna;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart backLeftLeg;
    private final ModelPart backRightLeg;
    private final ModelPart tailBase;
    private final ModelPart tailTip;

    public PyraustaModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.leftAntenna = this.head.getChild("left_antenna");
        this.rightAntenna = this.head.getChild("right_antenna");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
        this.frontLeftLeg = root.getChild("front_left_leg");
        this.frontRightLeg = root.getChild("front_right_leg");
        this.backLeftLeg = root.getChild("back_left_leg");
        this.backRightLeg = root.getChild("back_right_leg");
        this.tailBase = root.getChild("tail_base");
        this.tailTip = this.tailBase.getChild("tail_tip");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Cabeça de lagarto esmeralda + focinho + olhos térmicos laranja + antenas sensoriais
        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.0F, -1.5F, -4.0F, 4.0F, 3.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 18.2F, -2.2F)
        );

        head.addOrReplaceChild(
                "snout",
                CubeListBuilder.create()
                        .texOffs(16, 0)
                        .addBox(-1.5F, -0.8F, -2.0F, 3.0F, 2.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.3F, -3.8F)
        );

        head.addOrReplaceChild(
                "left_eye",
                CubeListBuilder.create()
                        .texOffs(27, 0)
                        .addBox(1.4F, -0.9F, -3.3F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "right_eye",
                CubeListBuilder.create()
                        .texOffs(27, 0)
                        .addBox(-2.4F, -0.9F, -3.3F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        PartDefinition leftAntenna = head.addOrReplaceChild(
                "left_antenna",
                CubeListBuilder.create()
                        .texOffs(34, 0)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.2F, -1.3F, -1.8F, 0.62F, 0.32F, 0.0F)
        );

        leftAntenna.addOrReplaceChild(
                "left_antenna_tip",
                CubeListBuilder.create()
                        .texOffs(47, 0)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, 4.8F)
        );

        PartDefinition rightAntenna = head.addOrReplaceChild(
                "right_antenna",
                CubeListBuilder.create()
                        .texOffs(34, 0)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.2F, -1.3F, -1.8F, 0.62F, -0.32F, 0.0F)
        );

        rightAntenna.addOrReplaceChild(
                "right_antenna_tip",
                CubeListBuilder.create()
                        .texOffs(47, 0)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, 4.8F)
        );

        // Corpo reptiliano esmeralda + crista dorsal ciano
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 8)
                        .addBox(-2.0F, -1.5F, -3.5F, 4.0F, 3.0F, 7.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 19.5F, 0.8F)
        );

        body.addOrReplaceChild(
                "dorsal_crest",
                CubeListBuilder.create()
                        .texOffs(23, 8)
                        .addBox(-0.5F, -1.0F, -3.0F, 1.0F, 1.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -1.8F, 0.0F)
        );

        // Asas de lagarto alado
        root.addOrReplaceChild(
                "left_wing",
                CubeListBuilder.create()
                        .texOffs(38, 8)
                        .addBox(0.0F, -0.5F, -1.5F, 7.0F, 1.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.9F, 18.2F, -0.5F, 0.0F, -0.15F, -0.25F)
        );

        root.addOrReplaceChild(
                "right_wing",
                CubeListBuilder.create()
                        .texOffs(38, 8)
                        .addBox(-7.0F, -0.5F, -1.5F, 7.0F, 1.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.9F, 18.2F, -0.5F, 0.0F, 0.15F, 0.25F)
        );

        // 4 patas reptilianas
        CubeListBuilder legCube = CubeListBuilder.create()
                .texOffs(0, 20)
                .addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F, CubeDeformation.NONE);

        root.addOrReplaceChild("front_left_leg", legCube, PartPose.offset(1.8F, 20.0F, -1.6F));
        root.addOrReplaceChild("front_right_leg", legCube, PartPose.offset(-1.8F, 20.0F, -1.6F));
        root.addOrReplaceChild("back_left_leg", legCube, PartPose.offset(1.8F, 20.0F, 3.0F));
        root.addOrReplaceChild("back_right_leg", legCube, PartPose.offset(-1.8F, 20.0F, 3.0F));

        // Cauda articulada com ponta ígnea
        PartDefinition tailBase = root.addOrReplaceChild(
                "tail_base",
                CubeListBuilder.create()
                        .texOffs(8, 20)
                        .addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 19.6F, 4.1F, -0.18F, 0.0F, 0.0F)
        );

        tailBase.addOrReplaceChild(
                "tail_tip",
                CubeListBuilder.create()
                        .texOffs(21, 20)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.8F, 0.14F, 0.0F, 0.0F)
        );

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F) * 0.6F;
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F) * 0.6F;

        // Vibração sensorial das antenas (Visão Térmica)
        float sense = Mth.sin(state.ageInTicks * 0.24F) * 0.12F;
        this.leftAntenna.xRot = 0.62F + sense;
        this.rightAntenna.xRot = 0.62F - sense;

        // Asas batem forte no ar e ficam semi-recolhidas ao caminhar no chão
        if (!state.isOnGround) {
            float flap = Mth.sin(state.ageInTicks * 0.95F) * 0.65F;
            this.leftWing.zRot = flap;
            this.rightWing.zRot = -flap;
            this.frontLeftLeg.xRot = 0.75F;
            this.frontRightLeg.xRot = 0.75F;
            this.backLeftLeg.xRot = 0.85F;
            this.backRightLeg.xRot = 0.85F;
        } else {
            float idleWing = Mth.sin(state.ageInTicks * 0.14F) * 0.08F;
            this.leftWing.zRot = -0.32F + idleWing;
            this.rightWing.zRot = 0.32F - idleWing;

            float walkSwing = Mth.cos(state.walkAnimationPos * 1.1F) * 0.85F * state.walkAnimationSpeed;
            this.frontLeftLeg.xRot = walkSwing;
            this.backRightLeg.xRot = walkSwing;
            this.frontRightLeg.xRot = -walkSwing;
            this.backLeftLeg.xRot = -walkSwing;
        }

        // Ondulação sinusoidal da cauda de lagarto
        float tailYaw = Mth.sin(state.ageInTicks * 0.16F) * 0.18F;
        this.tailBase.yRot = tailYaw;
        this.tailTip.yRot = Mth.sin(state.ageInTicks * 0.16F - 0.8F) * 0.25F;
    }
}
