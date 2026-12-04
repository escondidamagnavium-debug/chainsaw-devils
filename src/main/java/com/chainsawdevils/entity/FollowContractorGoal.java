package com.chainsawdevils.entity;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.player.PlayerEntity;

import java.util.EnumSet;

/** Faz o demônio seguir o jogador que fez contrato com ele. */
public class FollowContractorGoal extends Goal {
    private final DevilEntity devil;
    private final double speed;
    private PlayerEntity owner;
    private int recalc;

    public FollowContractorGoal(DevilEntity devil, double speed) {
        this.devil = devil;
        this.speed = speed;
        this.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
    }

    @Override
    public boolean canStart() {
        PlayerEntity o = devil.getOwner();
        if (o == null || o.isSpectator()) return false;
        if (devil.squaredDistanceTo(o) < 25) return false;
        owner = o;
        return true;
    }

    @Override
    public boolean shouldContinue() {
        return owner != null && owner.isAlive() && devil.getTarget() == null
                && devil.squaredDistanceTo(owner) > 9;
    }

    @Override
    public void start() {
        recalc = 0;
    }

    @Override
    public void stop() {
        owner = null;
        devil.getNavigation().stop();
    }

    @Override
    public void tick() {
        devil.getLookControl().lookAt(owner, 10f, devil.getMaxLookPitchChange());
        if (--recalc <= 0) {
            recalc = 10;
            if (devil.squaredDistanceTo(owner) >= 24 * 24) {
                devil.refreshPositionAndAngles(owner.getX(), owner.getY(), owner.getZ(), devil.getYaw(), devil.getPitch());
                devil.getNavigation().stop();
            } else {
                devil.getNavigation().startMovingTo(owner, speed);
            }
        }
    }
}
