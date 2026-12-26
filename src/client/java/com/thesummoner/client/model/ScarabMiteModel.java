package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class ScarabMiteModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw_l;
    private final ModelPart antenna_l;
    private final ModelPart elytron_l;
    private final ModelPart wing_l;
    private final ModelPart jaw_r;
    private final ModelPart antenna_r;
    private final ModelPart elytron_r;
    private final ModelPart wing_r;
    private final ModelPart leg_l1;
    private final ModelPart shin_l1;
    private final ModelPart leg_r1;
    private final ModelPart shin_r1;
    private final ModelPart leg_l2;
    private final ModelPart shin_l2;
    private final ModelPart leg_r2;
    private final ModelPart shin_r2;
    private final ModelPart leg_l3;
    private final ModelPart shin_l3;
    private final ModelPart leg_r3;
    private final ModelPart shin_r3;

    public ScarabMiteModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.jaw_l = this.head.getChild("jaw_l");
        this.antenna_l = this.head.getChild("antenna_l");
        this.elytron_l = this.body.getChild("elytron_l");
        this.wing_l = this.body.getChild("wing_l");
        this.jaw_r = this.head.getChild("jaw_r");
        this.antenna_r = this.head.getChild("antenna_r");
        this.elytron_r = this.body.getChild("elytron_r");
        this.wing_r = this.body.getChild("wing_r");
        this.leg_l1 = this.body.getChild("leg_l1");
        this.shin_l1 = this.leg_l1.getChild("shin_l1");
        this.leg_r1 = this.body.getChild("leg_r1");
        this.shin_r1 = this.leg_r1.getChild("shin_r1");
        this.leg_l2 = this.body.getChild("leg_l2");
        this.shin_l2 = this.leg_l2.getChild("shin_l2");
        this.leg_r2 = this.body.getChild("leg_r2");
        this.shin_r2 = this.leg_r2.getChild("shin_r2");
        this.leg_l3 = this.body.getChild("leg_l3");
        this.shin_l3 = this.leg_l3.getChild("shin_l3");
        this.leg_r3 = this.body.getChild("leg_r3");
        this.shin_r3 = this.leg_r3.getChild("shin_r3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(24, 11).addBox(-3.000F, -2.000F, -2.000F, 6.000F, 4.000F, 4.000F)
                .texOffs(0, 11).addBox(-3.000F, -1.000F, 2.000F, 6.000F, 3.000F, 6.000F)
                .texOffs(52, 8).addBox(-0.500F, 0.000F, 8.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(60, 0).addBox(-0.500F, 0.500F, 9.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 20.500F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(44, 11).addBox(-2.000F, -1.000F, -3.000F, 4.000F, 3.000F, 3.000F)
                .texOffs(58, 8).addBox(-0.500F, -2.000F, -3.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition jaw_l = head.addOrReplaceChild("jaw_l", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 3.000F)
                .texOffs(60, 2).addBox(-1.500F, -0.500F, -3.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.300F, 1.000F, -3.000F, 0.000F, 0.150F, 0.000F));
        PartDefinition antenna_l = head.addOrReplaceChild("antenna_l", CubeListBuilder.create()
                .texOffs(52, 4).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(1.000F, -1.000F, -2.500F, -0.600F, -0.500F, 0.000F));
        PartDefinition elytron_l = body.addOrReplaceChild("elytron_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.500F, -1.000F, 0.000F, 4.000F, 2.000F, 9.000F),
                PartPose.offsetAndRotation(0.500F, -2.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_l = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(24, 19).addBox(0.000F, 0.000F, -2.000F, 10.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(1.000F, -1.400F, 0.000F, 0.000F, -1.450F, 0.000F));
        PartDefinition jaw_r = head.addOrReplaceChild("jaw_r", CubeListBuilder.create()
                .texOffs(52, 17).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 3.000F)
                .texOffs(60, 4).addBox(0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.300F, 1.000F, -3.000F, 0.000F, -0.150F, 0.000F));
        PartDefinition antenna_r = head.addOrReplaceChild("antenna_r", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(-1.000F, -1.000F, -2.500F, -0.600F, 0.500F, 0.000F));
        PartDefinition elytron_r = body.addOrReplaceChild("elytron_r", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3.500F, -1.000F, 0.000F, 4.000F, 2.000F, 9.000F),
                PartPose.offsetAndRotation(-0.500F, -2.000F, -1.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition wing_r = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-10.000F, 0.000F, -2.000F, 10.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(-1.000F, -1.400F, 0.000F, 0.000F, 1.450F, 0.000F));
        PartDefinition leg_l1 = body.addOrReplaceChild("leg_l1", CubeListBuilder.create()
                .texOffs(0, 20).addBox(0.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(2.500F, 1.200F, -1.000F, 0.000F, 0.550F, -0.150F));
        PartDefinition shin_l1 = leg_l1.addOrReplaceChild("shin_l1", CubeListBuilder.create()
                .texOffs(10, 20).addBox(0.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(4.000F, 0.000F, 0.000F, 0.000F, 0.000F, 1.500F));
        PartDefinition leg_r1 = body.addOrReplaceChild("leg_r1", CubeListBuilder.create()
                .texOffs(28, 23).addBox(-4.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-2.500F, 1.200F, -1.000F, 0.000F, -0.550F, 0.150F));
        PartDefinition shin_r1 = leg_r1.addOrReplaceChild("shin_r1", CubeListBuilder.create()
                .texOffs(38, 23).addBox(-4.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-4.000F, 0.000F, 0.000F, 0.000F, 0.000F, -1.500F));
        PartDefinition leg_l2 = body.addOrReplaceChild("leg_l2", CubeListBuilder.create()
                .texOffs(28, 25).addBox(0.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(2.500F, 1.200F, 1.000F, 0.000F, 0.000F, -0.150F));
        PartDefinition shin_l2 = leg_l2.addOrReplaceChild("shin_l2", CubeListBuilder.create()
                .texOffs(38, 25).addBox(0.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(4.000F, 0.000F, 0.000F, 0.000F, 0.000F, 1.500F));
        PartDefinition leg_r2 = body.addOrReplaceChild("leg_r2", CubeListBuilder.create()
                .texOffs(48, 25).addBox(-4.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-2.500F, 1.200F, 1.000F, 0.000F, 0.000F, 0.150F));
        PartDefinition shin_r2 = leg_r2.addOrReplaceChild("shin_r2", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-4.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-4.000F, 0.000F, 0.000F, 0.000F, 0.000F, -1.500F));
        PartDefinition leg_l3 = body.addOrReplaceChild("leg_l3", CubeListBuilder.create()
                .texOffs(10, 27).addBox(0.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(2.500F, 1.200F, 3.000F, 0.000F, -0.550F, -0.150F));
        PartDefinition shin_l3 = leg_l3.addOrReplaceChild("shin_l3", CubeListBuilder.create()
                .texOffs(20, 27).addBox(0.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(4.000F, 0.000F, 0.000F, 0.000F, 0.000F, 1.500F));
        PartDefinition leg_r3 = body.addOrReplaceChild("leg_r3", CubeListBuilder.create()
                .texOffs(30, 27).addBox(-4.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-2.500F, 1.200F, 3.000F, 0.000F, 0.550F, 0.150F));
        PartDefinition shin_r3 = leg_r3.addOrReplaceChild("shin_r3", CubeListBuilder.create()
                .texOffs(40, 27).addBox(-4.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-4.000F, 0.000F, 0.000F, 0.000F, 0.000F, -1.500F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.5F);
        tripod(state, 1.4F, 0.6F);
        jaw_l.yRot += Mth.sin(age * 0.2F) * 0.12F;
        jaw_r.yRot -= Mth.sin(age * 0.2F) * 0.12F;
        if (state.flying) {
            body.y += Mth.sin(age * 0.25F) * 0.8F;
            body.xRot -= 0.25F;
            elytron_l.zRot -= 0.9F;  elytron_r.zRot += 0.9F;
            elytron_l.yRot += 0.45F; elytron_r.yRot -= 0.45F;
            float beat = Mth.sin(age * 2.6F) * 0.65F;
            wing_l.zRot = -0.35F - beat; wing_r.zRot = 0.35F + beat;
            wing_l.yRot = -0.3F; wing_r.yRot = 0.3F;
        }
    }

    private void tripod(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_l1.yRot += a; leg_r2.yRot += a; leg_l3.yRot += a;
        leg_r1.yRot -= a; leg_l2.yRot -= a; leg_r3.yRot -= a;
    }
}
