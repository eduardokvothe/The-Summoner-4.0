package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class KappaModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart throat;
    private final ModelPart arm_l;
    private final ModelPart leg_l;
    private final ModelPart arm_r;
    private final ModelPart leg_r;

    public KappaModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.throat = this.head.getChild("throat");
        this.arm_l = root.getChild("arm_l");
        this.leg_l = root.getChild("leg_l");
        this.arm_r = root.getChild("arm_r");
        this.leg_r = root.getChild("leg_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.000F, -4.000F, -5.000F, 12.000F, 9.000F, 10.000F)
                .texOffs(44, 0).addBox(-7.000F, -6.000F, -3.000F, 14.000F, 6.000F, 11.000F)
                .texOffs(0, 19).addBox(-5.000F, -8.000F, -1.000F, 10.000F, 2.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, 1.000F, -0.300F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-5.000F, -4.000F, -6.000F, 10.000F, 6.000F, 7.000F)
                .texOffs(98, 35).addBox(-3.000F, -1.000F, -9.000F, 6.000F, 2.000F, 3.000F)
                .texOffs(34, 19).addBox(-2.000F, -1.000F, -10.000F, 4.000F, 3.000F, 1.000F)
                .texOffs(26, 37).addBox(-3.000F, 1.000F, -8.000F, 6.000F, 1.000F, 2.000F)
                .texOffs(74, 33).addBox(2.000F, -6.000F, -5.500F, 3.000F, 3.000F, 3.000F)
                .texOffs(86, 35).addBox(-5.000F, -6.000F, -5.500F, 3.000F, 3.000F, 3.000F)
                .texOffs(54, 30).addBox(-3.000F, -6.000F, -3.000F, 6.000F, 2.000F, 1.000F)
                .texOffs(42, 39).addBox(-3.000F, -6.000F, 1.000F, 6.000F, 2.000F, 1.000F)
                .texOffs(118, 13).addBox(-3.000F, -6.000F, -2.000F, 1.000F, 2.000F, 3.000F)
                .texOffs(118, 18).addBox(2.000F, -6.000F, -2.000F, 1.000F, 2.000F, 3.000F)
                .texOffs(12, 37).addBox(-2.000F, -5.000F, -2.000F, 4.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -4.000F, -5.000F, 0.300F, 0.000F, 0.000F));
        PartDefinition throat = head.addOrReplaceChild("throat", CubeListBuilder.create()
                .texOffs(28, 30).addBox(-4.000F, 0.000F, -2.000F, 8.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 1.500F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_l = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(68, 17).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 7.000F, 3.000F)
                .texOffs(68, 27).addBox(-2.500F, 6.000F, -4.500F, 5.000F, 1.000F, 5.000F),
                PartPose.offsetAndRotation(5.500F, 17.000F, -3.000F, 0.000F, 0.000F, -0.250F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(94, 13).addBox(-2.000F, -3.000F, -4.000F, 4.000F, 5.000F, 8.000F)
                .texOffs(116, 35).addBox(-1.500F, 2.000F, 0.000F, 3.000F, 2.000F, 3.000F)
                .texOffs(92, 26).addBox(-3.000F, 4.000F, -5.000F, 6.000F, 1.000F, 8.000F),
                PartPose.offsetAndRotation(6.500F, 19.000F, 4.000F, 0.000F, -0.250F, 0.000F));
        PartDefinition arm_r = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(80, 17).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 7.000F, 3.000F)
                .texOffs(54, 33).addBox(-2.500F, 6.000F, -4.500F, 5.000F, 1.000F, 5.000F),
                PartPose.offsetAndRotation(-5.500F, 17.000F, -3.000F, 0.000F, 0.000F, 0.250F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(44, 17).addBox(-2.000F, -3.000F, -4.000F, 4.000F, 5.000F, 8.000F)
                .texOffs(0, 37).addBox(-1.500F, 2.000F, 0.000F, 3.000F, 2.000F, 3.000F)
                .texOffs(0, 28).addBox(-3.000F, 4.000F, -5.000F, 6.000F, 1.000F, 8.000F),
                PartPose.offsetAndRotation(-6.500F, 19.000F, 4.000F, 0.000F, 0.250F, 0.000F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.6F);
        float breath = Mth.sin(age * 0.12F);
        throat.y += breath * 0.35F;
        if (state.isInWater) {
            float s = Mth.sin(age * 0.35F);
            body.xRot += 0.35F;
            arm_l.xRot += s * 0.9F; arm_r.xRot += s * 0.9F;
            leg_l.xRot += 0.8F - s * 0.7F; leg_r.xRot += 0.8F - s * 0.7F;
        } else {
            float jump = Math.abs(Mth.sin(state.walkAnimationPos * 0.55F)) * Math.min(1.0F, state.walkAnimationSpeed);
            body.y -= jump * 2.5F;
            body.xRot -= jump * 0.2F;
            arm_l.xRot -= jump * 0.7F; arm_r.xRot -= jump * 0.7F;
            leg_l.xRot += jump * 0.9F; leg_r.xRot += jump * 0.9F;
        }
    }
}
