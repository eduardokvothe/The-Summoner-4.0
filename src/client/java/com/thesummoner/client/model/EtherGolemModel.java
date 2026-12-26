package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EtherGolemModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart arm_l;
    private final ModelPart leg_l;
    private final ModelPart arm_r;
    private final ModelPart leg_r;

    public EtherGolemModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.arm_l = root.getChild("arm_l");
        this.leg_l = root.getChild("leg_l");
        this.arm_r = root.getChild("arm_r");
        this.leg_r = root.getChild("leg_r");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9.000F, -10.000F, -5.000F, 18.000F, 11.000F, 11.000F)
                .texOffs(0, 22).addBox(-6.000F, 1.000F, -3.500F, 12.000F, 5.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 8.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-4.000F, -6.000F, -5.000F, 8.000F, 8.000F, 8.000F)
                .texOffs(0, 48).addBox(-4.500F, -6.500F, -5.500F, 9.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -9.000F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_l = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-3.000F, -4.000F, -3.000F, 6.000F, 8.000F, 6.000F)
                .texOffs(68, 29).addBox(-2.500F, 4.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(40, 29).addBox(-3.500F, 11.000F, -3.500F, 7.000F, 6.000F, 7.000F),
                PartPose.offsetAndRotation(11.000F, 1.000F, 0.000F, 0.000F, 0.000F, -0.100F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(68, 41).addBox(-3.000F, 0.000F, -3.000F, 6.000F, 6.000F, 6.000F)
                .texOffs(58, 16).addBox(-3.500F, 6.000F, -4.500F, 7.000F, 5.000F, 8.000F),
                PartPose.offsetAndRotation(4.000F, 13.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_r = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(90, 14).addBox(-3.000F, -4.000F, -3.000F, 6.000F, 8.000F, 6.000F)
                .texOffs(28, 42).addBox(-2.500F, 4.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(0, 35).addBox(-3.500F, 11.000F, -3.500F, 7.000F, 6.000F, 7.000F),
                PartPose.offsetAndRotation(-11.000F, 1.000F, 0.000F, 0.000F, 0.000F, 0.100F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(92, 41).addBox(-3.000F, 0.000F, -3.000F, 6.000F, 6.000F, 6.000F)
                .texOffs(88, 28).addBox(-3.500F, 6.000F, -4.500F, 7.000F, 5.000F, 8.000F),
                PartPose.offsetAndRotation(-4.000F, 13.000F, 0.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.5F);
        float move = Math.min(1.0F, state.walkAnimationSpeed);
        float swing = Mth.cos(state.walkAnimationPos * 0.6F) * move;
        leg_l.xRot += swing * 0.8F; leg_r.xRot -= swing * 0.8F;
        arm_l.xRot -= swing * 0.6F; arm_r.xRot += swing * 0.6F;
        body.zRot += swing * 0.07F;
        body.y += Mth.sin(age * 0.06F) * 0.25F;
    }
}
