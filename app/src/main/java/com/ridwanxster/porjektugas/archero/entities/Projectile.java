package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.ridwanxster.porjektugas.archero.core.Vector2D;
import java.util.ArrayList;
import java.util.List;

public final class Projectile {
    public final Vector2D position = new Vector2D();
    public final Vector2D velocity = new Vector2D();
    public final List<Enemy> hitEnemies = new ArrayList<>();
    public boolean active;
    public boolean fromPlayer;
    public boolean piercing;
    public boolean blaze;
    public boolean poison;
    public float damage;
    public float radius = 7f;
    public float lifetime;
    public int ricochets;
    public int wallBounces;
    public float previousX;
    public float previousY;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public void configure(float x, float y, Vector2D direction, float speed, float damage, boolean player, boolean piercing, boolean blaze, int ricochets, int wallBounces) {
        configure(x, y, direction, speed, damage, player, piercing, blaze, false, ricochets, wallBounces);
    }

    public void configure(float x, float y, Vector2D direction, float speed, float damage, boolean player, boolean piercing, boolean blaze, boolean poison, int ricochets, int wallBounces) {
        position.set(x, y);
        previousX = x;
        previousY = y;
        velocity.set(direction).normalize().scale(speed);
        this.damage = damage;
        fromPlayer = player;
        this.piercing = piercing;
        this.blaze = blaze;
        this.poison = poison;
        this.ricochets = ricochets;
        this.wallBounces = wallBounces;
        lifetime = 4f;
        active = true;
        hitEnemies.clear();
    }

    public void update(float dt) {
        previousX = position.x;
        previousY = position.y;
        position.x += velocity.x * dt;
        position.y += velocity.y * dt;
        lifetime -= dt;
        if (lifetime <= 0f) active = false;
    }

    public void draw(Canvas canvas) {
        paint.setColor(poison ? 0xffa1e36c : fromPlayer ? 0xffffd276 : 0xffff704d);
        paint.setStyle(Paint.Style.FILL);
        float angle = (float) Math.atan2(velocity.y, velocity.x);
        canvas.save();
        canvas.rotate((float) Math.toDegrees(angle), position.x, position.y);
        canvas.drawOval(position.x - radius * 1.5f, position.y - radius * .6f, position.x + radius * 1.5f, position.y + radius * .6f, paint);
        paint.setColor(0xfffff4d2);
        canvas.drawCircle(position.x + radius * .4f, position.y, radius * .35f, paint);
        canvas.restore();
    }

    public void deactivate() {
        active = false;
        hitEnemies.clear();
        poison = false;
        blaze = false;
        piercing = false;
        ricochets = 0;
        wallBounces = 0;
    }
}
