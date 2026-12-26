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

public class DamselModel extends EntityModel<LivingEntityRenderState> {

    private final ModelPart head;
    private final ModelPart leftJaw;
    private final ModelPart rightJaw;
    private final ModelPart forewingLeft;
    private final ModelPart forewingRight;
    private final ModelPart hindwingLeft;
    private final ModelPart hindwingRight;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;

    public DamselModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.leftJaw = this.head.getChild("left_jaw");
        this.rightJaw = this.head.getChild("right_jaw");
        this.forewingLeft = root.getChild("forewing_left");
        this.forewingRight = root.getChild("forewing_right");
        this.hindwingLeft = root.getChild("hindwing_left");
        this.hindwingRight = root.getChild("hindwing_right");
        this.tail1 = root.getChild("tail_1");
        this.tail2 = this.tail1.getChild("tail_2");
        this.tail3 = this.tail2.getChild("tail_3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Cabeça larga de libélula com grandes olhos compostos e mandíbulas cortantes
        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.0F, -1.5F, -3.0F, 4.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 17.2F, -3.5F)
        );

        head.addOrReplaceChild(
                "left_eye",
                CubeListBuilder.create()
                        .texOffs(14, 0)
                        .addBox(1.4F, -1.6F, -3.1F, 2.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "right_eye",
                CubeListBuilder.create()
                        .texOffs(14, 0)
                        .addBox(-3.4F, -1.6F, -3.1F, 2.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "left_jaw",
                CubeListBuilder.create()
                        .texOffs(25, 0)
                        .addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.0F, 1.2F, -1.8F, -0.25F, 0.0F, 0.25F)
        );

        head.addOrReplaceChild(
                "right_jaw",
                CubeListBuilder.create()
                        .texOffs(25, 0)
                        .addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.0F, 1.2F, -1.8F, -0.25F, 0.0F, -0.25F)
        );

        // Tórax iridescente turquesa e púrpura + patas dobradas
        PartDefinition thorax = root.addOrReplaceChild(
                "thorax",
                CubeListBuilder.create()
                        .texOffs(0, 7)
                        .addBox(-2.0F, -2.0F, -2.5F, 4.0F, 4.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 17.5F, -1.0F)
        );

        thorax.addOrReplaceChild(
                "tucked_legs",
                CubeListBuilder.create()
                        .texOffs(38, 17)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 1.8F, -0.4F, 0.25F, 0.0F, 0.0F)
        );

        // 4 asas longas membranosas de libélula
        root.addOrReplaceChild(
                "forewing_left",
                CubeListBuilder.create()
                        .texOffs(20, 7)
                        .addBox(0.0F, -0.5F, -1.0F, 9.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.8F, 15.8F, -1.8F, 0.0F, 0.12F, -0.08F)
        );

        root.addOrReplaceChild(
                "forewing_right",
                CubeListBuilder.create()
                        .texOffs(20, 7)
                        .addBox(-9.0F, -0.5F, -1.0F, 9.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.8F, 15.8F, -1.8F, 0.0F, -0.12F, 0.08F)
        );

        root.addOrReplaceChild(
                "hindwing_left",
                CubeListBuilder.create()
                        .texOffs(20, 11)
                        .addBox(0.0F, -0.5F, -1.0F, 8.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.8F, 16.1F, 0.5F, 0.0F, -0.14F, 0.06F)
        );

        root.addOrReplaceChild(
                "hindwing_right",
                CubeListBuilder.create()
                        .texOffs(20, 11)
                        .addBox(-8.0F, -0.5F, -1.0F, 8.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.8F, 16.1F, 0.5F, 0.0F, 0.14F, -0.06F)
        );

        // Abdômen longo articulado em 3 segmentos
        PartDefinition tail1 = root.addOrReplaceChild(
                "tail_1",
                CubeListBuilder.create()
                        .texOffs(0, 17)
                        .addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 17.6F, 1.5F)
        );

        PartDefinition tail2 = tail1.addOrReplaceChild(
                "tail_2",
                CubeListBuilder.create()
                        .texOffs(13, 17)
                        .addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, 3.8F)
        );

        tail2.addOrReplaceChild(
                "tail_3",
                CubeListBuilder.create()
                        .texOffs(26, 17)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, 3.8F)
        );

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F) * 0.65F;
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F) * 0.65F;

        // Mandíbulas cortantes
        float jawSnap = Mth.sin(state.ageInTicks * 0.35F) * 0.18F;
        this.leftJaw.zRot = 0.25F - jawSnap;
        this.rightJaw.zRot = -0.25F + jawSnap;

        // Batimento rápido das 4 asas em contrafase (típico de libélula)
        float foreBeat = Mth.sin(state.ageInTicks * 1.45F) * 0.52F;
        float hindBeat = Mth.sin(state.ageInTicks * 1.45F + 1.2F) * 0.48F;

        this.forewingLeft.zRot = -0.08F + foreBeat;
        this.forewingRight.zRot = 0.08F - foreBeat;
        this.hindwingLeft.zRot = 0.06F + hindBeat;
        this.hindwingRight.zRot = -0.06F - hindBeat;

        // Ondulação elegante da cauda segmentada
        float wave = Mth.sin(state.ageInTicks * 0.18F) * 0.09F;
        this.tail1.xRot = -0.06F + wave;
        this.tail2.xRot = -0.05F + Mth.sin(state.ageInTicks * 0.18F - 0.7F) * 0.11F;
        this.tail3.xRot = -0.04F + Mth.sin(state.ageInTicks * 0.18F - 1.4F) * 0.13F;
    }
}
