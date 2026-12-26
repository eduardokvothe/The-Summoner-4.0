package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EnfieldModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart ear_l;
    private final ModelPart leg_fl;
    private final ModelPart leg_bl;
    private final ModelPart ear_r;
    private final ModelPart leg_fr;
    private final ModelPart leg_br;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;

    public EnfieldModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.ear_l = this.head.getChild("ear_l");
        this.leg_fl = root.getChild("leg_fl");
        this.leg_bl = root.getChild("leg_bl");
        this.ear_r = this.head.getChild("ear_r");
        this.leg_fr = root.getChild("leg_fr");
        this.leg_br = root.getChild("leg_br");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.500F, -4.000F, -8.000F, 9.000F, 9.000F, 8.000F)
                .texOffs(34, 0).addBox(-4.000F, -3.500F, 0.000F, 8.000F, 7.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 13.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-3.500F, -4.000F, -5.000F, 7.000F, 6.000F, 6.000F)
                .texOffs(66, 12).addBox(-2.000F, -1.000F, -9.000F, 4.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, -3.000F, -8.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_l = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(118, 18).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(2.300F, -4.000F, 0.000F, 0.000F, 0.000F, 0.250F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(18, 17).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 3.000F, 3.000F)
                .texOffs(82, 12).addBox(-1.000F, 3.000F, -1.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(48, 15).addBox(-2.000F, 7.000F, -4.000F, 4.000F, 1.000F, 5.000F)
                .texOffs(108, 10).addBox(-2.000F, 7.000F, -5.000F, 1.000F, 1.000F, 1.000F)
                .texOffs(108, 12).addBox(1.000F, 7.000F, -5.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(3.500F, 16.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.500F, -1.000F, -2.000F, 3.000F, 5.000F, 4.000F)
                .texOffs(94, 18).addBox(-1.000F, 4.000F, 0.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(66, 19).addBox(-1.500F, 8.000F, -2.000F, 3.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(3.000F, 15.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_r = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(30, 22).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-2.300F, -4.000F, 0.000F, 0.000F, 0.000F, -0.250F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(82, 18).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 3.000F, 3.000F)
                .texOffs(102, 18).addBox(-1.000F, 3.000F, -1.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(0, 17).addBox(-2.000F, 7.000F, -4.000F, 4.000F, 1.000F, 5.000F)
                .texOffs(108, 14).addBox(-2.000F, 7.000F, -5.000F, 1.000F, 1.000F, 1.000F)
                .texOffs(108, 16).addBox(1.000F, 7.000F, -5.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-3.500F, 16.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(112, 9).addBox(-1.500F, -1.000F, -2.000F, 3.000F, 5.000F, 4.000F)
                .texOffs(110, 18).addBox(-1.000F, 4.000F, 0.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(48, 21).addBox(-1.500F, 8.000F, -2.000F, 3.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(-3.000F, 15.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(92, 10).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 8.000F, -0.300F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, -0.150F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(34, 15).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.100F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.7F);
        trot(state, 0.9F, 1.1F);
        tail1.yRot += Mth.sin(age * 0.12F) * 0.25F;
        tail2.yRot += Mth.sin(age * 0.12F - 1.0F) * 0.25F;
    }

    private void trot(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.xRot += a; leg_br.xRot += a;
        leg_fr.xRot -= a; leg_bl.xRot -= a;
    }
}
