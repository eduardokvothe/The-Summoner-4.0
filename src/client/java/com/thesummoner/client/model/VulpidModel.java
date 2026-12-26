package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class VulpidModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart ear_l;
    private final ModelPart ear_r;
    private final ModelPart leg_fl;
    private final ModelPart leg_fr;
    private final ModelPart leg_bl;
    private final ModelPart leg_br;
    private final ModelPart taila1;
    private final ModelPart taila2;
    private final ModelPart tailb1;
    private final ModelPart tailb2;
    private final ModelPart tailc1;
    private final ModelPart tailc2;

    public VulpidModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.ear_l = this.head.getChild("ear_l");
        this.ear_r = this.head.getChild("ear_r");
        this.leg_fl = root.getChild("leg_fl");
        this.leg_fr = root.getChild("leg_fr");
        this.leg_bl = root.getChild("leg_bl");
        this.leg_br = root.getChild("leg_br");
        this.taila1 = this.body.getChild("taila1");
        this.taila2 = this.taila1.getChild("taila2");
        this.tailb1 = this.body.getChild("tailb1");
        this.tailb2 = this.tailb1.getChild("tailb2");
        this.tailc1 = this.body.getChild("tailc1");
        this.tailc2 = this.tailc1.getChild("tailc2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.000F, -3.000F, -6.000F, 6.000F, 6.000F, 7.000F)
                .texOffs(48, 0).addBox(-2.500F, -2.500F, 1.000F, 5.000F, 5.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 16.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3.000F, -3.500F, -4.000F, 6.000F, 5.000F, 5.000F)
                .texOffs(74, 10).addBox(-1.500F, -0.500F, -8.000F, 3.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, -6.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_l = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(120, 10).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -3.500F, -0.500F, 0.000F, 0.000F, 0.250F));
        PartDefinition ear_r = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(20, 13).addBox(-1.000F, -4.000F, -0.500F, 2.000F, 4.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -3.500F, -0.500F, 0.000F, 0.000F, -0.250F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(88, 10).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(0, 13).addBox(-1.000F, 4.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(2.200F, 18.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(96, 10).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(10, 13).addBox(-1.000F, 4.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(-2.200F, 18.000F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(104, 10).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(74, 16).addBox(-1.000F, 4.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(2.200F, 18.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(112, 10).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 4.000F, 2.000F)
                .texOffs(84, 16).addBox(-1.000F, 4.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(-2.200F, 18.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition taila1 = body.addOrReplaceChild("taila1", CubeListBuilder.create()
                .texOffs(26, 10).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, 6.000F, 0.250F, 0.550F, 0.000F));
        PartDefinition taila2 = taila1.addOrReplaceChild("taila2", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 6.000F)
                .texOffs(120, 15).addBox(-1.000F, -1.000F, 6.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, 0.300F, 0.000F, 0.000F));
        PartDefinition tailb1 = body.addOrReplaceChild("tailb1", CubeListBuilder.create()
                .texOffs(42, 10).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, 6.000F, 0.650F, 0.000F, 0.000F));
        PartDefinition tailb2 = tailb1.addOrReplaceChild("tailb2", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 6.000F)
                .texOffs(94, 16).addBox(-1.000F, -1.000F, 6.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, 0.300F, 0.000F, 0.000F));
        PartDefinition tailc1 = body.addOrReplaceChild("tailc1", CubeListBuilder.create()
                .texOffs(58, 10).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, 6.000F, 0.250F, -0.550F, 0.000F));
        PartDefinition tailc2 = tailc1.addOrReplaceChild("tailc2", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 6.000F)
                .texOffs(102, 16).addBox(-1.000F, -1.000F, 6.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, 0.300F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.8F);
        trot(state, 1.1F, 1.2F);
        ModelPart[] base = {taila1, tailb1, tailc1};
        ModelPart[] end = {taila2, tailb2, tailc2};
        for (int i = 0; i < 3; i++) {
            base[i].yRot += Mth.sin(age * 0.1F + i * 2.0F) * 0.2F;
            base[i].xRot += Mth.cos(age * 0.13F + i * 1.7F) * 0.1F;
            end[i].xRot += Mth.sin(age * 0.13F + i * 1.7F) * 0.2F;
        }
    }

    private void trot(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.xRot += a; leg_br.xRot += a;
        leg_fr.xRot -= a; leg_bl.xRot -= a;
    }
}
