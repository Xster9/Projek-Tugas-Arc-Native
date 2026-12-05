package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public final class HealerOverlay {
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    public boolean visible;
    public final RectF healBounds=new RectF();
    public final RectF damageBounds=new RectF();
    public void draw(Canvas canvas,float width,float height){if(!visible)return;paint.setColor(0xc9001017);canvas.drawRect(0,0,width,height,paint);paint.setTextAlign(Paint.Align.CENTER);paint.setTypeface(android.graphics.Typeface.create("sans-serif",android.graphics.Typeface.BOLD));paint.setTextSize(width*.065f);paint.setColor(0xffffe4a0);canvas.drawText("ANGEL'S BLESSING",width/2,height*.37f,paint);float left=width*.12f,right=width*.88f;healBounds.set(left,height*.45f,right,height*.55f);damageBounds.set(left,height*.59f,right,height*.69f);paint.setColor(0xff385d58);canvas.drawRoundRect(healBounds,14,14,paint);paint.setColor(0xff76543d);canvas.drawRoundRect(damageBounds,14,14,paint);paint.setColor(0xfff6f0df);paint.setTextSize(width*.045f);canvas.drawText("Restore 40% Max HP",width/2,healBounds.centerY()+width*.015f,paint);canvas.drawText("Attack Damage +20%",width/2,damageBounds.centerY()+width*.015f,paint);}
}
