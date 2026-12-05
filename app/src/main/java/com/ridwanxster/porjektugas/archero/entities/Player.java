package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ridwanxster.porjektugas.archero.core.SpriteAnimator;
import com.ridwanxster.porjektugas.archero.core.Vector2D;

public final class Player {
    public enum State { MOVING, IDLE, ATTACKING }
    public final Vector2D position = new Vector2D();
    public final Vector2D velocity = new Vector2D();
    public float radius;
    public float maxHealth = 100f;
    public float health = 100f;
    public float baseDamage = 20f;
    public float attackInterval = 0.72f;
    public float speed = 260f;
    public float experience;
    public int level = 1;
    public State state = State.IDLE;
    public float invulnerability;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final SpriteAnimator animator = new SpriteAnimator();
    private Bitmap sprite;
    private float spriteHeight = 3f;

    public void resetAnimation() { animator.reset(); }
    public void setSprite(Bitmap sprite) { this.sprite = sprite; }
    public void setSprite(Bitmap sprite, float heightInRadii) { this.sprite = sprite; spriteHeight = heightInRadii; }

    public void update(float dt, float left, float right, float top, float bottom) {
        animator.update(dt, velocity.x, velocity.y, velocity.length() > .05f);
        position.x += velocity.x * speed * dt;
        position.y += velocity.y * speed * dt;
        position.x = Math.max(left + radius, Math.min(right - radius, position.x));
        position.y = Math.max(top + radius, Math.min(bottom - radius, position.y));
        if (invulnerability > 0f) invulnerability = Math.max(0f, invulnerability - dt);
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
            paint.setAlpha(invulnerability > 0f ? 150 : 255);
            canvas.drawBitmap(sprite, null, destination, paint);
            paint.setAlpha(255);
            canvas.restoreToCount(save);
        } else {
            paint.setColor(invulnerability > 0f ? 0xffa4f0ee : state == State.MOVING ? 0xff6bd4e8 : 0xfff2cf76);
            canvas.drawCircle(position.x, position.y, radius, paint);
            paint.setColor(0xfff8f0d8);
            canvas.drawCircle(position.x, position.y - radius * .15f, radius * .62f, paint);
            paint.setColor(0xff27333a);
            canvas.drawCircle(position.x + radius * .19f, position.y - radius * .2f, radius * .09f, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.5f);
            paint.setColor(0xffcce8dd);
            canvas.drawCircle(position.x, position.y, radius + 4f, paint);
            paint.setStyle(Paint.Style.FILL);
        }
        float barWidth = radius * 2.6f;
        paint.setColor(0xff371f2a);
        canvas.drawRoundRect(position.x - barWidth / 2, position.y - radius - 12, position.x + barWidth / 2, position.y - radius - 7, 3, 3, paint);
        paint.setColor(0xff66d58a);
        canvas.drawRoundRect(position.x - barWidth / 2, position.y - radius - 12, position.x - barWidth / 2 + barWidth * Math.max(0, health / maxHealth), position.y - radius - 7, 3, 3, paint);
    }

    public boolean damage(float amount) {
        if (invulnerability > 0f || amount <= 0f) return false;
        health = Math.max(0f, health - amount);
        invulnerability = .35f;
        return true;
    }

    public void heal(float amount) { health = Math.min(maxHealth, health + amount); }
}
