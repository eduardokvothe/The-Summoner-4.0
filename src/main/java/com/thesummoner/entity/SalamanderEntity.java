package com.thesummoner.entity;

import net.minecraft.core.UUIDUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.UUID;

public class SalamanderEntity extends PathfinderMob implements SummonableDemon {

    @Nullable
    private UUID ownerUUID;
    private boolean staying = false;
    private int flameCooldown = 0;
    // Vinculo com um Orc (nulo = demonio selvagem ou do jogador).
    @Nullable
    private UUID orcMasterUUID;
    private int fadeTicks = 0;

    public SalamanderEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SalamanderFlameGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.35D, false));
        this.goalSelector.addGoal(3, new FollowSummonerGoal(this, 1.25D, 4.0F, 18.0F));
        this.goalSelector.addGoal(4, createStrollGoal());
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.goalSelector.addGoal(3, new FollowOrcGoal(this));

        this.targetSelector.addGoal(1, new DefendSummonerGoal(this));
        this.targetSelector.addGoal(1, new DefendOrcGoal(this));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
    }

    protected Goal createStrollGoal() {
        return new WaterAvoidingRandomStrollGoal(this, 1.0D);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    public String getSpeciesId() {
        return "the_summoner:salamander";
    }

    @Override
    public void setOwner(@Nullable Player player) {
        this.ownerUUID = player != null ? player.getUUID() : null;
    }

    @Override
    @Nullable
    public UUID getOwnerUUID() {
        return this.ownerUUID;
    }

    @Override
    public boolean isTamed() {
        return this.ownerUUID != null;
    }

    @Override
    public boolean isOwnedBy(Player player) {
        return this.ownerUUID != null && this.ownerUUID.equals(player.getUUID());
    }

    @Override
    @Nullable
    public ServerPlayer getServerOwner() {
        if (this.ownerUUID != null && this.level() instanceof ServerLevel serverLevel) {
            return serverLevel.getServer().getPlayerList().getPlayer(this.ownerUUID);
        }
        return null;
    }

    @Override
    public boolean isStaying() {
        return this.staying;
    }

    @Override
    public void setStaying(boolean staying) {
        this.staying = staying;
    }

    public void bindToOrc(UUID orcUUID) {
        this.orcMasterUUID = orcUUID;
    }

    public boolean isOrcBound() {
        return this.orcMasterUUID != null;
    }

    /** O Orc morreu: o demonio fica solto por 60 segundos e depois volta ao Eter. */
    public void releaseFromOrc() {
        this.orcMasterUUID = null;
        this.fadeTicks = 1200;
        this.setTarget(null);
    }

    @Nullable
    public OrcEntity getOrcMaster() {
        if (this.orcMasterUUID != null && this.level() instanceof ServerLevel serverLevel
                && serverLevel.getEntity(this.orcMasterUUID) instanceof OrcEntity orc) {
            return orc;
        }
        return null;
    }

    @Override
    public void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("FadeTicks", this.fadeTicks);
        if (this.orcMasterUUID != null) {
            output.store("OrcMaster", UUIDUtil.CODEC, this.orcMasterUUID);
        }
    }

    @Override
    public void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.fadeTicks = input.getIntOr("FadeTicks", 0);
        this.orcMasterUUID = input.read("OrcMaster", UUIDUtil.CODEC).orElse(null);
    }

    protected boolean canShootFlames() {
        return true;
    }

    protected boolean hasFlameParticles() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.fadeTicks > 0 && this.ownerUUID == null && this.level() instanceof ServerLevel fading) {
            if (--this.fadeTicks == 0) {
                fading.sendParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 0.5D, this.getZ(), 40, 0.4D, 0.4D, 0.4D, 0.2D);
                this.discard();
                return;
            }
        }
        if (this.flameCooldown > 0) {
            this.flameCooldown--;
        }
        if (hasFlameParticles() && !this.level().isClientSide() && this.tickCount % 15 == 0 && this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    ParticleTypes.SMALL_FLAME,
                    this.getX(),
                    this.getY() + 0.35D,
                    this.getZ(),
                    1,
                    0.12D,
                    0.08D,
                    0.12D,
                    0.005D
            );
        }
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    // O vinculo fica salvo no perfil do Invocador; o corpo materializado nao vai para o save.
    @Override
    public boolean shouldBeSaved() {
        return !this.isTamed() && super.shouldBeSaved();
    }

    public boolean removeWhenFarAway(double distanceSquared) {
        return !this.isTamed() && !this.isOrcBound();
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.getEntity() instanceof Player player && isOwnedBy(player)) {
            return false;
        }
        if (this.ownerUUID != null && source.getEntity() instanceof SummonableDemon ally
                && this.ownerUUID.equals(ally.getOwnerUUID())) {
            return false;
        }
        if (this.orcMasterUUID != null) {
            Entity attacker = source.getEntity();
            if (attacker instanceof OrcEntity || attacker instanceof SalamanderEntity other && other.isOrcBound()) {
                return false;
            }
            // Ferir o demonio enfurece o Orc ligado a ele.
            OrcEntity master = getOrcMaster();
            if (master != null && attacker instanceof LivingEntity living) {
                master.setLastHurtByMob(living);
            }
        }
        return super.hurtServer(level, source, amount);
    }

    private boolean isAlly(LivingEntity other) {
        return other instanceof SummonableDemon demon && this.ownerUUID != null
                && this.ownerUUID.equals(demon.getOwnerUUID());
    }

    private static class SalamanderFlameGoal extends Goal {
        private final SalamanderEntity salamander;

        public SalamanderFlameGoal(SalamanderEntity salamander) {
            this.salamander = salamander;
        }

        @Override
        public boolean canUse() {
            LivingEntity target = salamander.getTarget();
            if (!salamander.canShootFlames() || target == null || !target.isAlive() || salamander.flameCooldown > 0) {
                return false;
            }
            double distSq = salamander.distanceToSqr(target);
            return distSq >= 9.0D && distSq <= 144.0D && salamander.hasLineOfSight(target);
        }

        @Override
        public void start() {
            LivingEntity target = salamander.getTarget();
            if (target != null && salamander.level() instanceof ServerLevel serverLevel) {
                Vec3 dir = new Vec3(
                        target.getX() - salamander.getX(),
                        target.getY(0.5D) - salamander.getEyeY(),
                        target.getZ() - salamander.getZ()
                ).normalize();

                SmallFireball fireball = new SmallFireball(
                        serverLevel,
                        salamander,
                        dir
                );
                fireball.setPos(
                        salamander.getX() + dir.x * 0.6D,
                        salamander.getEyeY(),
                        salamander.getZ() + dir.z * 0.6D
                );
                serverLevel.addFreshEntity(fireball);
                serverLevel.playSound(null, salamander.blockPosition(), SoundEvents.BLAZE_SHOOT, SoundSource.NEUTRAL, 0.7F, 1.35F);
                salamander.flameCooldown = 60;
            }
        }
    }

    private static class FollowSummonerGoal extends Goal {
        private final SalamanderEntity salamander;
        private final double speedModifier;
        private final float stopDistance;
        private final float teleportDistance;

        public FollowSummonerGoal(SalamanderEntity salamander, double speed, float stopDist, float teleportDist) {
            this.salamander = salamander;
            this.speedModifier = speed;
            this.stopDistance = stopDist;
            this.teleportDistance = teleportDist;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!salamander.isTamed() || salamander.isStaying() || salamander.getTarget() != null) {
                return false;
            }
            ServerPlayer owner = salamander.getServerOwner();
            return owner != null && owner.level() == salamander.level()
                    && salamander.distanceToSqr(owner) > (stopDistance * stopDistance);
        }

        @Override
        public void tick() {
            ServerPlayer owner = salamander.getServerOwner();
            if (owner == null) return;

            double distSq = salamander.distanceToSqr(owner);
            if (distSq > (teleportDistance * teleportDistance)) {
                salamander.teleportTo(owner.getX() + 1.0D, owner.getY(), owner.getZ() + 1.0D);
                salamander.getNavigation().stop();
            } else {
                salamander.getNavigation().moveTo(owner, speedModifier);
            }
        }
    }

    private static class FollowOrcGoal extends Goal {
        private final SalamanderEntity demon;

        FollowOrcGoal(SalamanderEntity demon) {
            this.demon = demon;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            OrcEntity orc = demon.getOrcMaster();
            return orc != null && demon.getTarget() == null && demon.distanceToSqr(orc) > 12.0D;
        }

        @Override
        public void tick() {
            OrcEntity orc = demon.getOrcMaster();
            if (orc == null) return;
            if (demon.distanceToSqr(orc) > 400.0D) {
                demon.teleportTo(orc.getX() + 1.0D, orc.getY(), orc.getZ() + 1.0D);
                demon.getNavigation().stop();
            } else {
                demon.getNavigation().moveTo(orc, 1.1D);
            }
        }
    }

    private static class DefendOrcGoal extends Goal {
        private final SalamanderEntity demon;
        @Nullable
        private LivingEntity target;

        DefendOrcGoal(SalamanderEntity demon) {
            this.demon = demon;
            this.setFlags(EnumSet.of(Flag.TARGET));
        }

        @Override
        public boolean canUse() {
            OrcEntity orc = demon.getOrcMaster();
            if (orc == null) return false;
            LivingEntity enemy = orc.getTarget() != null ? orc.getTarget() : orc.getLastHurtByMob();
            if (enemy == null || !enemy.isAlive() || enemy == demon || enemy == orc) return false;
            this.target = enemy;
            return true;
        }

        @Override
        public void start() {
            demon.setTarget(this.target);
            super.start();
        }
    }

    private static class DefendSummonerGoal extends Goal {
        private final SalamanderEntity salamander;
        @Nullable
        private LivingEntity target;

        public DefendSummonerGoal(SalamanderEntity salamander) {
            this.salamander = salamander;
            this.setFlags(EnumSet.of(Flag.TARGET));
        }

        @Override
        public boolean canUse() {
            ServerPlayer owner = salamander.getServerOwner();
            if (owner == null || salamander.isStaying()) return false;

            LivingEntity attacker = owner.getLastHurtByMob();
            if (attacker != null && attacker.isAlive() && attacker != salamander && !salamander.isAlly(attacker)) {
                this.target = attacker;
                return true;
            }
            LivingEntity victim = owner.getLastHurtMob();
            if (victim != null && victim.isAlive() && victim != salamander && !salamander.isAlly(victim)) {
                this.target = victim;
                return true;
            }
            return false;
        }

        @Override
        public void start() {
            salamander.setTarget(this.target);
            super.start();
        }
    }
}
