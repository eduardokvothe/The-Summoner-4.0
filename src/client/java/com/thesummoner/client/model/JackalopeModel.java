package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class JackalopeModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart nose;
    private final ModelPart ear_l;
    private final ModelPart antler_l;
    private final ModelPart ear_r;
    private final ModelPart antler_r;
    private final ModelPart leg_fl;
    private final ModelPart leg_bl;
    private final ModelPart leg_fr;
    private final ModelPart leg_br;

    public JackalopeModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.nose = this.head.getChild("nose");
        this.ear_l = this.head.getChild("ear_l");
        this.antler_l = this.head.getChild("antler_l");
        this.ear_r = this.head.getChild("ear_r");
        this.antler_r = this.head.getChild("antler_r");
        this.leg_fl = root.getChild("leg_fl");
        this.leg_bl = root.getChild("leg_bl");
        this.leg_fr = root.getChild("leg_fr");
        this.leg_br = root.getChild("leg_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.000F, -3.000F, -4.000F, 6.000F, 6.000F, 9.000F)
                .texOffs(28, 20).addBox(-1.500F, -3.500F, 4.500F, 3.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 18.000F, 1.000F, -0.200F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-2.500F, -3.500F, -4.000F, 5.000F, 5.000F, 5.000F)
                .texOffs(16, 23).addBox(-1.000F, 0.800F, -4.300F, 2.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -2.500F, -4.000F, 0.200F, 0.000F, 0.000F));
        PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create()
                .texOffs(46, 25).addBox(-1.000F, -0.500F, -0.600F, 2.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, -0.500F, -4.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition ear_l = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(16, 15).addBox(-1.000F, -7.000F, -0.500F, 2.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(1.800F, -3.500F, 0.500F, -0.350F, 0.000F, 0.300F));
        PartDefinition antler_l = head.addOrReplaceChild("antler_l", CubeListBuilder.create()
                .texOffs(60, 10).addBox(-0.500F, -6.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(22, 23).addBox(-0.500F, -3.000F, -2.500F, 1.000F, 1.000F, 2.000F)
                .texOffs(40, 23).addBox(-0.500F, -4.000F, -2.500F, 1.000F, 1.000F, 1.000F)
                .texOffs(52, 25).addBox(0.500F, -5.000F, -0.500F, 2.000F, 1.000F, 1.000F)
                .texOffs(40, 20).addBox(1.500F, -7.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(1.000F, -3.500F, -2.500F, 0.100F, 0.000F, 0.350F));
        PartDefinition ear_r = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(22, 15).addBox(-1.000F, -7.000F, -0.500F, 2.000F, 7.000F, 1.000F),
                PartPose.offsetAndRotation(-1.800F, -3.500F, 0.500F, -0.350F, 0.000F, -0.300F));
        PartDefinition antler_r = head.addOrReplaceChild("antler_r", CubeListBuilder.create()
                .texOffs(60, 17).addBox(-0.500F, -6.000F, -0.500F, 1.000F, 6.000F, 1.000F)
                .texOffs(40, 25).addBox(-0.500F, -3.000F, -2.500F, 1.000F, 1.000F, 2.000F)
                .texOffs(6, 26).addBox(-0.500F, -4.000F, -2.500F, 1.000F, 1.000F, 1.000F)
                .texOffs(0, 26).addBox(-2.500F, -5.000F, -0.500F, 2.000F, 1.000F, 1.000F)
                .texOffs(60, 24).addBox(-2.500F, -7.000F, -0.500F, 1.000F, 2.000F, 1.000F),
                PartPose.offsetAndRotation(-1.000F, -3.500F, -2.500F, 0.100F, 0.000F, -0.350F));
        PartDefinition leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(44, 18).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F)
                .texOffs(0, 23).addBox(-1.000F, 4.000F, -2.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(1.800F, 19.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.000F, -2.000F, -2.500F, 2.000F, 5.000F, 5.000F)
                .texOffs(44, 10).addBox(-1.000F, 3.000F, -4.000F, 2.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(3.200F, 19.000F, 3.500F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(52, 18).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 5.000F, 2.000F)
                .texOffs(8, 23).addBox(-1.000F, 4.000F, -2.000F, 2.000F, 1.000F, 2.000F),
                PartPose.offsetAndRotation(-1.800F, 19.000F, -3.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(30, 10).addBox(-1.000F, -2.000F, -2.500F, 2.000F, 5.000F, 5.000F)
                .texOffs(0, 15).addBox(-1.000F, 3.000F, -4.000F, 2.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(-3.200F, 19.000F, 3.500F, 0.000F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.8F);
        float twitch = Math.max(0.0F, Mth.sin(age * 0.07F) - 0.85F) * 2.0F;
        ear_l.xRot += twitch; ear_r.xRot -= twitch * 0.4F;
        nose.y += Mth.sin(age * 0.9F) * 0.15F;
        hop(state, 0.9F);
    }

    private void hop(DemonRenderState state, float rate) {
        float move = Math.min(1.0F, state.walkAnimationSpeed * 1.5F);
        float wave = Mth.sin(state.walkAnimationPos * rate);
        float lift = Math.abs(wave) * 3.0F * move;
        body.y -= lift; leg_fl.y -= lift; leg_fr.y -= lift; leg_bl.y -= lift; leg_br.y -= lift;
        body.xRot += wave * 0.25F * move;
        leg_fl.xRot -= wave * 0.9F * move; leg_fr.xRot -= wave * 0.9F * move;
        leg_bl.xRot += wave * 0.9F * move; leg_br.xRot += wave * 0.9F * move;
    }
}
