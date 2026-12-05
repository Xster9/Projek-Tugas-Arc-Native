package com.ridwanxster.porjektugas.archero.levels;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public final class Door {
    public final RectF bounds=new RectF();
    public boolean open;
    private float animation;
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    public void layout(float centerX,float top,float width,float height){bounds.set(centerX-width/2,top-height,centerX+width/2,top+4);}
    public void update(float dt){if(open)animation=Math.min(1f,animation+dt*2f);else animation=Math.max(0f,animation-dt*2f);}
    public void draw(Canvas canvas){paint.setStyle(Paint.Style.FILL);paint.setColor(open?0xff57d6a4:0xffa1484d);RectF door=new RectF(bounds);door.inset(0,animation*bounds.height());canvas.drawRoundRect(door,7,7,paint);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(3);paint.setColor(0xffe4c995);canvas.drawRoundRect(bounds,7,7,paint);paint.setStyle(Paint.Style.FILL);}
}
