package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ridwanxster.porjektugas.archero.core.SpriteAnimator;
import com.ridwanxster.porjektugas.archero.core.Vector2D;

public abstract class Enemy {
    public enum DotType { NONE, BURN, POISON }
    public final Vector2D position = new Vector2D();
    public final Vector2D velocity = new Vector2D();
    public float radius = 22f;
    public float health = 70f;
    public float maxHealth = 70f;
    public float speed = 75f;
    public float damage = 9f;
    public boolean alive = true;
    public float burnTime;
    public float burnTick;
    public float burnDamage;
    public float poisonTime;
    public float poisonTick;
    public float poisonDamage;
    public float lastDotDamage;
    public DotType lastDotType = DotType.NONE;
    public float contactCooldown;
    protected final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    protected final SpriteAnimator animator = new SpriteAnimator();
    private Bitmap sprite;
    private float spriteHeight = 2.6f;

    public void setSprite(Bitmap sprite) { this.sprite = sprite; }
    public void setSprite(Bitmap sprite, float heightInRadii) { this.sprite = sprite; spriteHeight = heightInRadii; }

    protected Enemy(float x, float y, float health, float radius) { position.set(x, y); this.health = health; this.maxHealth = health; this.radius = radius; }
    public abstract void update(float dt, Player player, GameActions actions);
    protected void updateAnimation(float dt) {
        updateAnimation(dt, velocity.x, velocity.length() > .5f);
    }
    protected void updateAnimation(float dt, float facingVelocityX, boolean moving) {
        animator.update(dt, facingVelocityX, 0f, moving);
    }
    protected void moveToward(Player player, float dt, float multiplier) {
        Vector2D direction = Vector2D.subtract(player.position, position).normalize();
        velocity.set(direction).scale(speed * multiplier);
        position.x += velocity.x * dt;
        position.y += velocity.y * dt;
    }
    public void applyBurn(float damagePerSecond) { burnTime = 3f; burnDamage = damagePerSecond; burnTick = .5f; }
    public void applyPoison(float damagePerSecond) { poisonTime = 3f; poisonDamage = damagePerSecond; poisonTick = .5f; }
    public void updateBurn(float dt) {
        lastDotDamage = 0f;
        lastDotType = DotType.NONE;
        if (burnTime > 0f) {
            burnTime = Math.max(0f, burnTime - dt);
            burnTick -= dt;
            if (burnTick <= 0f) { lastDotDamage += burnDamage * .5f; lastDotType = DotType.BURN; burnTick += .5f; }
        }
        if (poisonTime > 0f) {
            poisonTime = Math.max(0f, poisonTime - dt);
            poisonTick -= dt;
            if (poisonTick <= 0f) { lastDotDamage += poisonDamage * .5f; lastDotType = DotType.POISON; poisonTick += .5f; }
        }
        if (lastDotDamage > 0f) { health = Math.max(0f, health - lastDotDamage); if (health <= 0f) alive = false; }
        if (contactCooldown > 0f) contactCooldown -= dt;
    }
    public void draw(Canvas canvas) {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0x55000000);
        canvas.drawOval(position.x - radius, position.y + radius * .35f, position.x + radius, position.y + radius * .8f, paint);
        if (sprite != null) {
            float drawHeight = radius * spriteHeight;
            float drawWidth = drawHeight * sprite.getWidth() / sprite.getHeight();
            float bob = animator.bob() * radius * .07f;
            float bottom = position.y + radius * .5f - bob;
            RectF destination = new RectF(position.x - drawWidth * .5f, bottom - drawHeight, position.x + drawWidth * .5f, bottom);
            int save = canvas.save();
            canvas.scale(animator.scaleX(), 1f, position.x, position.y);
            paint.setAlpha(poisonTime > 0f ? 210 : 255);
            canvas.drawBitmap(sprite, null, destination, paint);
            paint.setAlpha(255);
            canvas.restoreToCount(save);
        } else {
            paint.setColor(poisonTime > 0f ? 0xff83b75c : burnTime > 0f ? 0xffff853b : 0xffba5a55);
            canvas.drawCircle(position.x, position.y, radius, paint);
            paint.setColor(0xff603d45);
            canvas.drawCircle(position.x, position.y, radius * .58f, paint);
        }
        float bw = radius * 2.2f;
        paint.setColor(0xff39232b);
        canvas.drawRoundRect(position.x - bw / 2, position.y - radius - 10, position.x + bw / 2, position.y - radius - 5, 3, 3, paint);
        paint.setColor(0xffe76c68);
        canvas.drawRoundRect(position.x - bw / 2, position.y - radius - 10, position.x - bw / 2 + bw * Math.max(0, health / maxHealth), position.y - radius - 5, 3, 3, paint);
    }
    public interface GameActions { void fireEnemyProjectile(Vector2D position, Vector2D direction, float damage); void spawnChasers(float x, float y, int count); }
}
