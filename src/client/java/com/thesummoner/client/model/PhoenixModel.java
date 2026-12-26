package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class PhoenixModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart crest1;
    private final ModelPart crest2;
    private final ModelPart crest3;
    private final ModelPart leg_l;
    private final ModelPart leg_r;
    private final ModelPart wing_l;
    private final ModelPart tip_l;
    private final ModelPart wing_r;
    private final ModelPart tip_r;
    private final ModelPart plume1;
    private final ModelPart plume2;
    private final ModelPart plume3;

    public PhoenixModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.crest1 = this.head.getChild("crest1");
        this.crest2 = this.head.getChild("crest2");
        this.crest3 = this.head.getChild("crest3");
        this.leg_l = root.getChild("leg_l");
        this.leg_r = root.getChild("leg_r");
        this.wing_l = this.body.getChild("wing_l");
        this.tip_l = this.wing_l.getChild("tip_l");
        this.wing_r = this.body.getChild("wing_r");
        this.tip_r = this.wing_r.getChild("tip_r");
        this.plume1 = this.body.getChild("plume1");
        this.plume2 = this.body.getChild("plume2");
        this.plume3 = this.body.getChild("plume3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.000F, -4.000F, -6.000F, 8.000F, 8.000F, 11.000F)
                .texOffs(86, 13).addBox(-3.000F, 3.000F, -5.000F, 6.000F, 2.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 13.000F, 0.000F, -0.450F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-2.000F, -7.000F, -2.000F, 4.000F, 9.000F, 4.000F)
                .texOffs(102, 0).addBox(-2.500F, -11.000F, -4.000F, 5.000F, 5.000F, 6.000F)
                .texOffs(28, 19).addBox(-1.000F, -9.000F, -7.000F, 2.000F, 2.000F, 3.000F)
                .texOffs(102, 11).addBox(-0.500F, -7.000F, -7.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, -6.000F, 0.450F, 0.000F, 0.000F));
        PartDefinition crest1 = head.addOrReplaceChild("crest1", CubeListBuilder.create()
                .texOffs(114, 11).addBox(-0.500F, -5.000F, 0.000F, 1.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -11.000F, -1.000F, -0.400F, 0.000F, 0.000F));
        PartDefinition crest2 = head.addOrReplaceChild("crest2", CubeListBuilder.create()
                .texOffs(118, 11).addBox(-0.500F, -5.000F, 0.000F, 1.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -11.000F, 0.000F, -0.900F, 0.000F, 0.000F));
        PartDefinition crest3 = head.addOrReplaceChild("crest3", CubeListBuilder.create()
                .texOffs(122, 14).addBox(-0.500F, -5.000F, 0.000F, 1.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -11.000F, 1.000F, -1.400F, 0.000F, 0.000F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(0, 19).addBox(-1.500F, 6.000F, -3.000F, 3.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(2.200F, 17.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(124, 7).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(14, 19).addBox(-1.500F, 6.000F, -3.000F, 3.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(-2.200F, 17.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_l = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(0, 54).addBox(0.000F, 0.000F, 0.000F, 13.000F, 0.000F, 11.000F)
                .texOffs(86, 23).addBox(0.000F, -1.000F, -1.000F, 13.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(3.500F, -3.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tip_l = wing_l.addOrReplaceChild("tip_l", CubeListBuilder.create()
                .texOffs(48, 36).addBox(0.000F, 0.000F, 0.000F, 15.000F, 0.000F, 11.000F)
                .texOffs(86, 27).addBox(0.000F, -0.500F, -0.500F, 15.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(13.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_r = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(48, 58).addBox(-13.000F, 0.000F, 0.000F, 13.000F, 0.000F, 11.000F)
                .texOffs(0, 24).addBox(-13.000F, -1.000F, -1.000F, 13.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-3.500F, -3.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tip_r = wing_r.addOrReplaceChild("tip_r", CubeListBuilder.create()
                .texOffs(48, 47).addBox(-15.000F, 0.000F, 0.000F, 15.000F, 0.000F, 11.000F)
                .texOffs(0, 28).addBox(-15.000F, -0.500F, -0.500F, 15.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-13.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition plume1 = body.addOrReplaceChild("plume1", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-3.000F, 0.000F, 0.000F, 6.000F, 0.000F, 18.000F),
                PartPose.offsetAndRotation(0.000F, 1.000F, 5.000F, -0.050F, 0.350F, 0.000F));
        PartDefinition plume2 = body.addOrReplaceChild("plume2", CubeListBuilder.create()
                .texOffs(38, 18).addBox(-3.000F, 0.000F, 0.000F, 6.000F, 0.000F, 18.000F),
                PartPose.offsetAndRotation(0.000F, 1.000F, 5.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition plume3 = body.addOrReplaceChild("plume3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-3.000F, 0.000F, 0.000F, 6.000F, 0.000F, 18.000F),
                PartPose.offsetAndRotation(0.000F, 1.000F, 5.000F, -0.050F, -0.350F, 0.000F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.8F);
        ModelPart[] plumes = {plume1, plume2, plume3};
        for (int i = 0; i < 3; i++) {
            plumes[i].yRot += Mth.sin(age * 0.12F + i * 1.6F) * 0.12F;
            plumes[i].xRot += Mth.cos(age * 0.15F + i * 1.2F) * 0.1F;
        }
        if (state.flying) {
            body.xRot += 0.45F; head.xRot -= 0.4F;
            body.y += Mth.sin(age * 0.3F) * 1.2F;
            wings(age, 0.4F, 0.85F);
            leg_l.xRot += 1.0F; leg_r.xRot += 1.0F;
        } else {
            foldWings();
            float swing = Mth.cos(state.walkAnimationPos * 1.2F) * Math.min(1.0F, state.walkAnimationSpeed);
            leg_l.xRot += swing; leg_r.xRot -= swing;
        }
    }

    private void wings(float age, float rate, float power) {
        float beat = Mth.sin(age * rate) * power;
        wing_l.zRot = -beat; wing_r.zRot = beat;
        tip_l.zRot = -Mth.sin(age * rate - 0.8F) * power * 0.7F;
        tip_r.zRot = -tip_l.zRot;
    }

    private void foldWings() {
        wing_l.xRot = -1.45F; wing_r.xRot = -1.45F;
        wing_l.yRot = -1.35F; wing_r.yRot = 1.35F;
        wing_l.x += 1.5F; wing_r.x -= 1.5F;
    }
}
