package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class LavellanModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart leg_fl;
    private final ModelPart leg_fr;
    private final ModelPart leg_bl;
    private final ModelPart leg_br;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart tail4;

    public LavellanModel(ModelPart root) {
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
        this.tail4 = this.tail3.getChild("tail4");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.000F, -2.500F, -5.000F, 6.000F, 5.000F, 6.000F)
                .texOffs(24, 0).addBox(-3.500F, -3.000F, 0.000F, 7.000F, 6.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 19.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 11).addBox(-2.500F, -2.000F, -4.000F, 5.000F, 4.000F, 4.000F)
                .texOffs(30, 11).addBox(-1.500F, -1.000F, -7.000F, 3.000F, 2.000F, 3.000F)
                .texOffs(42, 11).addBox(-1.000F, -1.500F, -7.500F, 2.000F, 1.000F, 1.000F)
                .texOffs(18, 22).addBox(1.000F, -4.500F, -2.000F, 3.000F, 3.000F, 1.000F)
                .texOffs(60, 14).addBox(0.200F, 1.000F, -6.800F, 1.000F, 3.000F, 1.000F)
                .texOffs(36, 23).addBox(1.500F, 0.000F, -6.000F, 4.000F, 0.000F, 2.000F)
                .texOffs(8, 23).addBox(-4.000F, -4.500F, -2.000F, 3.000F, 3.000F, 1.000F)
                .texOffs(26, 17).addBox(-1.200F, 1.000F, -6.800F, 1.000F, 3.000F, 1.000F)
                .texOffs(48, 23).addBox(-5.500F, 0.000F, -6.000F, 4.000F, 0.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -0.500F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(52, 14).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F)
                .texOffs(8, 19).addBox(-1.000F, 2.500F, -2.500F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(2.800F, 1.500F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(30, 16).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F)
                .texOffs(38, 19).addBox(-1.000F, 2.500F, -2.500F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(-2.800F, 1.500F, -3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(18, 17).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F)
                .texOffs(48, 19).addBox(-1.000F, 2.500F, -2.500F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(2.800F, 1.500F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 3.000F, 2.000F)
                .texOffs(26, 21).addBox(-1.000F, 2.500F, -2.500F, 2.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(-2.800F, 1.500F, 3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.500F, 5.000F, -0.450F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(48, 7).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.200F, 0.000F, 0.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(18, 11).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.150F, 0.000F, 0.000F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(42, 14).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 4.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 4.000F, 0.200F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.7F);
        trot(state, 1.5F, 1.1F);
        head.xRot += Mth.sin(age * 0.6F) * 0.03F;
        ModelPart[] chain = {tail1, tail2, tail3, tail4};
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot += Mth.sin(age * 0.1F + state.walkAnimationPos * 0.8F - i * 0.9F) * 0.25F;
        }
    }

    private void trot(DemonRenderState state, float rate, float power) {
        float a = Mth.cos(state.walkAnimationPos * rate) * power * Math.min(1.0F, state.walkAnimationSpeed);
        leg_fl.xRot += a; leg_br.xRot += a;
        leg_fr.xRot -= a; leg_bl.xRot -= a;
    }
}
