package com.thesummoner.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.thesummoner.TheSummonerMod;
import com.thesummoner.client.model.DamselModel;
import com.thesummoner.client.model.PyraustaModel;
import com.thesummoner.client.model.ScarabMiteModel;
import com.thesummoner.client.model.WillOTheWispModel;
import com.thesummoner.entity.SalamanderEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

public class EtherDemonRenderer extends MobRenderer<SalamanderEntity, HumanoidRenderState, EntityModel<? super HumanoidRenderState>> {

    private final Identifier texture;
    private final String speciesName;
    private final float size;
    private final boolean hasCustomModel;

    public EtherDemonRenderer(EntityRendererProvider.Context context, String name, float size) {
        super(context, createModelForName(context, name), getShadowRadiusForName(name));
        this.texture = Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "textures/entity/" + name + ".png");
        this.speciesName = name;
        this.size = size;
        this.hasCustomModel = isCustomModelSpecies(name);
    }

    private static boolean isCustomModelSpecies(String name) {
        return "scarab_mite".equals(name)
                || "damsel".equals(name)
                || "pyrausta".equals(name)
                || "will_o_the_wisp".equals(name);
    }

    private static EntityModel<? super HumanoidRenderState> createModelForName(
            EntityRendererProvider.Context context, String name) {
        return switch (name) {
            case "scarab_mite" -> new ScarabMiteModel(ScarabMiteModel.createBodyLayer().bakeRoot());
            case "damsel" -> new DamselModel(DamselModel.createBodyLayer().bakeRoot());
            case "pyrausta" -> new PyraustaModel(PyraustaModel.createBodyLayer().bakeRoot());
            case "will_o_the_wisp" -> new WillOTheWispModel(WillOTheWispModel.createBodyLayer().bakeRoot());
            default -> new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER));
        };
    }

    private static float getShadowRadiusForName(String name) {
        return switch (name) {
            case "scarab_mite" -> 0.25F;
            case "damsel" -> 0.28F;
            case "pyrausta" -> 0.30F;
            case "will_o_the_wisp" -> 0.18F;
            default -> 0.30F;
        };
    }

    @Override
    public HumanoidRenderState createRenderState() {
        return new HumanoidRenderState();
    }

    @Override
    protected void scale(HumanoidRenderState state, PoseStack poseStack) {
        if (this.hasCustomModel) {
            float customScale = "will_o_the_wisp".equals(this.speciesName) ? 0.90F : 0.95F;
            poseStack.scale(customScale, customScale, customScale);
        } else {
            poseStack.scale(this.size, this.size, this.size);
        }
    }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) {
        return this.texture;
    }
}
