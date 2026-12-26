package com.thesummoner.client.renderer;

import com.thesummoner.client.model.SalamanderModel;
import com.thesummoner.entity.SalamanderEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class SalamanderRenderer extends MobRenderer<SalamanderEntity, SalamanderRenderState, SalamanderModel> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("the_summoner", "textures/entity/salamander.png");

    public SalamanderRenderer(EntityRendererProvider.Context context) {
        super(context, new SalamanderModel(context.bakeLayer(SalamanderModel.LAYER_LOCATION)), 0.42F);
    }

    @Override
    public SalamanderRenderState createRenderState() {
        return new SalamanderRenderState();
    }

    @Override
    public void extractRenderState(SalamanderEntity entity, SalamanderRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.attackTime = entity.getAttackAnim(partialTick);
        state.isFlaming = entity.isFlaming();
    }

    @Override
    public Identifier getTextureLocation(SalamanderRenderState state) {
        return TEXTURE;
    }
}
