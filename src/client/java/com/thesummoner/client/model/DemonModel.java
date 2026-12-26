package com.thesummoner.client.model;

import com.thesummoner.client.renderer.DemonRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;

public abstract class DemonModel extends EntityModel<DemonRenderState> {

    protected DemonModel(ModelPart root) {
        super(root);
    }

    protected void look(ModelPart head, DemonRenderState state, float amount) {
        head.yRot += state.yRot * ((float) Math.PI / 180.0F) * amount;
        head.xRot += state.xRot * ((float) Math.PI / 180.0F) * amount;
    }
}
