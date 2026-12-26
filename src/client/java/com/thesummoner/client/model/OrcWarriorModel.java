package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class OrcWarriorModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart arm_l;
    private final ModelPart leg_l;
    private final ModelPart arm_r;
    private final ModelPart leg_r;
    private final ModelPart club;
    private final ModelPart pauldron;

    public OrcWarriorModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.arm_l = root.getChild("arm_l");
        this.leg_l = root.getChild("leg_l");
        this.arm_r = root.getChild("arm_r");
        this.leg_r = root.getChild("leg_r");
        this.club = this.arm_r.getChild("club");
        this.pauldron = this.arm_l.getChild("pauldron");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-7.000F, -13.000F, -3.500F, 14.000F, 8.000F, 7.000F)
                .texOffs(48, 27).addBox(-5.000F, -5.000F, -3.000F, 10.000F, 5.000F, 6.000F)
                .texOffs(0, 30).addBox(-5.500F, -1.000F, -3.500F, 11.000F, 2.000F, 7.000F)
                .texOffs(48, 16).addBox(-3.000F, 1.000F, -4.000F, 6.000F, 6.000F, 1.000F)
                .texOffs(16, 18).addBox(-3.000F, 1.000F, 3.000F, 6.000F, 5.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-4.000F, -8.000F, -4.000F, 8.000F, 8.000F, 8.000F)
                .texOffs(0, 47).addBox(-4.500F, -6.500F, -5.000F, 9.000F, 1.000F, 1.000F)
                .texOffs(62, 46).addBox(-3.500F, -2.000F, -5.000F, 7.000F, 2.000F, 1.000F)
                .texOffs(124, 12).addBox(2.000F, -4.000F, -6.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(54, 23).addBox(4.000F, -6.000F, -1.000F, 2.000F, 2.000F, 1.000F)
                .texOffs(100, 15).addBox(-3.000F, -4.000F, -6.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(16, 24).addBox(-6.000F, -6.000F, -1.000F, 2.000F, 2.000F, 1.000F)
                .texOffs(36, 38).addBox(-4.500F, -8.500F, -2.000F, 9.000F, 2.000F, 6.000F)
                .texOffs(104, 0).addBox(-4.500F, -6.500F, 3.000F, 9.000F, 10.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -13.000F, -1.000F, -0.100F, 0.000F, 0.000F));
        PartDefinition arm_l = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(82, 15).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 7.000F, 5.000F)
                .texOffs(0, 18).addBox(-2.000F, 5.000F, -2.000F, 4.000F, 8.000F, 4.000F)
                .texOffs(22, 46).addBox(-2.500F, 9.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(9.000F, 0.000F, 0.000F, 0.000F, 0.000F, -0.120F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(104, 12).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(88, 45).addBox(-2.000F, 7.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                .texOffs(66, 38).addBox(-2.500F, 11.000F, -4.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(3.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_r = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(30, 16).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 7.000F, 5.000F)
                .texOffs(100, 24).addBox(-2.000F, 5.000F, -2.000F, 4.000F, 8.000F, 4.000F)
                .texOffs(42, 46).addBox(-2.500F, 9.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(-9.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.120F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(62, 15).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(104, 45).addBox(-2.000F, 7.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                .texOffs(0, 39).addBox(-2.500F, 11.000F, -4.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(-3.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition club = arm_r.addOrReplaceChild("club", CubeListBuilder.create()
                .texOffs(80, 27).addBox(-0.500F, -1.000F, -6.000F, 1.000F, 2.000F, 9.000F)
                .texOffs(0, 0).addBox(-0.500F, -2.000F, -20.000F, 1.000F, 4.000F, 14.000F)
                .texOffs(22, 24).addBox(-0.500F, -3.000F, -19.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(116, 24).addBox(-0.500F, 2.000F, -19.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(122, 24).addBox(-0.500F, -3.000F, -16.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(16, 27).addBox(-0.500F, 2.000F, -16.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(22, 27).addBox(-0.500F, -3.000F, -13.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(116, 27).addBox(-0.500F, 2.000F, -13.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(122, 27).addBox(-0.500F, -3.000F, -10.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(36, 28).addBox(-0.500F, 2.000F, -10.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(48, 23).addBox(-0.500F, -1.000F, -22.000F, 1.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.200F, 0.000F, 0.000F));
        PartDefinition pauldron = arm_l.addOrReplaceChild("pauldron", CubeListBuilder.create()
                .texOffs(100, 36).addBox(-2.500F, -1.000F, -3.000F, 5.000F, 3.000F, 6.000F)
                .texOffs(124, 16).addBox(0.000F, -4.000F, -2.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(100, 19).addBox(0.000F, -4.000F, 1.000F, 1.000F, 3.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -2.000F, 0.000F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.8F);
        float move = Math.min(1.0F, state.walkAnimationSpeed);
        float swing = Mth.cos(state.walkAnimationPos * 0.66F) * move;
        float breath = Mth.sin(age * 0.07F);
        leg_l.xRot += swing * 1.0F; leg_r.xRot -= swing * 1.0F;
        arm_l.xRot -= swing * 0.7F; arm_r.xRot += swing * 0.5F;
        arm_l.zRot -= breath * 0.04F; arm_r.zRot += breath * 0.04F;
        if (state.attack > 0.0F) {
            arm_r.xRot = -2.5F + (1.0F - state.attack) * 2.2F;
        } else if (state.aggressive) {
            arm_r.xRot = -1.9F + breath * 0.08F;
        }
    }
}
