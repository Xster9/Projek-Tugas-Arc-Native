package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.ridwanxster.porjektugas.archero.core.Vector2D;
import java.util.Random;

public final class Particle {
    private static final Random RANDOM=new Random();
    private final Vector2D position=new Vector2D();
    private final Vector2D velocity=new Vector2D();
    private float life=.5f;
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    public Particle(float x,float y){position.set(x,y);float angle=RANDOM.nextFloat()*(float)(Math.PI*2);float speed=30f+RANDOM.nextFloat()*110f;velocity.set((float)Math.cos(angle)*speed,(float)Math.sin(angle)*speed);}
    public void update(float dt){position.x+=velocity.x*dt;position.y+=velocity.y*dt;life-=dt;}
    public boolean active(){return life>0;}
    public void draw(Canvas canvas){paint.setColor(0xffffbf77);paint.setAlpha((int)(255*Math.max(0,life/.5f)));canvas.drawCircle(position.x,position.y,2f+4f*Math.max(0,life/.5f),paint);}
}
