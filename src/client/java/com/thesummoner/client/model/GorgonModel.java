package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class GorgonModel extends DemonModel {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart snake1;
    private final ModelPart snake2;
    private final ModelPart snake3;
    private final ModelPart snake4;
    private final ModelPart snake5;
    private final ModelPart arm_l;
    private final ModelPart leg_l;
    private final ModelPart arm_r;
    private final ModelPart leg_r;
    private final ModelPart tail1;
    private final ModelPart tail2;

    public GorgonModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.snake1 = this.head.getChild("snake1");
        this.snake2 = this.head.getChild("snake2");
        this.snake3 = this.head.getChild("snake3");
        this.snake4 = this.head.getChild("snake4");
        this.snake5 = this.head.getChild("snake5");
        this.arm_l = root.getChild("arm_l");
        this.leg_l = root.getChild("leg_l");
        this.arm_r = root.getChild("arm_r");
        this.leg_r = root.getChild("leg_r");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.000F, -7.000F, -2.500F, 8.000F, 11.000F, 5.000F),
                PartPose.offsetAndRotation(0.000F, 11.000F, 0.000F, 0.200F, 0.000F, 0.000F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3.500F, -6.000F, -4.000F, 7.000F, 6.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, -7.000F, 0.000F, -0.200F, 0.000F, 0.000F));
        PartDefinition snake1 = head.addOrReplaceChild("snake1", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(114, 0).addBox(-1.000F, -5.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(-2.500F, -6.000F, -1.000F, -0.100F, 0.000F, -0.625F));
        PartDefinition snake2 = head.addOrReplaceChild("snake2", CubeListBuilder.create()
                .texOffs(124, 5).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(114, 5).addBox(-1.000F, -5.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(2.500F, -6.000F, -1.000F, -0.100F, 0.000F, 0.625F));
        PartDefinition snake3 = head.addOrReplaceChild("snake3", CubeListBuilder.create()
                .texOffs(122, 10).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(112, 10).addBox(-1.000F, -5.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(-1.500F, -6.000F, 2.000F, 0.200F, 0.000F, -0.375F));
        PartDefinition snake4 = head.addOrReplaceChild("snake4", CubeListBuilder.create()
                .texOffs(46, 13).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(26, 13).addBox(-1.000F, -5.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(1.500F, -6.000F, 2.000F, 0.200F, 0.000F, 0.375F));
        PartDefinition snake5 = head.addOrReplaceChild("snake5", CubeListBuilder.create()
                .texOffs(50, 13).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 4.000F, 1.000F)
                .texOffs(36, 13).addBox(-1.000F, -5.000F, -2.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, -6.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_l = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 9.000F, 2.000F)
                .texOffs(112, 15).addBox(-1.500F, 9.000F, -2.000F, 3.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(5.000F, 6.000F, 0.000F, -0.200F, 0.000F, -0.150F));
        PartDefinition leg_l = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 8.000F, 3.000F)
                .texOffs(54, 11).addBox(-2.000F, 8.000F, -4.000F, 4.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(2.300F, 14.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition arm_r = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1.000F, 0.000F, -1.000F, 2.000F, 9.000F, 2.000F)
                .texOffs(0, 16).addBox(-1.500F, 9.000F, -2.000F, 3.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(-5.000F, 6.000F, 0.000F, -0.200F, 0.000F, 0.150F));
        PartDefinition leg_r = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-1.500F, 0.000F, -1.500F, 3.000F, 8.000F, 3.000F)
                .texOffs(74, 11).addBox(-2.000F, 8.000F, -4.000F, 4.000F, 2.000F, 6.000F),
                PartPose.offsetAndRotation(-2.300F, 14.000F, 1.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 6.000F),
                PartPose.offsetAndRotation(0.000F, 2.000F, 2.000F, -0.750F, 0.000F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(94, 10).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 7.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 6.000F, 0.400F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.8F);
        float swing = Mth.cos(state.walkAnimationPos * 0.8F) * Math.min(1.0F, state.walkAnimationSpeed);
        leg_l.xRot += swing * 0.9F; leg_r.xRot -= swing * 0.9F;
        arm_l.xRot -= swing * 0.5F; arm_r.xRot += swing * 0.5F;
        tail1.yRot += Mth.sin(age * 0.1F) * 0.25F;
        tail2.yRot += Mth.sin(age * 0.1F - 1.0F) * 0.35F;
        ModelPart[] snakes = {snake1, snake2, snake3, snake4, snake5};
        for (int i = 0; i < 5; i++) {
            snakes[i].zRot += Mth.sin(age * 0.2F + i * 1.3F) * 0.25F;
            snakes[i].xRot += Mth.cos(age * 0.17F + i * 2.1F) * 0.25F;
        }
    }
}
