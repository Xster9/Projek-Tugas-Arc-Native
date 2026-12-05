package com.ridwanxster.porjektugas.archero.entities;

import com.ridwanxster.porjektugas.archero.core.Vector2D;

public final class BossGolem extends Enemy {
    private float attackTimer = 1.5f;
    private int nextSummonPercent = 70;
    public BossGolem(float x, float y) { super(x, y, 900f, 55f); speed = 35f; damage = 18f; }
    @Override public void update(float dt, Player player, GameActions actions) {
        if (position.distanceTo(player.position) > 210f) moveToward(player, dt, .7f);
        else velocity.set(0, 0);
        updateAnimation(dt);
        attackTimer -= dt;
        if (attackTimer <= 0f) {
            Vector2D direction = Vector2D.subtract(player.position, position).normalize();
            for (int i = -2; i <= 2; i++) actions.fireEnemyProjectile(position, direction.copy().rotate((float)Math.toRadians(i * 15)), damage);
            attackTimer = 2.1f;
        }
        int percent = (int)(health * 100f / maxHealth);
        if (percent <= nextSummonPercent && nextSummonPercent > 0) { actions.spawnChasers(position.x, position.y, 2); nextSummonPercent -= 30; }
        updateBurn(dt);
    }
    @Override public void draw(android.graphics.Canvas canvas) {
        float bob = animator.bob() * radius * .05f;
        float eyeShift = animator.scaleX() * radius * .07f;
        paint.setColor(0x663b1c15);
        canvas.drawOval(position.x - radius, position.y + radius * .55f, position.x + radius, position.y + radius * .95f, paint);
        paint.setColor(0xff746356);
        canvas.drawCircle(position.x, position.y - bob, radius, paint);
        paint.setColor(0xffd1a567);
        canvas.drawCircle(position.x - radius * .35f + eyeShift, position.y - radius * .1f - bob, radius * .13f, paint);
        canvas.drawCircle(position.x + radius * .35f + eyeShift, position.y - radius * .1f - bob, radius * .13f, paint);
        paint.setColor(0xff39232b);
        canvas.drawRoundRect(position.x - radius, position.y - radius - 14, position.x + radius, position.y - radius - 6, 4, 4, paint);
        paint.setColor(0xffe76c68);
        canvas.drawRoundRect(position.x - radius, position.y - radius - 14, position.x - radius + radius * 2 * Math.max(0, health / maxHealth), position.y - radius - 6, 4, 4, paint);
    }
}
