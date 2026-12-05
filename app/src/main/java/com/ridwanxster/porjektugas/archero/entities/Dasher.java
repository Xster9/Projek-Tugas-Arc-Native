package com.ridwanxster.porjektugas.archero.entities;

import com.ridwanxster.porjektugas.archero.core.Vector2D;

public final class Dasher extends Enemy {
    private float phaseTime = .8f;
    private boolean dashing;
    private final Vector2D dashDirection = new Vector2D();
    public Dasher(float x, float y) { super(x, y, 80f, 21f); speed = 360f; damage = 13f; }
    @Override public void update(float dt, Player player, GameActions actions) {
        phaseTime -= dt;
        if (!dashing && phaseTime <= 0f) { dashDirection.set(Vector2D.subtract(player.position, position)).normalize(); velocity.set(dashDirection).scale(speed); dashing = true; phaseTime = .32f; }
        else if (dashing) { velocity.set(dashDirection).scale(speed); position.x += dashDirection.x * speed * dt; position.y += dashDirection.y * speed * dt; if (phaseTime <= 0f) { dashing = false; velocity.set(0, 0); phaseTime = 1.15f; } }
        else { velocity.set(0, 0); }
        updateAnimation(dt);
        updateBurn(dt);
    }
    @Override public void draw(android.graphics.Canvas canvas) { if (dashing && ((int)(phaseTime * 35) & 1) == 0) return; super.draw(canvas); }
}
