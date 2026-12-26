package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class DamselModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw_l;
    private final ModelPart jaw_r;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart tail4;
    private final ModelPart wing_fl;
    private final ModelPart wing_bl;
    private final ModelPart wing_fr;
    private final ModelPart wing_br;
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

    public DamselModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.jaw_l = this.head.getChild("jaw_l");
        this.jaw_r = this.head.getChild("jaw_r");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.tail4 = this.tail3.getChild("tail4");
        this.wing_fl = this.body.getChild("wing_fl");
        this.wing_bl = this.body.getChild("wing_bl");
        this.wing_fr = this.body.getChild("wing_fr");
        this.wing_br = this.body.getChild("wing_br");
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
                .texOffs(0, 0).addBox(-2.500F, -2.500F, -3.000F, 5.000F, 5.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 17.000F, -2.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.000F, -1.500F, -3.000F, 4.000F, 3.000F, 3.000F)
                .texOffs(82, 0).addBox(1.000F, -2.500F, -3.500F, 3.000F, 3.000F, 3.000F)
                .texOffs(68, 6).addBox(-4.000F, -2.500F, -3.500F, 3.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition jaw_l = head.addOrReplaceChild("jaw_l", CubeListBuilder.create()
                .texOffs(42, 16).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(60, 16).addBox(-1.500F, -0.500F, -2.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, 1.000F, -3.000F, 0.200F, 0.200F, 0.000F));
        PartDefinition jaw_r = head.addOrReplaceChild("jaw_r", CubeListBuilder.create()
                .texOffs(48, 16).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(64, 16).addBox(0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, 1.000F, -3.000F, 0.200F, -0.200F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, -0.500F, 3.000F, -0.040F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, -0.040F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, -0.040F, 0.000F, 0.000F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(80, 6).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 4.000F)
                .texOffs(54, 16).addBox(-0.500F, -0.500F, 4.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, -0.040F, 0.000F, 0.000F));
        PartDefinition wing_fl = body.addOrReplaceChild("wing_fl", CubeListBuilder.create()
                .texOffs(22, 8).addBox(0.000F, 0.000F, -2.000F, 15.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(1.500F, -2.600F, -1.500F, 0.000F, 0.120F, 0.000F));
        PartDefinition wing_bl = body.addOrReplaceChild("wing_bl", CubeListBuilder.create()
                .texOffs(38, 12).addBox(0.000F, 0.000F, -2.000F, 13.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(1.500F, -2.400F, 1.500F, 0.000F, -0.250F, 0.000F));
        PartDefinition wing_fr = body.addOrReplaceChild("wing_fr", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-15.000F, 0.000F, -2.000F, 15.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(-1.500F, -2.600F, -1.500F, 0.000F, -0.120F, 0.000F));
        PartDefinition wing_br = body.addOrReplaceChild("wing_br", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-13.000F, 0.000F, -2.000F, 13.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(-1.500F, -2.400F, 1.500F, 0.000F, 0.250F, 0.000F));
        PartDefinition leg_l1 = body.addOrReplaceChild("leg_l1", CubeListBuilder.create()
                .texOffs(92, 6).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.800F, 2.000F, -2.000F, 0.300F, 0.000F, -0.500F));
        PartDefinition shin_l1 = leg_l1.addOrReplaceChild("shin_l1", CubeListBuilder.create()
                .texOffs(60, 7).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 3.000F, 0.000F, -0.900F, 0.000F, 0.300F));
        PartDefinition leg_r1 = body.addOrReplaceChild("leg_r1", CubeListBuilder.create()
                .texOffs(64, 7).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.800F, 2.000F, -2.000F, 0.300F, 0.000F, 0.500F));
        PartDefinition shin_r1 = leg_r1.addOrReplaceChild("shin_r1", CubeListBuilder.create()
                .texOffs(92, 10).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 3.000F, 0.000F, -0.900F, 0.000F, -0.300F));
        PartDefinition leg_l2 = body.addOrReplaceChild("leg_l2", CubeListBuilder.create()
                .texOffs(72, 12).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.800F, 2.000F, 0.000F, 0.300F, 0.000F, -0.500F));
        PartDefinition shin_l2 = leg_l2.addOrReplaceChild("shin_l2", CubeListBuilder.create()
                .texOffs(76, 12).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 3.000F, 0.000F, -0.900F, 0.000F, 0.300F));
        PartDefinition leg_r2 = body.addOrReplaceChild("leg_r2", CubeListBuilder.create()
                .texOffs(80, 12).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.800F, 2.000F, 0.000F, 0.300F, 0.000F, 0.500F));
        PartDefinition shin_r2 = leg_r2.addOrReplaceChild("shin_r2", CubeListBuilder.create()
                .texOffs(84, 12).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 3.000F, 0.000F, -0.900F, 0.000F, -0.300F));
        PartDefinition leg_l3 = body.addOrReplaceChild("leg_l3", CubeListBuilder.create()
                .texOffs(88, 12).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(1.800F, 2.000F, 2.000F, 0.300F, 0.000F, -0.500F));
        PartDefinition shin_l3 = leg_l3.addOrReplaceChild("shin_l3", CubeListBuilder.create()
                .texOffs(92, 14).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 3.000F, 0.000F, -0.900F, 0.000F, 0.300F));
        PartDefinition leg_r3 = body.addOrReplaceChild("leg_r3", CubeListBuilder.create()
                .texOffs(34, 16).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(-1.800F, 2.000F, 2.000F, 0.300F, 0.000F, 0.500F));
        PartDefinition shin_r3 = leg_r3.addOrReplaceChild("shin_r3", CubeListBuilder.create()
                .texOffs(38, 16).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 3.000F, 0.000F, -0.900F, 0.000F, -0.300F));

        return LayerDefinition.create(mesh, 96, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.5F);
        body.y += Mth.sin(age * 0.18F) * 0.9F;
        body.xRot += state.walkAnimationSpeed * 0.2F;
        float beat = Mth.sin(age * 1.9F) * 0.5F;
        float beat2 = Mth.sin(age * 1.9F + 1.6F) * 0.5F;
        wing_fl.zRot -= beat;  wing_fr.zRot += beat;
        wing_bl.zRot -= beat2; wing_br.zRot += beat2;
        for (int i = 0; i < 4; i++) {
            ModelPart t = new ModelPart[] {tail1, tail2, tail3, tail4}[i];
            t.xRot += Mth.sin(age * 0.18F - i * 0.7F) * 0.06F;
        }
        jaw_l.yRot += Mth.sin(age * 0.25F) * 0.15F;
        jaw_r.yRot -= Mth.sin(age * 0.25F) * 0.15F;
    }
}
