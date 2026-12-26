package com.thesummoner.client.model;

import com.thesummoner.client.renderer.SalamanderRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class SalamanderModel extends EntityModel<SalamanderRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath("the_summoner", "salamander"), "main");

    private final ModelPart body;
    private final ModelPart torsoFront;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart lowerBeak;
    private final ModelPart torsoRear;
    private final ModelPart tailBase;
    private final ModelPart tailMid;
    private final ModelPart tailTip;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontLeftPaw;
    private final ModelPart frontRightLeg;
    private final ModelPart frontRightPaw;
    private final ModelPart backLeftLeg;
    private final ModelPart backLeftPaw;
    private final ModelPart backRightLeg;
    private final ModelPart backRightPaw;

    public SalamanderModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.torsoFront = this.body.getChild("torso_front");
        this.neck = this.torsoFront.getChild("neck");
        this.head = this.neck.getChild("head");
        this.lowerBeak = this.head.getChild("lower_beak");
        this.torsoRear = this.body.getChild("torso_rear");
        this.tailBase = this.torsoRear.getChild("tail_base");
        this.tailMid = this.tailBase.getChild("tail_mid");
        this.tailTip = this.tailMid.getChild("tail_tip");
        this.frontLeftLeg = this.torsoFront.getChild("front_left_leg");
        this.frontLeftPaw = this.frontLeftLeg.getChild("front_left_paw");
        this.frontRightLeg = this.torsoFront.getChild("front_right_leg");
        this.frontRightPaw = this.frontRightLeg.getChild("front_right_paw");
        this.backLeftLeg = this.torsoRear.getChild("back_left_leg");
        this.backLeftPaw = this.backLeftLeg.getChild("back_left_paw");
        this.backRightLeg = this.torsoRear.getChild("back_right_leg");
        this.backRightPaw = this.backRightLeg.getChild("back_right_paw");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Pivô raiz suspenso a 6px do chão (Y = 24.0) para proporção ágil estilo furão/lobo
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 18.0F, 0.0F));

        // Tórax anterior + ventre liso e quente
        PartDefinition torsoFront = body.addOrReplaceChild("torso_front",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.5F, -2.0F, -5.0F, 5.0F, 4.0F, 6.0F, CubeDeformation.NONE)
                        .texOffs(22, 0).addBox(-2.0F, 1.5F, -4.5F, 4.0F, 1.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, -1.5F));

        // Pescoço esguio
        PartDefinition neck = torsoFront.addOrReplaceChild("neck",
                CubeListBuilder.create()
                        .texOffs(0, 10).addBox(-2.0F, -1.6F, -3.5F, 4.0F, 3.2F, 4.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -0.3F, -4.8F));

        // Cabeça + olhos grandes redondos de coruja (âmbar) + bico córneo de tartaruga-de-rio
        PartDefinition head = neck.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 17).addBox(-2.5F, -2.2F, -4.0F, 5.0F, 3.4F, 4.5F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -0.2F, -3.2F));

        // Bico superior afilado com narinas (sem dentes)
        head.addOrReplaceChild("upper_beak",
                CubeListBuilder.create()
                        .texOffs(18, 21).addBox(-1.7F, -1.2F, -2.4F, 3.4F, 1.7F, 2.6F, CubeDeformation.NONE)
                        .texOffs(28, 21).addBox(-1.0F, -0.6F, -3.4F, 2.0F, 1.4F, 1.2F, CubeDeformation.NONE)
                        .texOffs(34, 21).addBox(-1.3F, -1.4F, -2.1F, 0.8F, 0.4F, 0.8F, CubeDeformation.NONE)
                        .texOffs(34, 21).addBox(0.5F, -1.4F, -2.1F, 0.8F, 0.4F, 0.8F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, -3.9F));

        // Mandíbula inferior articulada (abre amplamente para cuspir fogo líquido)
        head.addOrReplaceChild("lower_beak",
                CubeListBuilder.create()
                        .texOffs(0, 24).addBox(-1.5F, 0.0F, -3.4F, 3.0F, 1.0F, 3.6F, CubeDeformation.NONE)
                        .texOffs(12, 24).addBox(-0.9F, -0.2F, -4.2F, 1.8F, 0.9F, 1.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.6F, -2.5F));

        // Olhos grandes e redondos estilo coruja
        head.addOrReplaceChild("left_eye",
                CubeListBuilder.create()
                        .texOffs(0, 28).addBox(2.0F, -1.9F, -3.4F, 1.0F, 2.0F, 2.0F, CubeDeformation.NONE),
                PartPose.ZERO);

        head.addOrReplaceChild("right_eye",
                CubeListBuilder.create()
                        .texOffs(6, 28).addBox(-3.0F, -1.9F, -3.4F, 1.0F, 2.0F, 2.0F, CubeDeformation.NONE),
                PartPose.ZERO);

        // Abdômen posterior / pelve (articula lateralmente em relação ao tórax)
        PartDefinition torsoRear = body.addOrReplaceChild("torso_rear",
                CubeListBuilder.create()
                        .texOffs(22, 6).addBox(-2.2F, -1.8F, 0.0F, 4.4F, 3.6F, 6.5F, CubeDeformation.NONE)
                        .texOffs(22, 15).addBox(-1.7F, 1.3F, 0.3F, 3.4F, 0.8F, 5.5F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.1F, -0.8F));

        // Cauda segmentada em 3 seções + espigão em ponta de flecha esculpida em osso
        PartDefinition tailBase = torsoRear.addOrReplaceChild("tail_base",
                CubeListBuilder.create()
                        .texOffs(42, 0).addBox(-1.6F, -1.3F, 0.0F, 3.2F, 2.6F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -0.1F, 6.2F));

        PartDefinition tailMid = tailBase.addOrReplaceChild("tail_mid",
                CubeListBuilder.create()
                        .texOffs(42, 7).addBox(-1.2F, -1.0F, 0.0F, 2.4F, 2.0F, 5.5F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.1F, 4.7F));

        PartDefinition tailTip = tailMid.addOrReplaceChild("tail_tip",
                CubeListBuilder.create()
                        .texOffs(42, 14).addBox(-0.8F, -0.7F, 0.0F, 1.6F, 1.4F, 5.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.1F, 5.2F));

        // Espigão caudal em ponta de flecha de osso
        tailTip.addOrReplaceChild("tail_spike",
                CubeListBuilder.create()
                        .texOffs(42, 20).addBox(-1.4F, -0.4F, 0.0F, 2.8F, 0.8F, 1.6F, CubeDeformation.NONE)
                        .texOffs(48, 20).addBox(-0.9F, -0.35F, 1.5F, 1.8F, 0.7F, 1.4F, CubeDeformation.NONE)
                        .texOffs(52, 20).addBox(-0.4F, -0.25F, 2.8F, 0.8F, 0.5F, 1.2F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 0.0F, 4.8F));

        // Patas dianteiras (ombro + antebraço/pata com garras)
        PartDefinition frontLeftLeg = torsoFront.addOrReplaceChild("front_left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 34).addBox(-0.8F, -0.5F, -1.0F, 2.0F, 3.5F, 2.0F, CubeDeformation.NONE),
                PartPose.offset(2.3F, 0.5F, -3.5F));

        frontLeftLeg.addOrReplaceChild("front_left_paw",
                CubeListBuilder.create()
                        .texOffs(0, 39).addBox(-1.0F, 0.0F, -2.0F, 2.2F, 2.7F, 2.8F, CubeDeformation.NONE),
                PartPose.offset(0.2F, 2.8F, 0.0F));

        PartDefinition frontRightLeg = torsoFront.addOrReplaceChild("front_right_leg",
                CubeListBuilder.create()
                        .texOffs(8, 34).addBox(-1.2F, -0.5F, -1.0F, 2.0F, 3.5F, 2.0F, CubeDeformation.NONE),
                PartPose.offset(-2.3F, 0.5F, -3.5F));

        frontRightLeg.addOrReplaceChild("front_right_paw",
                CubeListBuilder.create()
                        .texOffs(8, 39).addBox(-1.2F, 0.0F, -2.0F, 2.2F, 2.7F, 2.8F, CubeDeformation.NONE),
                PartPose.offset(-0.2F, 2.8F, 0.0F));

        // Patas traseiras (coxa musculosa + pata traseira com garras)
        PartDefinition backLeftLeg = torsoRear.addOrReplaceChild("back_left_leg",
                CubeListBuilder.create()
                        .texOffs(16, 34).addBox(-0.8F, -0.6F, -1.2F, 2.1F, 3.6F, 2.4F, CubeDeformation.NONE),
                PartPose.offset(2.1F, 0.4F, 4.3F));

        backLeftLeg.addOrReplaceChild("back_left_paw",
                CubeListBuilder.create()
                        .texOffs(16, 39).addBox(-1.0F, 0.0F, -2.0F, 2.2F, 2.7F, 2.8F, CubeDeformation.NONE),
                PartPose.offset(0.2F, 2.8F, 0.2F));

        PartDefinition backRightLeg = torsoRear.addOrReplaceChild("back_right_leg",
                CubeListBuilder.create()
                        .texOffs(24, 34).addBox(-1.3F, -0.6F, -1.2F, 2.1F, 3.6F, 2.4F, CubeDeformation.NONE),
                PartPose.offset(-2.1F, 0.4F, 4.3F));

        backRightLeg.addOrReplaceChild("back_right_paw",
                CubeListBuilder.create()
                        .texOffs(24, 39).addBox(-1.2F, 0.0F, -2.0F, 2.2F, 2.7F, 2.8F, CubeDeformation.NONE),
                PartPose.offset(-0.2F, 2.8F, 0.2F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(SalamanderRenderState state) {
        super.setupAnim(state);

        float walkPos = state.walkAnimationPos;
        float walkSpeed = Math.min(state.walkAnimationSpeed, 1.0F);
        float age = state.ageInTicks;

        // 1. Olhar da cabeça e leve inclinação curiosa (como nos livros)
        float headYawRad = state.yRot * Mth.DEG_TO_RAD;
        float headPitchRad = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = headYawRad * 0.75F;
        this.head.xRot = headPitchRad * 0.75F;
        this.head.zRot = Mth.sin(age * 0.07F) * 0.04F * (1.0F - walkSpeed);
        this.neck.yRot = headYawRad * 0.25F;

        // 2. Respiração suave e balanço vertical ágil durante a corrida
        float breath = Mth.sin(age * 0.12F) * 0.08F;
        float lopeBounce = Math.abs(Mth.sin(walkPos * 0.75F)) * 0.65F * walkSpeed;
        this.body.y = 18.0F + breath - lopeBounce;
        this.torsoFront.xRot = -0.06F * walkSpeed + Mth.cos(walkPos * 1.5F) * 0.05F * walkSpeed;

        // 3. Ondulação espinhal lateral (movimento sinuoso de salamandra em onda viajante)
        float freq = 0.75F;
        float spineWaveFront = Mth.cos(walkPos * freq) * 0.14F * walkSpeed;
        float spineWaveRear = Mth.cos(walkPos * freq - 0.95F) * 0.18F * walkSpeed;

        this.torsoFront.yRot = spineWaveFront;
        this.neck.yRot -= spineWaveFront * 0.7F; // Estabiliza a cabeça enquanto o corpo serpenteia
        this.torsoRear.yRot = spineWaveRear;

        // 4. Passada quadrúpede diagonal com flexão de joelho/pata
        float stride = 0.85F * walkSpeed;
        float flSwing = Mth.cos(walkPos * freq) * stride;
        float frSwing = Mth.cos(walkPos * freq + Mth.PI) * stride;
        float blSwing = Mth.cos(walkPos * freq + Mth.PI) * stride;
        float brSwing = Mth.cos(walkPos * freq) * stride;

        // Leve abertura lateral reptiliana no descanso que se alinha ao correr
        float splay = 0.16F * (1.0F - 0.6F * walkSpeed);
        this.frontLeftLeg.zRot = -splay;
        this.frontRightLeg.zRot = splay;
        this.backLeftLeg.zRot = -splay;
        this.backRightLeg.zRot = splay;

        this.frontLeftLeg.xRot = flSwing;
        this.frontRightLeg.xRot = frSwing;
        this.backLeftLeg.xRot = blSwing;
        this.backRightLeg.xRot = brSwing;

        // Dobra as patas quando a perna avança para frente
        this.frontLeftPaw.xRot = Math.max(0.0F, -flSwing) * 0.65F + splay * 0.6F;
        this.frontRightPaw.xRot = Math.max(0.0F, -frSwing) * 0.65F + splay * 0.6F;
        this.backLeftPaw.xRot = Math.max(0.0F, -blSwing) * 0.65F + splay * 0.6F;
        this.backRightPaw.xRot = Math.max(0.0F, -brSwing) * 0.65F + splay * 0.6F;

        // 5. Cauda articulada: chicoteio de gato selvagem no idle + onda senoidal na corrida
        float idleInfluence = 1.0F - walkSpeed;
        float catLashBase = Mth.sin(age * 0.11F) * 0.16F * idleInfluence;
        float catLashMid = Mth.sin(age * 0.11F - 0.7F) * 0.24F * idleInfluence;
        float catLashTip = Mth.sin(age * 0.11F - 1.4F) * 0.34F * idleInfluence;

        this.tailBase.yRot = Mth.cos(walkPos * freq - 1.85F) * 0.28F * walkSpeed + catLashBase;
        this.tailMid.yRot = Mth.cos(walkPos * freq - 2.75F) * 0.36F * walkSpeed + catLashMid;
        this.tailTip.yRot = Mth.cos(walkPos * freq - 3.65F) * 0.44F * walkSpeed + catLashTip;

        // Curvatura vertical natural da cauda
        this.tailBase.xRot = -0.10F + Mth.sin(age * 0.08F) * 0.03F;
        this.tailMid.xRot = 0.08F;
        this.tailTip.xRot = 0.14F;

        // 6. Pose de Combate / Sopro de Chamas: bico escancarado e cauda em arco de escorpião
        float attackProgress = state.attackTime > 0.0F ? Mth.sin(state.attackTime * Mth.PI) : 0.0F;
        float flameOpen = state.isFlaming ? 1.0F : 0.0F;
        float jawAmount = Math.max(attackProgress, flameOpen);

        this.lowerBeak.xRot = jawAmount * 0.58F;
        this.head.xRot -= jawAmount * 0.22F;

        if (attackProgress > 0.0F) {
            this.tailBase.xRot += attackProgress * 0.45F;
            this.tailMid.xRot += attackProgress * 0.55F;
            this.tailTip.xRot += attackProgress * 0.65F;
        }
    }
}
