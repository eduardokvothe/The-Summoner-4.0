package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class WillOTheWispModel extends DemonModel {

    private final ModelPart head;
    private final ModelPart seg1;
    private final ModelPart seg2;
    private final ModelPart seg3;
    private final ModelPart seg4;
    private final ModelPart seg5;
    private final ModelPart seg6;

    public WillOTheWispModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.seg1 = this.head.getChild("seg1");
        this.seg2 = this.seg1.getChild("seg2");
        this.seg3 = this.seg2.getChild("seg3");
        this.seg4 = this.seg3.getChild("seg4");
        this.seg5 = this.seg4.getChild("seg5");
        this.seg6 = this.seg5.getChild("seg6");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1.500F, -1.500F, -3.000F, 3.000F, 3.000F, 3.000F)
                .texOffs(48, 6).addBox(0.500F, 0.800F, -4.000F, 1.000F, 1.000F, 1.000F)
                .texOffs(8, 7).addBox(-1.500F, 0.800F, -4.000F, 1.000F, 1.000F, 1.000F),
                PartPose.offsetAndRotation(0.000F, 12.000F, -5.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg1 = head.addOrReplaceChild("seg1", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create()
                .texOffs(52, 5).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, -0.150F, 0.000F, 0.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create()
                .texOffs(28, 6).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F)
                .texOffs(0, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, -0.300F, 0.000F, 0.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create()
                .texOffs(38, 6).addBox(-1.000F, -1.000F, 0.000F, 2.000F, 2.000F, 3.000F)
                .texOffs(14, 0).addBox(-2.000F, -2.000F, 0.000F, 4.000F, 4.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, -0.300F, 0.000F, 0.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.500F, -1.500F, 0.000F, 3.000F, 3.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, -0.250F, 0.000F, 0.000F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create()
                .texOffs(0, 7).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 3.000F),
                PartPose.offsetAndRotation(0.000F, 0.000F, 3.000F, -0.350F, 0.000F, 0.000F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DemonRenderState state) {
        super.setupAnim(state);
        float age = state.ageInTicks;
        look(head, state, 0.6F);
        head.y += Mth.sin(age * 0.12F) * 1.4F;
        ModelPart[] chain = {seg1, seg2, seg3, seg4, seg5, seg6};
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot += Mth.sin(age * 0.3F - i * 0.9F) * 0.3F;
            chain[i].xRot += Mth.cos(age * 0.15F - i * 0.9F) * 0.12F;
        }
    }
}
