package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class GryphonModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart ear_l;
    private final ModelPart leg_fl;
    private final ModelPart leg_bl;
    private final ModelPart ear_r;
    private final ModelPart leg_fr;
    private final ModelPart leg_br;
    private final ModelPart wing_l;
    private final ModelPart tip_l;
    private final ModelPart wing_r;
    private final ModelPart tip_r;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tuft;

    public GryphonModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.ear_l = this.head.getChild("ear_l");
        this.leg_fl = root.getChild("leg_fl");
        this.leg_bl = root.getChild("leg_bl");
        this.ear_r = this.head.getChild("ear_r");
        this.leg_fr = root.getChild("leg_fr");
        this.leg_br = root.getChild("leg_br");
        this.wing_l = this.body.getChild("wing_l");
        this.tip_l = this.wing_l.getChild("tip_l");
        this.wing_r = this.body.getChild("wing_r");
        this.tip_r = this.wing_r.getChild("tip_r");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tuft = this.tail2.getChild("tuft");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.000F, -6.000F, -10.000F, 12.000F, 12.000F, 11.000F)
                .texOffs(46, 0).addBox(-5.000F, -5.000F, 1.000F, 10.000F, 10.000F, 12.000F),
                PartPose.offsetAndRotation(0.000F, 6.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-3.000F, -8.000F, -4.000F, 6.000F, 10.000F, 7.000F)
                .texOffs(116, 0).addBox(-4.000F, -13.000F, -7.000F, 8.000F, 7.000F, 9.000F)
                .texOffs(240, 32).addBox(-2.000F, -10.000F, -11.000F, 4.000F, 3.000F, 4.000F)
                .texOffs(90, 17).addBox(-1.000F, -7.000F, -11.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -4.000F, -9.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_l = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(250, 0).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(3.000F, -13.000F, 0.000F, -0.500F, 0.000F, 0.300F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F)
                .texOffs(176, 15).addBox(-1.500F, 7.000F, -1.500F, 3.000F, 6.000F, 3.000F)
                .texOffs(106, 28).addBox(-2.500F, 13.000F, -4.000F, 5.000F, 2.000F, 6.000F)
                .texOffs(250, 10).addBox(-2.500F, 13.000F, -6.000F, 1.000F, 2.000F, 2.000F)
                .texOffs(250, 14).addBox(-0.500F, 13.000F, -6.000F, 1.000F, 2.000F, 2.000F)
                .texOffs(98, 17).addBox(1.500F, 13.000F, -6.000F, 1.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(5.000F, 9.000F, -7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(150, 0).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 9.000F, 6.000F)
                .texOffs(32, 23).addBox(-1.500F, 7.000F, -1.000F, 3.000F, 6.000F, 3.000F)
                .texOffs(128, 28).addBox(-2.500F, 13.000F, -3.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(4.500F, 9.000F, 9.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_r = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(250, 5).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-3.000F, -13.000F, 0.000F, -0.500F, 0.000F, -0.300F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(16, 23).addBox(-2.000F, 0.000F, -2.000F, 4.000F, 7.000F, 4.000F)
                .texOffs(216, 24).addBox(-1.500F, 7.000F, -1.500F, 3.000F, 6.000F, 3.000F)
                .texOffs(150, 28).addBox(-2.500F, 13.000F, -4.000F, 5.000F, 2.000F, 6.000F)
                .texOffs(104, 17).addBox(-2.500F, 13.000F, -6.000F, 1.000F, 2.000F, 2.000F)
                .texOffs(110, 17).addBox(-0.500F, 13.000F, -6.000F, 1.000F, 2.000F, 2.000F)
                .texOffs(250, 18).addBox(1.500F, 13.000F, -6.000F, 1.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-5.000F, 9.000F, -7.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(170, 0).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 9.000F, 6.000F)
                .texOffs(228, 24).addBox(-1.500F, 7.000F, -1.000F, 3.000F, 6.000F, 3.000F)
                .texOffs(216, 33).addBox(-2.500F, 13.000F, -3.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(-4.500F, 9.000F, 9.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_l = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(190, 0).addBox(0.000F, 0.000F, 0.000F, 18.000F, 0.000F, 12.000F)
                .texOffs(0, 34).addBox(0.000F, -1.000F, -1.000F, 18.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(5.000F, -6.000F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tip_l = wing_l.addOrReplaceChild("tip_l", CubeListBuilder.create()
                .texOffs(190, 12).addBox(0.000F, 0.000F, 0.000F, 18.000F, 0.000F, 12.000F)
                .texOffs(172, 34).addBox(0.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(18.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_r = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(116, 16).addBox(-18.000F, 0.000F, 0.000F, 18.000F, 0.000F, 12.000F)
                .texOffs(40, 34).addBox(-18.000F, -1.000F, -1.000F, 18.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(-5.000F, -6.000F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tip_r = wing_r.addOrReplaceChild("tip_r", CubeListBuilder.create()
                .texOffs(46, 22).addBox(-18.000F, 0.000F, 0.000F, 18.000F, 0.000F, 12.000F)
                .texOffs(80, 36).addBox(-18.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-18.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(176, 24).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, -3.000F, 13.000F, -0.300F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(196, 24).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, -0.100F, 0.000F, 0.000F));
        PartDefinition tuft = tail2.addOrReplaceChild("tuft", CubeListBuilder.create()
                .texOffs(240, 24).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.7F);
        tail1.yRot += Mth.sin(age * 0.1F) * 0.3F;
        tail2.yRot += Mth.sin(age * 0.1F - 1.0F) * 0.4F;
        if (state.flying) {
            wings(age, 0.35F, 0.75F);
            leg_fl.xRot += 0.9F; leg_fr.xRot += 0.9F; leg_bl.xRot += 1.0F; leg_br.xRot += 1.0F;
        } else {
            foldWings();
            trot(state, 0.6F, 0.9F);
        }
    }

    private void trot(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.xRot += a; leg_br.xRot += a;
        leg_fr.xRot -= a; leg_bl.xRot -= a;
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
