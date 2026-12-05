package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.ridwanxster.porjektugas.archero.core.Vector2D;

public final class ExpOrb {
    public final Vector2D position = new Vector2D();
    public boolean active = true;
    public final float value;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    public ExpOrb(float x,float y,float value){position.set(x,y);this.value=value;}
    public void update(float dt, Player player, boolean attract, float speed) { if(!active||!attract)return; Vector2D dir=Vector2D.subtract(player.position,position); float distance=dir.length(); if(distance<player.radius+12){active=false;player.experience+=value;return;} dir.normalize(); position.x+=dir.x*speed*dt;position.y+=dir.y*speed*dt; }
    public void draw(Canvas canvas){paint.setColor(0xff63e8ec);canvas.drawCircle(position.x,position.y,7f,paint);paint.setColor(0x887dfaff);canvas.drawCircle(position.x,position.y,12f,paint);}
}
