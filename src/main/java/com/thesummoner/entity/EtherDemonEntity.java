package com.thesummoner.entity;

import com.thesummoner.data.DemonSpeciesRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EtherDemonEntity extends SalamanderEntity {

    public EtherDemonEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        if (isFlyer()) {
            // Donzela e Fogo-Fatuo pairam; os outros voadores pousam quando ficam parados.
            boolean hovers = kind().equals("damsel") || kind().equals("will_o_the_wisp");
            this.moveControl = new FlyingMoveControl(this, 20, hovers);
        }
    }

    private boolean isFlyer() {
        return switch (kind()) {
            case "scarab_mite", "damsel", "pyrausta", "will_o_the_wisp", "gryphon", "wyvern", "phoenix" -> true;
            default -> false;
        };
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return isFlyer() ? new FlyingPathNavigation(this, level) : super.createNavigation(level);
    }

    @Override
    protected Goal createStrollGoal() {
        return isFlyer() ? new WaterAvoidingRandomFlyingGoal(this, 1.0D) : super.createStrollGoal();
    }

    public static AttributeSupplier.Builder createAttributes(int demonClass) {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12.0D + demonClass * 8.0D)
                .add(Attributes.MOVEMENT_SPEED, demonClass >= 5 ? 0.25D : 0.33D)
                .add(Attributes.FLYING_SPEED, 0.45D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D + demonClass * 1.5D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    public String getSpeciesId() {
        return BuiltInRegistries.ENTITY_TYPE.getKey(this.getType()).toString();
    }

    private String kind() {
        return getSpeciesId().substring(getSpeciesId().indexOf(':') + 1);
    }

    @Override
    public boolean fireImmune() {
        return kind().equals("phoenix");
    }

    @Override
    protected boolean canShootFlames() {
        return switch (kind()) {
            case "vulpid", "pyrausta", "wyvern", "phoenix" -> true;
            default -> false;
        };
    }

    @Override
    protected boolean hasFlameParticles() {
        return kind().equals("will_o_the_wisp") || kind().equals("phoenix");
    }

    @Override
    public void tick() {
        super.tick();
        String kind = kind();
        // Lebre-Galhada e Kappa andam aos saltos.
        if ((kind.equals("jackalope") || kind.equals("kappa")) && !this.level().isClientSide()
                && this.onGround() && !this.isInWater() && this.tickCount % 12 == 0
                && this.getDeltaMovement().horizontalDistanceSqr() > 0.002D) {
            this.getJumpControl().jump();
        }
        // Voadores e a Coatl (que plana) nao se machucam ao cair.
        if (isFlyer() || kind.equals("coatl")) {
            this.resetFallDistance();
            if (!this.onGround() && this.getDeltaMovement().y < -0.06D) {
                this.setDeltaMovement(this.getDeltaMovement().multiply(1.0D, 0.55D, 1.0D));
            }
        }
        if (this.tickCount % 40 != 0 || !(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        ServerPlayer owner = getServerOwner();
        if (owner == null || owner.level() != serverLevel || this.distanceToSqr(owner) > 144.0D) {
            return;
        }
        switch (kind) {
            case "will_o_the_wisp" -> owner.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false));
            case "kappa" -> owner.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 100, 0, false, false));
            case "jackalope" -> owner.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 100, 0, false, false));
            case "enfield", "vulpid" -> owner.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, 0, false, false));
            case "baku" -> {
                owner.removeEffect(MobEffects.POISON);
                owner.removeEffect(MobEffects.WEAKNESS);
                owner.removeEffect(MobEffects.BLINDNESS);
            }
            case "pyrausta", "canid" -> {
                for (Monster hostile : serverLevel.getEntitiesOfClass(Monster.class, this.getBoundingBox().inflate(14.0D))) {
                    hostile.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, false, false));
                }
            }
            default -> {
            }
        }
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit && target instanceof LivingEntity living) {
            switch (kind()) {
                case "scarab_mite" -> {
                    living.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0));
                    living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 80, 1));
                }
                case "damsel", "lavellan", "coatl", "wyvern" -> living.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
                case "will_o_the_wisp" -> living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0));
                case "gorgon" -> {
                    living.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0));
                    living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 80, 1));
                }
                case "canid" -> living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));
                case "jackalope", "baku", "golem", "gryphon" -> {
                    Vec3 push = living.position().subtract(this.position()).normalize().scale(0.85D);
                    living.push(push.x, 0.32D, push.z);
                }
                default -> {
                }
            }
        }
        return hit;
    }
}
