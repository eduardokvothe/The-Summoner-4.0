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

public class LesserMiteModel extends EntityModel<LivingEntityRenderState> {

    private final ModelPart head;
    private final ModelPart leftAntenna;
    private final ModelPart rightAntenna;
    private final ModelPart abdomen;
    private final ModelPart legLeft1;
    private final ModelPart legLeft2;
    private final ModelPart legLeft3;
    private final ModelPart legRight1;
    private final ModelPart legRight2;
    private final ModelPart legRight3;

    public LesserMiteModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.leftAntenna = this.head.getChild("left_antenna");
        this.rightAntenna = this.head.getChild("right_antenna");
        this.abdomen = root.getChild("abdomen");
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

        // Cabeça frontal + olhos compostos âmbar + antenas
        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.0F, -1.5F, -4.0F, 4.0F, 3.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 20.5F, -2.5F)
        );

        head.addOrReplaceChild(
                "left_eye",
                CubeListBuilder.create()
                        .texOffs(12, 18)
                        .addBox(1.3F, -1.1F, -3.4F, 1.0F, 1.6F, 1.6F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "right_eye",
                CubeListBuilder.create()
                        .texOffs(12, 18)
                        .addBox(-2.3F, -1.1F, -3.4F, 1.0F, 1.6F, 1.6F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "left_antenna",
                CubeListBuilder.create()
                        .texOffs(0, 22)
                        .addBox(-0.5F, -0.5F, -3.5F, 1.0F, 1.0F, 3.5F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.1F, -1.2F, -3.5F, -0.35F, -0.25F, 0.0F)
        );

        head.addOrReplaceChild(
                "right_antenna",
                CubeListBuilder.create()
                        .texOffs(0, 22)
                        .addBox(-0.5F, -0.5F, -3.5F, 1.0F, 1.0F, 3.5F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.1F, -1.2F, -3.5F, -0.35F, 0.25F, 0.0F)
        );

        // Tórax central
        root.addOrReplaceChild(
                "thorax",
                CubeListBuilder.create()
                        .texOffs(0, 8)
                        .addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 20.5F, 0.0F)
        );

        // Abdômen segmentado
        PartDefinition abdomen = root.addOrReplaceChild(
                "abdomen",
                CubeListBuilder.create()
                        .texOffs(20, 0)
                        .addBox(-3.0F, -2.5F, 0.0F, 6.0F, 5.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 20.0F, 2.2F)
        );

        abdomen.addOrReplaceChild(
                "abdomen_tip",
                CubeListBuilder.create()
                        .texOffs(20, 13)
                        .addBox(-2.0F, -1.5F, 5.8F, 4.0F, 3.0F, 2.5F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        // 6 patas articuladas (3 de cada lado)
        CubeListBuilder leftLegCube = CubeListBuilder.create()
                .texOffs(0, 18)
                .addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE);

        CubeListBuilder rightLegCube = CubeListBuilder.create()
                .texOffs(0, 18)
                .addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE);

        root.addOrReplaceChild("leg_left_1", leftLegCube, PartPose.offsetAndRotation(2.2F, 22.0F, -1.8F, 0.0F, 0.35F, 0.42F));
        root.addOrReplaceChild("leg_left_2", leftLegCube, PartPose.offsetAndRotation(2.4F, 22.0F, 0.2F, 0.0F, 0.0F, 0.42F));
        root.addOrReplaceChild("leg_left_3", leftLegCube, PartPose.offsetAndRotation(2.2F, 22.0F, 2.2F, 0.0F, -0.35F, 0.42F));

        root.addOrReplaceChild("leg_right_1", rightLegCube, PartPose.offsetAndRotation(-2.2F, 22.0F, -1.8F, 0.0F, -0.35F, -0.42F));
        root.addOrReplaceChild("leg_right_2", rightLegCube, PartPose.offsetAndRotation(-2.4F, 22.0F, 0.2F, 0.0F, 0.0F, -0.42F));
        root.addOrReplaceChild("leg_right_3", rightLegCube, PartPose.offsetAndRotation(-2.2F, 22.0F, 2.2F, 0.0F, 0.35F, -0.42F));

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F) * 0.5F;
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F) * 0.5F;

        float idleSway = Mth.sin(state.ageInTicks * 0.15F) * 0.08F;
        this.leftAntenna.xRot = -0.35F + idleSway;
        this.rightAntenna.xRot = -0.35F - idleSway;
        this.abdomen.xRot = Mth.cos(state.ageInTicks * 0.12F) * 0.04F;

        // Marcha alternada em tripé de 6 patas
        float swingA = Mth.cos(state.walkAnimationPos * 1.4F) * 0.65F * state.walkAnimationSpeed;
        float swingB = Mth.cos(state.walkAnimationPos * 1.4F + (float) Math.PI) * 0.65F * state.walkAnimationSpeed;

        this.legLeft1.yRot = 0.35F + swingA;
        this.legRight2.yRot = swingA;
        this.legLeft3.yRot = -0.35F + swingA;

        this.legRight1.yRot = -0.35F + swingB;
        this.legLeft2.yRot = swingB;
        this.legRight3.yRot = 0.35F + swingB;
    }
}
