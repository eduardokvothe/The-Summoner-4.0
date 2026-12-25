package com.thesummoner.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.thesummoner.TheSummonerMod;
import com.thesummoner.client.model.LesserMiteModel;
import com.thesummoner.entity.LesserMiteEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class LesserMiteRenderer extends MobRenderer<LesserMiteEntity, LivingEntityRenderState, LesserMiteModel> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "textures/entity/lesser_mite.png");

    public LesserMiteRenderer(EntityRendererProvider.Context context) {
        super(context, new LesserMiteModel(LesserMiteModel.createBodyLayer().bakeRoot()), 0.22F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
        poseStack.scale(0.85F, 0.85F, 0.85F);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
