package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class PyraustaModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart antenna_l;
    private final ModelPart antenna_r;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart stinger;
    private final ModelPart leg_fl;
    private final ModelPart shin_fl;
    private final ModelPart leg_fr;
    private final ModelPart shin_fr;
    private final ModelPart leg_bl;
    private final ModelPart shin_bl;
    private final ModelPart leg_br;
    private final ModelPart shin_br;
    private final ModelPart wing_l;
    private final ModelPart wing_r;

    public PyraustaModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.antenna_l = this.head.getChild("antenna_l");
        this.antenna_r = this.head.getChild("antenna_r");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.stinger = this.tail3.getChild("stinger");
        this.leg_fl = this.body.getChild("leg_fl");
        this.shin_fl = this.leg_fl.getChild("shin_fl");
        this.leg_fr = this.body.getChild("leg_fr");
        this.shin_fr = this.leg_fr.getChild("shin_fr");
        this.leg_bl = this.body.getChild("leg_bl");
        this.shin_bl = this.leg_bl.getChild("shin_bl");
        this.leg_br = this.body.getChild("leg_br");
        this.shin_br = this.leg_br.getChild("shin_br");
        this.wing_l = this.body.getChild("wing_l");
        this.wing_r = this.body.getChild("wing_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-3.000F, -2.500F, -4.000F, 6.000F, 5.000F, 5.000F)
                .texOffs(88, 0).addBox(-2.500F, -2.000F, 1.000F, 5.000F, 4.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-2.500F, -2.000F, -4.000F, 5.000F, 4.000F, 4.000F)
                .texOffs(94, 16).addBox(-1.500F, 0.000F, -6.000F, 3.000F, 2.000F, 2.000F)
                .texOffs(74, 16).addBox(1.500F, -2.500F, -3.500F, 2.000F, 2.000F, 3.000F)
                .texOffs(84, 16).addBox(-3.500F, -2.500F, -3.500F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition antenna_l = head.addOrReplaceChild("antenna_l", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.500F, -6.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(112, 24).addBox(-1.000F, -7.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(1.000F, -2.000F, -3.500F, 0.700F, -0.350F, 0.000F));
        PartDefinition antenna_r = head.addOrReplaceChild("antenna_r", CubeListBuilder.create()
                .texOffs(124, 7).addBox(-0.500F, -6.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(120, 24).addBox(-1.000F, -7.000F, -1.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-1.000F, -2.000F, -3.500F, 0.700F, 0.350F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(88, 8).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, -0.150F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(104, 8).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(66, 10).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.450F, 0.000F, 0.000F));
        PartDefinition stinger = tail3.addOrReplaceChild("stinger", CubeListBuilder.create()
                .texOffs(104, 21).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 2.000F)
                .texOffs(66, 22).addBox(-0.500F, -0.500F, 2.000F, 1.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.600F, 0.000F, 0.000F));
        PartDefinition leg_fl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(78, 10).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(2.800F, 1.000F, -2.500F, 0.000F, 0.000F, -0.900F));
        PartDefinition shin_fl = leg_fl.addOrReplaceChild("shin_fl", CubeListBuilder.create()
                .texOffs(118, 8).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F)
                .texOffs(94, 20).addBox(-1.000F, 2.000F, -2.000F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, 0.000F, 0.000F, 0.900F));
        PartDefinition leg_fr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(118, 14).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(-2.800F, 1.000F, -2.500F, 0.000F, 0.000F, 0.900F));
        PartDefinition shin_fr = leg_fr.addOrReplaceChild("shin_fr", CubeListBuilder.create()
                .texOffs(112, 15).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F)
                .texOffs(112, 20).addBox(-1.000F, 2.000F, -2.000F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, 0.000F, 0.000F, -0.900F));
        PartDefinition leg_bl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(104, 15).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(2.800F, 1.000F, 3.000F, 0.000F, 0.000F, -0.900F));
        PartDefinition shin_bl = leg_bl.addOrReplaceChild("shin_bl", CubeListBuilder.create()
                .texOffs(122, 20).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F)
                .texOffs(74, 21).addBox(-1.000F, 2.000F, -2.000F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, 0.000F, 0.000F, 0.900F));
        PartDefinition leg_br = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(66, 16).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F),
                PartPose.offsetAndRotation(-2.800F, 1.000F, 3.000F, 0.000F, 0.000F, 0.900F));
        PartDefinition shin_br = leg_br.addOrReplaceChild("shin_br", CubeListBuilder.create()
                .texOffs(94, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F)
                .texOffs(84, 21).addBox(-1.000F, 2.000F, -2.000F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, 0.000F, 0.000F, -0.900F));
        PartDefinition wing_l = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0.000F, 0.000F, -2.000F, 19.000F, 0.000F, 14.000F),
                PartPose.offsetAndRotation(2.000F, -2.700F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_r = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-19.000F, 0.000F, -2.000F, 19.000F, 0.000F, 14.000F),
                PartPose.offsetAndRotation(-2.000F, -2.700F, -2.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.7F);
        antenna_l.xRot += Mth.sin(age * 0.2F) * 0.1F;
        antenna_r.xRot += Mth.cos(age * 0.2F) * 0.1F;
        for (int i = 0; i < 3; i++) {
            ModelPart t = new ModelPart[] {tail1, tail2, tail3}[i];
            t.yRot += Mth.sin(age * 0.12F - i) * 0.18F;
        }
        if (state.flying) {
            body.y += Mth.sin(age * 0.2F) * 1.0F;
            float beat = Mth.sin(age * 0.9F) * 0.7F;
            wing_l.zRot = -beat; wing_r.zRot = beat;
            leg_fl.xRot += 0.7F; leg_fr.xRot += 0.7F; leg_bl.xRot += 0.9F; leg_br.xRot += 0.9F;
        } else {
            wing_l.zRot = -1.15F; wing_r.zRot = 1.15F;
            wing_l.yRot = -0.7F;  wing_r.yRot = 0.7F;
            lizard(state, 1.0F, 0.9F);
        }
    }

    private void lizard(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.yRot += a; leg_br.yRot += a;
        leg_fr.yRot -= a; leg_bl.yRot -= a;
        body.yRot += a * 0.2F;
    }
}
