package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Canvas;
import com.ridwanxster.porjektugas.archero.core.Vector2D;

public final class RangedShooter extends Enemy {
    private float aimTime;
    private float cooldown = .8f;
    private boolean aiming;
    private final Vector2D aimTarget = new Vector2D();
    private final Vector2D aimDirection = new Vector2D();

    public RangedShooter(float x, float y) { super(x, y, 62f, 20f); speed = 0f; damage = 11f; }

    @Override public void update(float dt, Player player, GameActions actions) {
        cooldown -= dt;
        if (aiming) {
            aimTime -= dt;
            if (aimTime <= 0f) {
                actions.fireEnemyProjectile(position, aimDirection, damage);
                aiming = false;
                cooldown = 1.2f;
            }
        } else if (cooldown <= 0f) {
            aiming = true;
            aimTime = 1f;
            aimTarget.set(player.position);
            aimDirection.set(Vector2D.subtract(aimTarget, position)).normalize();
        }
        Vector2D toPlayer = Vector2D.subtract(player.position, position);
        updateAnimation(dt, aiming ? aimDirection.x : toPlayer.x, false);
        updateBurn(dt);
    }

    @Override public void draw(Canvas canvas) {
        super.draw(canvas);
        if (aiming) {
            paint.setColor(0x99ff3636);
            paint.setStrokeWidth(2.5f);
            canvas.drawLine(position.x, position.y, aimTarget.x, aimTarget.y, paint);
            paint.setColor(0xffff4c52);
            canvas.drawCircle(aimTarget.x, aimTarget.y, 5f, paint);
        }
    }
}
