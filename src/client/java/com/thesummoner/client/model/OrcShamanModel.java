package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class OrcShamanModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart arm_l;
    private final ModelPart leg_l;
    private final ModelPart arm_r;
    private final ModelPart leg_r;
    private final ModelPart headdress;
    private final ModelPart feather1;
    private final ModelPart feather2;
    private final ModelPart feather3;
    private final ModelPart feather4;
    private final ModelPart feather5;
    private final ModelPart staff;

    public OrcShamanModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.arm_l = root.getChild("arm_l");
        this.leg_l = root.getChild("leg_l");
        this.arm_r = root.getChild("arm_r");
        this.leg_r = root.getChild("leg_r");
        this.headdress = this.head.getChild("headdress");
        this.feather1 = this.headdress.getChild("feather1");
        this.feather2 = this.headdress.getChild("feather2");
        this.feather3 = this.headdress.getChild("feather3");
        this.feather4 = this.headdress.getChild("feather4");
        this.feather5 = this.headdress.getChild("feather5");
        this.staff = this.arm_r.getChild("staff");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-6.000F, -13.000F, -3.500F, 12.000F, 8.000F, 7.000F)
                .texOffs(58, 36).addBox(-4.000F, -5.000F, -3.000F, 8.000F, 5.000F, 6.000F)
                .texOffs(86, 36).addBox(-4.500F, -1.000F, -3.500F, 9.000F, 2.000F, 7.000F)
                .texOffs(20, 46).addBox(-3.000F, 1.000F, -4.000F, 6.000F, 6.000F, 1.000F)
                .texOffs(34, 46).addBox(-3.000F, 1.000F, 3.000F, 6.000F, 5.000F, 1.000F)
                .texOffs(74, 0).addBox(-7.000F, -14.000F, -4.000F, 14.000F, 3.000F, 9.000F)
                .texOffs(4, 36).addBox(-4.000F, -11.000F, -4.500F, 8.000F, 1.000F, 1.000F)
                .texOffs(112, 33).addBox(-3.500F, -10.000F, -4.500F, 1.000F, 2.000F, 1.000F)
                .texOffs(0, 35).addBox(-0.500F, -10.000F, -4.500F, 1.000F, 2.000F, 1.000F)
                .texOffs(52, 42).addBox(2.500F, -10.000F, -4.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-4.000F, -8.000F, -4.000F, 8.000F, 8.000F, 8.000F)
                .texOffs(64, 47).addBox(-4.500F, -6.500F, -5.000F, 9.000F, 1.000F, 1.000F)
                .texOffs(48, 47).addBox(-3.500F, -2.000F, -5.000F, 7.000F, 2.000F, 1.000F)
                .texOffs(122, 34).addBox(2.000F, -4.000F, -6.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(28, 24).addBox(4.000F, -6.000F, -1.000F, 2.000F, 2.000F, 1.000F)
                .texOffs(52, 38).addBox(-3.000F, -4.000F, -6.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(106, 33).addBox(-6.000F, -6.000F, -1.000F, 2.000F, 2.000F, 1.000F)
                .texOffs(0, 38).addBox(-4.500F, -8.500F, -2.000F, 9.000F, 2.000F, 6.000F)
                .texOffs(74, 12).addBox(-4.500F, -6.500F, 3.000F, 9.000F, 10.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -13.000F, -1.000F, -0.100F, 0.000F, 0.000F));
        PartDefinition arm_l = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(56, 15).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 7.000F, 5.000F)
                .texOffs(74, 24).addBox(-2.000F, 5.000F, -2.000F, 4.000F, 8.000F, 4.000F)
                .texOffs(108, 45).addBox(-2.500F, 9.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(8.000F, 0.000F, 0.000F, 0.000F, 0.000F, -0.120F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(96, 12).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(58, 27).addBox(-2.000F, 7.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                .texOffs(30, 38).addBox(-2.500F, 11.000F, -4.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(3.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_r = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(4, 16).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 7.000F, 5.000F)
                .texOffs(90, 24).addBox(-2.000F, 5.000F, -2.000F, 4.000F, 8.000F, 4.000F)
                .texOffs(0, 46).addBox(-2.500F, 9.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(-8.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.120F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(36, 15).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(4, 28).addBox(-2.000F, 7.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                .texOffs(86, 45).addBox(-2.500F, 11.000F, -4.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(-3.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition headdress = head.addOrReplaceChild("headdress", CubeListBuilder.create()
                .texOffs(22, 27).addBox(-4.500F, -1.500F, -4.500F, 9.000F, 2.000F, 9.000F),
                PartPose.offsetAndRotation(0.000F, -7.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition feather1 = headdress.addOrReplaceChild("feather1", CubeListBuilder.create()
                .texOffs(28, 16).addBox(-1.000F, -7.000F, 0.000F, 2.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(-4.000F, -1.000F, -3.000F, -0.250F, 0.000F, -0.480F));
        PartDefinition feather2 = headdress.addOrReplaceChild("feather2", CubeListBuilder.create()
                .texOffs(120, 11).addBox(-1.000F, -9.000F, 0.000F, 2.000F, 9.000F, 1.000F),
                PartPose.offsetAndRotation(-2.000F, -1.000F, -3.000F, -0.250F, 0.000F, -0.240F));
        PartDefinition feather3 = headdress.addOrReplaceChild("feather3", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1.000F, -10.000F, 0.000F, 2.000F, 10.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -1.000F, -3.000F, -0.250F, 0.000F, 0.000F));
        PartDefinition feather4 = headdress.addOrReplaceChild("feather4", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.000F, -9.000F, 0.000F, 2.000F, 9.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -1.000F, -3.000F, -0.250F, 0.000F, 0.240F));
        PartDefinition feather5 = headdress.addOrReplaceChild("feather5", CubeListBuilder.create()
                .texOffs(122, 21).addBox(-1.000F, -7.000F, 0.000F, 2.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(4.000F, -1.000F, -3.000F, -0.250F, 0.000F, 0.480F));
        PartDefinition staff = arm_r.addOrReplaceChild("staff", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.500F, -22.000F, -0.500F, 1.000F, 34.000F, 1.000F)
                .texOffs(106, 24).addBox(-2.000F, -27.000F, -2.000F, 4.000F, 5.000F, 4.000F)
                .texOffs(122, 29).addBox(-3.000F, -28.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(116, 12).addBox(-2.000F, -21.000F, -0.500F, 1.000F, 5.000F, 1.000F)
                .texOffs(118, 33).addBox(2.000F, -28.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(116, 18).addBox(1.000F, -21.000F, -0.500F, 1.000F, 5.000F, 1.000F)
                .texOffs(118, 38).addBox(-1.000F, -29.000F, -1.000F, 2.000F, 2.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, 11.500F, -2.500F, 0.000F, 0.000F, 0.000F));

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
            arm_r.xRot = -1.5F * state.attack - 0.3F;
            arm_l.xRot = -2.2F * state.attack;
        } else if (state.aggressive) {
            arm_r.xRot = -0.6F; arm_l.xRot = -1.2F + breath * 0.15F;
        }
    }
}
