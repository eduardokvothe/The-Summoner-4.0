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

public class WillOTheWispModel extends EntityModel<LivingEntityRenderState> {

    private final ModelPart rootMover;
    private final ModelPart head;
    private final ModelPart lanternHalo;
    private final ModelPart segment1;
    private final ModelPart segment2;
    private final ModelPart tailTip;

    public WillOTheWispModel(ModelPart root) {
        super(root);
        this.rootMover = root.getChild("root_mover");
        this.head = this.rootMover.getChild("head");
        this.lanternHalo = this.rootMover.getChild("lantern_halo");
        this.segment1 = this.rootMover.getChild("segment_1");
        this.segment2 = this.segment1.getChild("segment_2");
        this.tailTip = this.segment2.getChild("tail_tip");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Nó mestre flutuante para levitação suave do verme de Wyrdlight
        PartDefinition mover = root.addOrReplaceChild(
                "root_mover",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 15.0F, 0.0F)
        );

        // Cabeça luminosa bulbosa + olhos abissais escuros + antenas etéreas
        PartDefinition head = mover.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, -0.5F)
        );

        head.addOrReplaceChild(
                "left_eye",
                CubeListBuilder.create()
                        .texOffs(17, 0)
                        .addBox(0.5F, -0.6F, -2.2F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "right_eye",
                CubeListBuilder.create()
                        .texOffs(17, 0)
                        .addBox(-1.5F, -0.6F, -2.2F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE),
                PartPose.ZERO
        );

        head.addOrReplaceChild(
                "left_feeler",
                CubeListBuilder.create()
                        .texOffs(22, 0)
                        .addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.1F, -1.6F, -1.5F, -0.45F, -0.25F, 0.0F)
        );

        head.addOrReplaceChild(
                "right_feeler",
                CubeListBuilder.create()
                        .texOffs(22, 0)
                        .addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.1F, -1.6F, -1.5F, -0.45F, 0.25F, 0.0F)
        );

        // Núcleo incandescente da Lanterna Etérea + auréola rotativa
        mover.addOrReplaceChild(
                "lantern_core",
                CubeListBuilder.create()
                        .texOffs(0, 9)
                        .addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 2.8F, -0.2F)
        );

        mover.addOrReplaceChild(
                "lantern_halo",
                CubeListBuilder.create()
                        .texOffs(13, 9)
                        .addBox(-2.5F, -1.0F, -2.5F, 5.0F, 2.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 2.8F, -0.2F)
        );

        // Cauda vermiforme articulada em 3 segmentos serpenteantes
        PartDefinition segment1 = mover.addOrReplaceChild(
                "segment_1",
                CubeListBuilder.create()
                        .texOffs(0, 17)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.25F, 0.0F, 0.0F)
        );

        PartDefinition segment2 = segment1.addOrReplaceChild(
                "segment_2",
                CubeListBuilder.create()
                        .texOffs(13, 17)
                        .addBox(-1.0F, 0.0F, -1.5F, 2.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.3F, 0.35F, 0.0F, 0.0F)
        );

        segment2.addOrReplaceChild(
                "tail_tip",
                CubeListBuilder.create()
                        .texOffs(24, 17)
                        .addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.5F, 0.45F, 0.0F, 0.0F)
        );

        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        float t = state.ageInTicks;

        // Levitação etérea vertical
        this.rootMover.y = 15.0F + Mth.sin(t * 0.14F) * 1.15F;

        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F) * 0.6F;
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F) * 0.5F;

        // Rotação lenta da aura de Wyrdlight ao redor do núcleo
        this.lanternHalo.yRot = t * 0.08F;

        // Ondulação serpenteante contínua do corpo de verme
        this.segment1.zRot = Mth.sin(t * 0.22F) * 0.22F;
        this.segment1.xRot = 0.25F + Mth.cos(t * 0.18F) * 0.14F;

        this.segment2.zRot = Mth.sin(t * 0.22F - 0.9F) * 0.28F;
        this.segment2.xRot = 0.35F + Mth.cos(t * 0.18F - 0.9F) * 0.18F;

        this.tailTip.zRot = Mth.sin(t * 0.22F - 1.8F) * 0.35F;
        this.tailTip.xRot = 0.45F + Mth.cos(t * 0.18F - 1.8F) * 0.22F;
    }
}
