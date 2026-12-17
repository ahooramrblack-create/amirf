package com.mrblack.antihit;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

/**
 * Client-side evasive movement. This cannot cancel damage already accepted by a server.
 */
public class AntiHit extends Module {
    private int cooldown = 0;
    private int side = 1;

    public AntiHit() {
        super(Categories.Combat, "mrblack-anti-hit", "Automatically strafes away from nearby players to make melee hits harder.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.world == null) return;
        if (cooldown > 0) cooldown--;

        PlayerEntity attacker = null;
        double best = 3.8 * 3.8;
        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player || p.isRemoved() || p.isSpectator() || !p.isAlive()) continue;
            double d = mc.player.squaredDistanceTo(p);
            if (d < best) {
                best = d;
                attacker = p;
            }
        }
        if (attacker == null || cooldown > 0) return;

        // Move diagonally backward relative to the closest player.
        Vec3d away = new Vec3d(mc.player.getX() - attacker.getX(), 0, mc.player.getZ() - attacker.getZ());
        away = new Vec3d(away.x, 0, away.z);
        if (away.lengthSquared() < 1.0E-6) return;
        away = away.normalize();
        Vec3d perpendicular = new Vec3d(-away.z, 0, away.x).multiply(side);
        side = -side;

        Vec3d dodge = away.multiply(0.42).add(perpendicular.multiply(0.48)).normalize().multiply(0.42);
        Vec3d current = mc.player.getVelocity();
        mc.player.setVelocity(current.x * 0.25 + dodge.x, current.y, current.z * 0.25 + dodge.z);
        cooldown = 3;
    }
}
