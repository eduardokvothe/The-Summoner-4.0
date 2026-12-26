package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class SalamanderModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart leg_fl;
    private final ModelPart leg_fr;
    private final ModelPart leg_bl;
    private final ModelPart leg_br;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart spike;

    public SalamanderModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.leg_fl = this.body.getChild("leg_fl");
        this.leg_fr = this.body.getChild("leg_fr");
        this.leg_bl = this.body.getChild("leg_bl");
        this.leg_br = this.body.getChild("leg_br");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.spike = this.tail3.getChild("spike");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.000F, -2.000F, -5.000F, 6.000F, 4.000F, 10.000F)
                .texOffs(56, 17).addBox(-0.500F, -3.000F, -3.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(10, 19).addBox(-0.500F, -3.000F, 0.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(26, 20).addBox(-0.500F, -3.000F, 3.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 20.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.500F, -2.000F, -4.000F, 5.000F, 4.000F, 4.000F)
                .texOffs(16, 14).addBox(-1.500F, -0.500F, -6.000F, 3.000F, 2.000F, 2.000F)
                .texOffs(60, 7).addBox(-0.500F, 1.000F, -6.500F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(26, 16).addBox(0.000F, -0.500F, -1.000F, 3.000F, 2.000F, 2.000F)
                .texOffs(48, 12).addBox(2.000F, 1.000F, -2.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(2.800F, 0.500F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(36, 16).addBox(-3.000F, -0.500F, -1.000F, 3.000F, 2.000F, 2.000F)
                .texOffs(56, 12).addBox(-4.000F, 1.000F, -2.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-2.800F, 0.500F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(46, 17).addBox(0.000F, -0.500F, -1.000F, 3.000F, 2.000F, 2.000F)
                .texOffs(0, 14).addBox(2.000F, 1.000F, -2.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(2.800F, 0.500F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(16, 18).addBox(-3.000F, -0.500F, -1.000F, 3.000F, 2.000F, 2.000F)
                .texOffs(8, 14).addBox(-4.000F, 1.000F, -2.000F, 2.000F, 3.000F, 2.000F),
                PartPose.offsetAndRotation(-2.800F, 0.500F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(32, 8).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, -0.120F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, 0.050F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(50, 7).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 5.000F, 0.300F, 0.000F, 0.000F));
        PartDefinition spike = tail3.addOrReplaceChild("spike", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-1.500F, -0.500F, 0.000F, 3.000F, 1.000F, 2.000F)
                .texOffs(32, 20).addBox(-0.500F, -0.500F, 2.000F, 1.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.8F);
        lizard(state, 1.3F, 0.9F);
        ModelPart[] chain = {tail1, tail2, tail3};
        for (int i = 0; i < 3; i++) {
            chain[i].yRot += Mth.sin(age * 0.1F + state.walkAnimationPos - i) * 0.3F;
        }
    }

    private void lizard(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.yRot += a; leg_br.yRot += a;
        leg_fr.yRot -= a; leg_bl.yRot -= a;
        body.yRot += a * 0.2F;
    }
}
