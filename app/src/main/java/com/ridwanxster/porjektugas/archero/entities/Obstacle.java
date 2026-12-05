package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public final class Obstacle {
    public enum Type { STONE, WATER, CRATE }
    public final RectF bounds;
    public final Type type;
    public float health;
    public final float maxHealth;
    public boolean destroyed;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public Obstacle(float left, float top, float right, float bottom, Type type) {
        bounds = new RectF(left, top, right, bottom);
        this.type = type;
        health = type == Type.CRATE ? 48f : Float.POSITIVE_INFINITY;
        maxHealth = health;
    }

    public boolean blocksMovement() { return !destroyed; }
    public boolean blocksProjectiles() { return !destroyed && type != Type.WATER; }
    public boolean damage(float amount) {
        if (destroyed || type != Type.CRATE) return false;
        health = Math.max(0f, health - amount);
        if (health <= 0f) destroyed = true;
        return destroyed;
    }

    public void draw(Canvas canvas) {
        if (destroyed) return;
        paint.setStyle(Paint.Style.FILL);
        if (type == Type.STONE) {
            paint.setColor(0xff59666b);
            canvas.drawRoundRect(bounds, 10f, 10f, paint);
            paint.setColor(0xff79878a);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(3f);
            canvas.drawRoundRect(bounds, 10f, 10f, paint);
        } else if (type == Type.WATER) {
            paint.setColor(0xff175466);
            canvas.drawRoundRect(bounds, 12f, 12f, paint);
            paint.setColor(0xff38b3b3);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(3f);
            canvas.drawRoundRect(bounds, 12f, 12f, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(0x887ee2df);
            canvas.drawLine(bounds.left + 8f, bounds.centerY(), bounds.right - 8f, bounds.centerY(), paint);
        } else {
            paint.setColor(0xff80502f);
            canvas.drawRoundRect(bounds, 7f, 7f, paint);
            paint.setColor(0xffd69a55);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(4f);
            canvas.drawRoundRect(bounds, 7f, 7f, paint);
            canvas.drawLine(bounds.left + 5f, bounds.top + 5f, bounds.right - 5f, bounds.bottom - 5f, paint);
            canvas.drawLine(bounds.right - 5f, bounds.top + 5f, bounds.left + 5f, bounds.bottom - 5f, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(0xffd9c08a);
            canvas.drawRect(bounds.centerX() - 3f, bounds.top + 3f, bounds.centerX() + 3f, bounds.bottom - 3f, paint);
            paint.setColor(0xff362620);
            canvas.drawRect(bounds.left, bounds.top - 6f, bounds.right, bounds.top - 2f, paint);
            paint.setColor(0xffe3b15e);
            canvas.drawRect(bounds.left, bounds.top - 6f, bounds.left + bounds.width() * (health / maxHealth), bounds.top - 2f, paint);
        }
        paint.setStyle(Paint.Style.FILL);
    }
}
