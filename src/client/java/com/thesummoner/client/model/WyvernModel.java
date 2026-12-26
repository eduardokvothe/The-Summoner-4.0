package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class WyvernModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart horn_l;
    private final ModelPart leg_l;
    private final ModelPart horn_r;
    private final ModelPart leg_r;
    private final ModelPart wing_l;
    private final ModelPart tip_l;
    private final ModelPart wing_r;
    private final ModelPart tip_r;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart tail4;
    private final ModelPart barb;

    public WyvernModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.horn_l = this.head.getChild("horn_l");
        this.leg_l = root.getChild("leg_l");
        this.horn_r = this.head.getChild("horn_r");
        this.leg_r = root.getChild("leg_r");
        this.wing_l = this.body.getChild("wing_l");
        this.tip_l = this.wing_l.getChild("tip_l");
        this.wing_r = this.body.getChild("wing_r");
        this.tip_r = this.wing_r.getChild("tip_r");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.tail4 = this.tail3.getChild("tail4");
        this.barb = this.tail4.getChild("barb");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.000F, -6.000F, -10.000F, 14.000F, 13.000F, 20.000F)
                .texOffs(178, 36).addBox(-1.000F, -9.000F, -7.000F, 2.000F, 3.000F, 4.000F)
                .texOffs(178, 43).addBox(-1.000F, -9.000F, -1.000F, 2.000F, 3.000F, 4.000F)
                .texOffs(244, 46).addBox(-1.000F, -9.000F, 5.000F, 2.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, -0.250F, 0.000F, 0.000F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-3.000F, -3.000F, -14.000F, 6.000F, 7.000F, 15.000F),
                PartPose.offsetAndRotation(0.000F, -3.000F, -9.000F, -0.700F, 0.000F, 0.000F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(190, 18).addBox(-4.500F, -4.000F, -8.000F, 9.000F, 7.000F, 9.000F)
                .texOffs(152, 36).addBox(-3.000F, -2.000F, -15.000F, 6.000F, 4.000F, 7.000F)
                .texOffs(252, 0).addBox(1.500F, 2.000F, -14.000F, 1.000F, 2.000F, 1.000F)
                .texOffs(252, 3).addBox(1.500F, 2.000F, -11.000F, 1.000F, 2.000F, 1.000F)
                .texOffs(252, 6).addBox(-2.500F, 2.000F, -14.000F, 1.000F, 2.000F, 1.000F)
                .texOffs(252, 9).addBox(-2.500F, 2.000F, -11.000F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, -14.000F, 0.950F, 0.000F, 0.000F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(222, 34).addBox(-3.000F, 0.000F, -9.000F, 6.000F, 2.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 2.000F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition horn_l = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(222, 46).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 9.000F),
                PartPose.offsetAndRotation(3.000F, -4.000F, 0.000F, 0.450F, 0.300F, 0.000F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(226, 0).addBox(-2.500F, -3.000F, -4.000F, 5.000F, 9.000F, 8.000F)
                .texOffs(196, 50).addBox(-2.000F, 6.000F, 0.000F, 4.000F, 7.000F, 4.000F)
                .texOffs(16, 51).addBox(-3.000F, 13.000F, -4.000F, 6.000F, 2.000F, 8.000F)
                .texOffs(68, 22).addBox(-3.000F, 13.000F, -7.000F, 1.000F, 2.000F, 3.000F)
                .texOffs(68, 27).addBox(-0.500F, 13.000F, -7.000F, 1.000F, 2.000F, 3.000F)
                .texOffs(212, 50).addBox(2.000F, 13.000F, -7.000F, 1.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(6.000F, 9.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition horn_r = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(152, 47).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 9.000F),
                PartPose.offsetAndRotation(-3.000F, -4.000F, 0.000F, 0.450F, -0.300F, 0.000F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(226, 17).addBox(-2.500F, -3.000F, -4.000F, 5.000F, 9.000F, 8.000F)
                .texOffs(0, 51).addBox(-2.000F, 6.000F, 0.000F, 4.000F, 7.000F, 4.000F)
                .texOffs(44, 51).addBox(-3.000F, 13.000F, -4.000F, 6.000F, 2.000F, 8.000F)
                .texOffs(72, 54).addBox(-3.000F, 13.000F, -7.000F, 1.000F, 2.000F, 3.000F)
                .texOffs(80, 54).addBox(-0.500F, 13.000F, -7.000F, 1.000F, 2.000F, 3.000F)
                .texOffs(88, 54).addBox(2.000F, 13.000F, -7.000F, 1.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(-6.000F, 9.000F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_l = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(0, 33).addBox(0.000F, 0.000F, 0.000F, 20.000F, 0.000F, 18.000F)
                .texOffs(96, 54).addBox(0.000F, -1.000F, -1.000F, 20.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(6.000F, -5.000F, -7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tip_l = wing_l.addOrReplaceChild("tip_l", CubeListBuilder.create()
                .texOffs(110, 0).addBox(0.000F, 0.000F, 0.000F, 22.000F, 0.000F, 18.000F)
                .texOffs(16, 61).addBox(0.000F, -0.500F, -0.500F, 22.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(20.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_r = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(76, 36).addBox(-20.000F, 0.000F, 0.000F, 20.000F, 0.000F, 18.000F)
                .texOffs(96, 58).addBox(-20.000F, -1.000F, -1.000F, 20.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-6.000F, -5.000F, -7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tip_r = wing_r.addOrReplaceChild("tip_r", CubeListBuilder.create()
                .texOffs(110, 18).addBox(-22.000F, 0.000F, 0.000F, 22.000F, 0.000F, 18.000F)
                .texOffs(140, 61).addBox(-22.000F, -0.500F, -0.500F, 22.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-20.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(190, 0).addBox(-4.000F, -4.000F, 0.000F, 8.000F, 8.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 10.000F, -0.100F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(190, 34).addBox(-3.000F, -3.000F, 0.000F, 6.000F, 6.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 10.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(76, 22).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 10.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 10.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(174, 50).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 9.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 10.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition barb = tail4.addOrReplaceChild("barb", CubeListBuilder.create()
                .texOffs(212, 57).addBox(-3.000F, -0.500F, 0.000F, 6.000F, 1.000F, 3.000F)
                .texOffs(244, 53).addBox(-0.500F, -0.500F, 3.000F, 1.000F, 1.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 9.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.6F);
        neck.xRot += Mth.sin(age * 0.07F) * 0.08F;
        jaw.xRot += Math.max(0.0F, Mth.sin(age * 0.05F)) * 0.3F;
        ModelPart[] chain = {tail1, tail2, tail3, tail4};
        for (int i = 0; i < 4; i++) {
            chain[i].yRot += Mth.sin(age * 0.08F - i * 0.8F) * 0.2F;
        }
        if (state.flying) {
            wings(age, 0.25F, 0.8F);
            leg_l.xRot += 0.9F; leg_r.xRot += 0.9F;
            neck.xRot += 0.5F; head.xRot -= 0.4F;
        } else {
            foldWings();
            float swing = Mth.cos(state.walkAnimationPos * 0.6F) * Math.min(1.0F, state.walkAnimationSpeed);
            leg_l.xRot += swing * 0.8F; leg_r.xRot -= swing * 0.8F;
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
