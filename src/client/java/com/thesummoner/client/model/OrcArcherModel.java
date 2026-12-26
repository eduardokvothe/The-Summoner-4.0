package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class OrcArcherModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart arm_l;
    private final ModelPart leg_l;
    private final ModelPart arm_r;
    private final ModelPart leg_r;
    private final ModelPart bow;
    private final ModelPart quiver;

    public OrcArcherModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.arm_l = root.getChild("arm_l");
        this.leg_l = root.getChild("leg_l");
        this.arm_r = root.getChild("arm_r");
        this.leg_r = root.getChild("leg_r");
        this.bow = this.arm_l.getChild("bow");
        this.quiver = this.body.getChild("quiver");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-6.000F, -13.000F, -3.500F, 12.000F, 8.000F, 7.000F)
                .texOffs(58, 27).addBox(-4.000F, -5.000F, -3.000F, 8.000F, 5.000F, 6.000F)
                .texOffs(0, 30).addBox(-4.500F, -1.000F, -3.500F, 9.000F, 2.000F, 7.000F)
                .texOffs(20, 46).addBox(-3.000F, 1.000F, -4.000F, 6.000F, 6.000F, 1.000F)
                .texOffs(34, 46).addBox(-3.000F, 1.000F, 3.000F, 6.000F, 5.000F, 1.000F)
                .texOffs(86, 27).addBox(-6.500F, -13.500F, -4.000F, 3.000F, 3.000F, 8.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.100F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-4.000F, -8.000F, -4.000F, 8.000F, 8.000F, 8.000F)
                .texOffs(32, 36).addBox(-4.500F, -6.500F, -5.000F, 9.000F, 1.000F, 1.000F)
                .texOffs(48, 46).addBox(-3.500F, -2.000F, -5.000F, 7.000F, 2.000F, 1.000F)
                .texOffs(124, 26).addBox(2.000F, -4.000F, -6.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(20, 43).addBox(4.000F, -6.000F, -1.000F, 2.000F, 2.000F, 1.000F)
                .texOffs(32, 30).addBox(-3.000F, -4.000F, -6.000F, 1.000F, 3.000F, 1.000F)
                .texOffs(26, 43).addBox(-6.000F, -6.000F, -1.000F, 2.000F, 2.000F, 1.000F)
                .texOffs(32, 38).addBox(-4.500F, -8.500F, -2.000F, 9.000F, 2.000F, 6.000F)
                .texOffs(70, 15).addBox(-4.500F, -6.500F, 3.000F, 9.000F, 10.000F, 2.000F),
                PartPose.offsetAndRotation(0.000F, -13.000F, -1.000F, -0.100F, 0.000F, 0.000F));
        PartDefinition arm_l = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 7.000F, 5.000F)
                .texOffs(92, 15).addBox(-2.000F, 5.000F, -2.000F, 4.000F, 8.000F, 4.000F)
                .texOffs(0, 39).addBox(-2.500F, 9.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(8.000F, 0.000F, 0.000F, 0.000F, 0.000F, -0.120F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 14).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(84, 38).addBox(-2.000F, 7.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                .texOffs(36, 28).addBox(-2.500F, 11.000F, -4.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(3.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_r = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(18, 18).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 7.000F, 5.000F)
                .texOffs(108, 26).addBox(-2.000F, 5.000F, -2.000F, 4.000F, 8.000F, 4.000F)
                .texOffs(0, 46).addBox(-2.500F, 9.000F, -2.500F, 5.000F, 2.000F, 5.000F),
                PartPose.offsetAndRotation(-8.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.120F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(38, 16).addBox(-2.500F, 0.000F, -2.500F, 5.000F, 7.000F, 5.000F)
                .texOffs(100, 38).addBox(-2.000F, 7.000F, -2.000F, 4.000F, 4.000F, 4.000F)
                .texOffs(62, 38).addBox(-2.500F, 11.000F, -4.000F, 5.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(-3.000F, 11.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition bow = arm_l.addOrReplaceChild("bow", CubeListBuilder.create()
                .texOffs(58, 16).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F)
                .texOffs(58, 21).addBox(-0.500F, -1.500F, 2.000F, 1.000F, 1.000F, 4.000F)
                .texOffs(20, 39).addBox(-0.500F, -2.500F, 6.000F, 1.000F, 1.000F, 3.000F)
                .texOffs(64, 46).addBox(-0.500F, -3.500F, 9.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(116, 38).addBox(-0.500F, -1.500F, -6.000F, 1.000F, 1.000F, 4.000F)
                .texOffs(116, 43).addBox(-0.500F, -2.500F, -9.000F, 1.000F, 1.000F, 3.000F)
                .texOffs(70, 46).addBox(-0.500F, -3.500F, -11.000F, 1.000F, 1.000F, 2.000F)
                .texOffs(0, 0).addBox(-0.500F, -3.500F, -9.000F, 1.000F, 0.000F, 18.000F),
                PartPose.offsetAndRotation(0.000F, 11.500F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition quiver = body.addOrReplaceChild("quiver", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.000F, -4.000F, -1.000F, 4.000F, 11.000F, 3.000F)
                .texOffs(122, 0).addBox(-1.500F, -10.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(76, 46).addBox(-2.000F, -12.000F, -0.500F, 2.000F, 2.000F, 1.000F)
                .texOffs(122, 7).addBox(0.500F, -10.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(82, 46).addBox(0.000F, -12.000F, -0.500F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(2.000F, -8.000F, 4.500F, 0.000F, 0.000F, 0.450F));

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
        if (state.aggressive) {
            arm_l.xRot = -1.55F + head.xRot; arm_l.yRot = head.yRot + 0.1F; arm_l.zRot = 0.0F;
            arm_r.xRot = -1.45F + head.xRot + state.attack * 0.5F; arm_r.yRot = head.yRot + 0.65F; arm_r.zRot = 0.0F;
        }
    }
}
