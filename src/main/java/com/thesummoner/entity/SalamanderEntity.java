package com.thesummoner.entity;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class SalamanderEntity extends PathfinderMob {

    private static final EntityDataAccessor<Boolean> DATA_FLAMING =
            SynchedEntityData.defineId(SalamanderEntity.class, EntityDataSerializers.BOOLEAN);

    public SalamanderEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.34D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.STEP_HEIGHT, 1.0D);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FLAMING, false);
    }

    public boolean isFlaming() {
        return this.entityData.get(DATA_FLAMING);
    }

    public void setFlaming(boolean flaming) {
        this.entityData.set(DATA_FLAMING, flaming);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SalamanderFlameGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25D, true));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    private static class SalamanderFlameGoal extends Goal {
        private final SalamanderEntity salamander;
        private int flameTicks;
        private int cooldownTicks;

        public SalamanderFlameGoal(SalamanderEntity salamander) {
            this.salamander = salamander;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (this.cooldownTicks > 0) {
                this.cooldownTicks--;
                return false;
            }
            LivingEntity target = this.salamander.getTarget();
            if (target == null || !target.isAlive()) {
                return false;
            }
            double distSq = this.salamander.distanceToSqr(target);
            return distSq >= 6.25D && distSq <= 100.0D && this.salamander.hasLineOfSight(target);
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = this.salamander.getTarget();
            return this.flameTicks > 0
                    && target != null
                    && target.isAlive()
                    && this.salamander.distanceToSqr(target) <= 121.0D;
        }

        @Override
        public void start() {
            this.flameTicks = 24;
            this.salamander.getNavigation().stop();
            this.salamander.setFlaming(true);
            this.salamander.swing(InteractionHand.MAIN_HAND);
        }

        @Override
        public void stop() {
            this.salamander.setFlaming(false);
            this.cooldownTicks = 60;
        }

        @Override
        public void tick() {
            LivingEntity target = this.salamander.getTarget();
            if (target == null) {
                return;
            }

            this.salamander.getLookControl().setLookAt(target, 30.0F, 30.0F);
            this.flameTicks--;

            if (this.salamander.level() instanceof ServerLevel serverLevel) {
                Vec3 start = this.salamander.getEyePosition().add(this.salamander.getLookAngle().scale(0.5D));
                Vec3 dir = target.getEyePosition().subtract(start).normalize();

                if (this.flameTicks % 4 == 0) {
                    serverLevel.playSound(null, this.salamander.blockPosition(),
                            SoundEvents.BLAZE_SHOOT, SoundSource.HOSTILE, 0.7F, 1.3F);
                }

                for (int i = 1; i <= 6; i++) {
                    Vec3 pos = start.add(dir.scale(i * 0.85D));
                    serverLevel.sendParticles(ParticleTypes.FLAME,
                            pos.x, pos.y, pos.z,
                            2, 0.12D, 0.12D, 0.12D, 0.02D);
                }

                if (this.flameTicks % 6 == 0 && this.salamander.hasLineOfSight(target)) {
                    target.igniteForSeconds(4.0F);
                    target.hurtServer(serverLevel,
                            this.salamander.damageSources().mobAttack(this.salamander), 3.0F);
                }
            }
        }
    }
}
