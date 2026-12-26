package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class CanidModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart ear_l;
    private final ModelPart ear_r;
    private final ModelPart leg_fl;
    private final ModelPart leg_fr;
    private final ModelPart leg_bl;
    private final ModelPart leg_br;
    private final ModelPart tail1;
    private final ModelPart tail2;

    public CanidModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.ear_l = this.head.getChild("ear_l");
        this.ear_r = this.head.getChild("ear_r");
        this.leg_fl = root.getChild("leg_fl");
        this.leg_fr = root.getChild("leg_fr");
        this.leg_bl = root.getChild("leg_bl");
        this.leg_br = root.getChild("leg_br");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.000F, -5.000F, -9.000F, 10.000F, 10.000F, 10.000F)
                .texOffs(40, 0).addBox(-4.000F, -4.000F, 1.000F, 8.000F, 8.000F, 8.000F)
                .texOffs(72, 14).addBox(-3.000F, -6.000F, -8.000F, 6.000F, 1.000F, 9.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-4.000F, -5.000F, -5.000F, 8.000F, 8.000F, 6.000F)
                .texOffs(16, 20).addBox(-2.500F, -1.000F, -10.000F, 5.000F, 2.000F, 5.000F)
                .texOffs(16, 27).addBox(-1.500F, -1.500F, -10.500F, 3.000F, 1.000F, 1.000F)
                .texOffs(124, 0).addBox(1.200F, 1.000F, -9.500F, 1.000F, 2.000F, 1.000F)
                .texOffs(124, 3).addBox(1.200F, 1.000F, -7.500F, 1.000F, 2.000F, 1.000F)
                .texOffs(124, 6).addBox(-2.200F, 1.000F, -9.500F, 1.000F, 2.000F, 1.000F)
                .texOffs(36, 20).addBox(-2.200F, 1.000F, -7.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -4.000F, -9.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(102, 20).addBox(-2.000F, 0.000F, -5.500F, 4.000F, 1.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 2.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_l = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(36, 25).addBox(-1.000F, -4.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(2.800F, -5.000F, -1.000F, -0.150F, 0.000F, 0.300F));
        PartDefinition ear_r = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(44, 25).addBox(-1.000F, -4.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(-2.800F, -5.000F, -1.000F, -0.150F, 0.000F, -0.300F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 7.000F, 3.000F)
                .texOffs(58, 16).addBox(-1.500F, 7.000F, -2.500F, 3.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(3.800F, 15.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 7.000F, 3.000F)
                .texOffs(58, 22).addBox(-1.500F, 7.000F, -2.500F, 3.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(-3.800F, 15.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(102, 10).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 7.000F, 3.000F)
                .texOffs(72, 24).addBox(-1.500F, 7.000F, -2.500F, 3.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(3.800F, 15.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(114, 10).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 7.000F, 3.000F)
                .texOffs(86, 24).addBox(-1.500F, 7.000F, -2.500F, 3.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(-3.800F, 15.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(40, 16).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 9.000F, -0.350F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.100F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.7F);
        trot(state, 0.8F, 1.1F);
        jaw.xRot += 0.1F + Mth.sin(age * 0.2F) * 0.08F;
        tail1.yRot += Mth.sin(age * 0.15F) * 0.3F;
        tail2.yRot += Mth.sin(age * 0.15F - 1.0F) * 0.3F;
    }

    private void trot(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.xRot += a; leg_br.xRot += a;
        leg_fr.xRot -= a; leg_bl.xRot -= a;
    }
}
