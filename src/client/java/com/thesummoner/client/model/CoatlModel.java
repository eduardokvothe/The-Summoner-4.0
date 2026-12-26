package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class CoatlModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart seg1;
    private final ModelPart seg2;
    private final ModelPart seg3;
    private final ModelPart seg4;
    private final ModelPart seg5;
    private final ModelPart seg6;
    private final ModelPart seg7;
    private final ModelPart seg8;
    private final ModelPart tailfan;
    private final ModelPart frill_l1;
    private final ModelPart frill_r1;
    private final ModelPart frill_l2;
    private final ModelPart frill_r2;
    private final ModelPart frill_l3;
    private final ModelPart frill_r3;
    private final ModelPart neck1;
    private final ModelPart neck2;
    private final ModelPart head;
    private final ModelPart crest1;
    private final ModelPart crest2;
    private final ModelPart crest3;
    private final ModelPart collar_l;
    private final ModelPart collar_r;
    private final ModelPart tongue;

    public CoatlModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.seg1 = this.body.getChild("seg1");
        this.seg2 = this.seg1.getChild("seg2");
        this.seg3 = this.seg2.getChild("seg3");
        this.seg4 = this.seg3.getChild("seg4");
        this.seg5 = this.seg4.getChild("seg5");
        this.seg6 = this.seg5.getChild("seg6");
        this.seg7 = this.seg6.getChild("seg7");
        this.seg8 = this.seg7.getChild("seg8");
        this.tailfan = this.seg8.getChild("tailfan");
        this.frill_l1 = this.body.getChild("frill_l1");
        this.frill_r1 = this.body.getChild("frill_r1");
        this.frill_l2 = this.seg1.getChild("frill_l2");
        this.frill_r2 = this.seg1.getChild("frill_r2");
        this.frill_l3 = this.seg2.getChild("frill_l3");
        this.frill_r3 = this.seg2.getChild("frill_r3");
        this.neck1 = this.body.getChild("neck1");
        this.neck2 = this.neck1.getChild("neck2");
        this.head = this.neck2.getChild("head");
        this.crest1 = this.head.getChild("crest1");
        this.crest2 = this.head.getChild("crest2");
        this.crest3 = this.head.getChild("crest3");
        this.collar_l = this.head.getChild("collar_l");
        this.collar_r = this.head.getChild("collar_r");
        this.tongue = this.head.getChild("tongue");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-3.000F, -3.000F, 0.000F, 6.000F, 6.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 21.000F, -9.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-3.000F, -3.000F, 0.000F, 6.000F, 6.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-3.000F, -3.000F, 0.000F, 6.000F, 6.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create()
                .texOffs(50, 12).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 5.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create()
                .texOffs(72, 12).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 5.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create()
                .texOffs(0, 13).addBox(-2.000F, -1.000F, 0.000F, 4.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-1.500F, 0.000F, 0.000F, 3.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg7 = seg6.addOrReplaceChild("seg7", CubeListBuilder.create()
                .texOffs(50, 23).addBox(-1.500F, 0.000F, 0.000F, 3.000F, 3.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg8 = seg7.addOrReplaceChild("seg8", CubeListBuilder.create()
                .texOffs(100, 23).addBox(-1.000F, 1.000F, 0.000F, 2.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tailfan = seg8.addOrReplaceChild("tailfan", CubeListBuilder.create()
                .texOffs(68, 23).addBox(-4.000F, 0.000F, 0.000F, 8.000F, 0.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 2.000F, 5.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition frill_l1 = body.addOrReplaceChild("frill_l1", CubeListBuilder.create()
                .texOffs(18, 24).addBox(0.000F, 0.000F, 0.000F, 7.000F, 0.000F, 6.000F),
                PartPose.offsetAndRotation(2.800F, 0.000F, 0.000F, 0.000F, 0.000F, 0.380F));
        PartDefinition frill_r1 = body.addOrReplaceChild("frill_r1", CubeListBuilder.create()
                .texOffs(18, 30).addBox(-7.000F, 0.000F, 0.000F, 7.000F, 0.000F, 6.000F),
                PartPose.offsetAndRotation(-2.800F, 0.000F, 0.000F, 0.000F, 0.000F, -0.380F));
        PartDefinition frill_l2 = seg1.addOrReplaceChild("frill_l2", CubeListBuilder.create()
                .texOffs(68, 31).addBox(0.000F, 0.000F, 0.000F, 7.000F, 0.000F, 6.000F),
                PartPose.offsetAndRotation(2.800F, 0.000F, 0.000F, 0.000F, 0.000F, 0.380F));
        PartDefinition frill_r2 = seg1.addOrReplaceChild("frill_r2", CubeListBuilder.create()
                .texOffs(94, 31).addBox(-7.000F, 0.000F, 0.000F, 7.000F, 0.000F, 6.000F),
                PartPose.offsetAndRotation(-2.800F, 0.000F, 0.000F, 0.000F, 0.000F, -0.380F));
        PartDefinition frill_l3 = seg2.addOrReplaceChild("frill_l3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(0.000F, 0.000F, 0.000F, 7.000F, 0.000F, 6.000F),
                PartPose.offsetAndRotation(2.800F, 0.000F, 0.000F, 0.000F, 0.000F, 0.380F));
        PartDefinition frill_r3 = seg2.addOrReplaceChild("frill_r3", CubeListBuilder.create()
                .texOffs(26, 36).addBox(-7.000F, 0.000F, 0.000F, 7.000F, 0.000F, 6.000F),
                PartPose.offsetAndRotation(-2.800F, 0.000F, 0.000F, 0.000F, 0.000F, -0.380F));
        PartDefinition neck1 = body.addOrReplaceChild("neck1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.500F, -2.500F, -7.000F, 5.000F, 5.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 1.000F, -0.750F, 0.000F, 0.000F));
        PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create()
                .texOffs(26, 12).addBox(-2.500F, -2.500F, -6.000F, 5.000F, 5.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, -6.500F, -0.450F, 0.000F, 0.000F));
        PartDefinition head = neck2.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3.000F, -2.500F, -6.000F, 6.000F, 5.000F, 7.000F)
                .texOffs(52, 32).addBox(-2.000F, -1.000F, -9.000F, 4.000F, 3.000F, 3.000F)
                .texOffs(124, 0).addBox(0.500F, 2.000F, -8.500F, 1.000F, 2.000F, 1.000F)
                .texOffs(124, 3).addBox(-1.500F, 2.000F, -8.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, -5.500F, 1.200F, 0.000F, 0.000F));
        PartDefinition crest1 = head.addOrReplaceChild("crest1", CubeListBuilder.create()
                .texOffs(114, 12).addBox(-0.500F, -7.000F, 0.000F, 1.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, -1.000F, -0.250F, 0.000F, 0.000F));
        PartDefinition crest2 = head.addOrReplaceChild("crest2", CubeListBuilder.create()
                .texOffs(120, 12).addBox(-0.500F, -7.000F, 0.000F, 1.000F, 7.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, -0.200F, -0.700F, 0.000F, 0.000F));
        PartDefinition crest3 = head.addOrReplaceChild("crest3", CubeListBuilder.create()
                .texOffs(20, 13).addBox(-0.500F, -6.000F, 0.000F, 1.000F, 6.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.600F, -1.150F, 0.000F, 0.000F));
        PartDefinition collar_l = head.addOrReplaceChild("collar_l", CubeListBuilder.create()
                .texOffs(94, 12).addBox(0.000F, -4.000F, 0.000F, 1.000F, 7.000F, 4.000F),
                PartPose.offsetAndRotation(2.800F, -0.500F, 0.000F, 0.000F, 0.500F, 0.000F));
        PartDefinition collar_r = head.addOrReplaceChild("collar_r", CubeListBuilder.create()
                .texOffs(104, 12).addBox(-1.000F, -4.000F, 0.000F, 1.000F, 7.000F, 4.000F),
                PartPose.offsetAndRotation(-2.800F, -0.500F, 0.000F, 0.000F, -0.500F, 0.000F));
        PartDefinition tongue = head.addOrReplaceChild("tongue", CubeListBuilder.create()
                .texOffs(116, 21).addBox(-1.000F, 0.000F, -4.000F, 2.000F, 0.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 1.500F, -9.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        float move = Math.min(1.0F, state.walkAnimationSpeed);
        float t = state.walkAnimationPos * 0.9F + age * 0.05F;
        float amp = 0.12F + move * 0.35F;
        ModelPart[] chain = {seg1, seg2, seg3, seg4, seg5, seg6, seg7, seg8};
        body.yRot += Mth.sin(t) * amp * 0.5F;
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot += Mth.cos(t - (i + 1) * 0.9F) * amp;
        }
        neck1.yRot -= body.yRot;
        look(head, state, 0.8F);
        neck1.xRot += Mth.sin(age * 0.08F) * 0.06F;
        tongue.visible = age % 50.0F < 8.0F;
        if (state.flying) {
            neck1.xRot += 0.7F; neck2.xRot += 0.2F; head.xRot -= 0.5F;
            for (ModelPart f : new ModelPart[] {frill_l1, frill_r1, frill_l2, frill_r2, frill_l3, frill_r3}) {
                f.zRot = 0.0F;
            }
        }
    }
}
