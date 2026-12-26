package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BakuModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart trunk1;
    private final ModelPart trunk2;
    private final ModelPart trunk3;
    private final ModelPart ear_l;
    private final ModelPart leg_fl;
    private final ModelPart leg_bl;
    private final ModelPart ear_r;
    private final ModelPart leg_fr;
    private final ModelPart leg_br;
    private final ModelPart tail;

    public BakuModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.trunk1 = this.head.getChild("trunk1");
        this.trunk2 = this.trunk1.getChild("trunk2");
        this.trunk3 = this.trunk2.getChild("trunk3");
        this.ear_l = this.head.getChild("ear_l");
        this.leg_fl = root.getChild("leg_fl");
        this.leg_bl = root.getChild("leg_bl");
        this.ear_r = this.head.getChild("ear_r");
        this.leg_fr = root.getChild("leg_fr");
        this.leg_br = root.getChild("leg_br");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.000F, -5.000F, -8.000F, 12.000F, 10.000F, 15.000F)
                .texOffs(54, 22).addBox(-5.000F, -6.000F, -5.000F, 10.000F, 1.000F, 9.000F),
                PartPose.offsetAndRotation(0.000F, 14.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-4.500F, -4.000F, -6.000F, 9.000F, 8.000F, 7.000F)
                .texOffs(122, 0).addBox(2.000F, 2.000F, -7.000F, 1.000F, 4.000F, 1.000F)
                .texOffs(122, 5).addBox(2.000F, 5.000F, -9.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(110, 22).addBox(2.000F, 4.000F, -10.000F, 1.000F, 2.000F, 1.000F)
                .texOffs(82, 15).addBox(-3.000F, 2.000F, -7.000F, 1.000F, 4.000F, 1.000F)
                .texOffs(104, 22).addBox(-3.000F, 5.000F, -9.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(114, 22).addBox(-3.000F, 4.000F, -10.000F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -1.500F, -8.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition trunk1 = head.addOrReplaceChild("trunk1", CubeListBuilder.create()
                .texOffs(54, 15).addBox(-2.000F, -1.500F, -3.000F, 4.000F, 4.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, -6.000F, -0.350F, 0.000F, 0.000F));
        PartDefinition trunk2 = trunk1.addOrReplaceChild("trunk2", CubeListBuilder.create()
                .texOffs(68, 15).addBox(-1.500F, -1.500F, -4.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 1.000F, -3.000F, 0.550F, 0.000F, 0.000F));
        PartDefinition trunk3 = trunk2.addOrReplaceChild("trunk3", CubeListBuilder.create()
                .texOffs(92, 22).addBox(-1.000F, -1.000F, -4.000F, 2.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.200F, -4.000F, 0.650F, 0.000F, 0.000F));
        PartDefinition ear_l = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(118, 8).addBox(0.000F, -1.000F, -0.500F, 4.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(4.000F, -3.000F, -1.000F, 0.000F, 0.000F, 0.500F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F),
                PartPose.offsetAndRotation(3.800F, 17.000F, -4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F),
                PartPose.offsetAndRotation(3.800F, 17.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_r = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(118, 14).addBox(-4.000F, -1.000F, -0.500F, 4.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(-4.000F, -3.000F, -1.000F, 0.000F, 0.000F, -0.500F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(86, 11).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F),
                PartPose.offsetAndRotation(-3.800F, 17.000F, -4.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(102, 11).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F),
                PartPose.offsetAndRotation(-3.800F, 17.000F, 5.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.500F, 0.000F, 0.000F, 1.000F, 7.000F, 1.000F)
                .texOffs(118, 20).addBox(-1.000F, 6.000F, -0.500F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -3.000F, 7.000F, 0.500F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.6F);
        trot(state, 0.7F, 1.0F);
        float sway = Mth.sin(age * 0.08F);
        trunk1.zRot += sway * 0.08F;
        trunk2.xRot += sway * 0.12F;
        trunk3.xRot += Mth.sin(age * 0.11F) * 0.25F;
        float flap = Math.max(0.0F, Mth.sin(age * 0.09F) - 0.7F);
        ear_l.zRot -= flap; ear_r.zRot += flap;
        tail.zRot += Mth.sin(age * 0.2F) * 0.25F;
    }

    private void trot(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.xRot += a; leg_br.xRot += a;
        leg_fr.xRot -= a; leg_bl.xRot -= a;
    }
}
