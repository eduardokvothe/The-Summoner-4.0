package com.thesummoner.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.thesummoner.TheSummonerMod;
import com.thesummoner.entity.SalamanderEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

public class EtherDemonRenderer extends HumanoidMobRenderer<SalamanderEntity, HumanoidRenderState, HumanoidModel<HumanoidRenderState>> {

    private final Identifier texture;
    private final float size;

    public EtherDemonRenderer(EntityRendererProvider.Context context, String name, float size) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.3F);
        this.texture = Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "textures/entity/" + name + ".png");
        this.size = size;
    }

    @Override
    public HumanoidRenderState createRenderState() {
        return new HumanoidRenderState();
    }

    @Override
    protected void scale(HumanoidRenderState state, PoseStack poseStack) {
        poseStack.scale(this.size, this.size, this.size);
    }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) {
        return this.texture;
    }
}
