package com.ridwanxster.porjektugas.archero.entities;

import android.graphics.Canvas;
import android.graphics.Paint;

public final class FloatingDamageText {
    public float x,y,life,maxLife;
    public int amount;
    public boolean critical,active;
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    public void reset(float x,float y,int amount,boolean critical){this.x=x;this.y=y;this.amount=amount;this.critical=critical;life=maxLife=.8f;active=true;}
    public void update(float dt){life-=dt;y-=35f*dt;if(life<=0)active=false;}
    public void draw(Canvas canvas){paint.setColor(critical?0xffffd04a:0xfffaf6e8);paint.setTextAlign(Paint.Align.CENTER);paint.setTextSize(critical?26:18);paint.setTypeface(android.graphics.Typeface.create("sans-serif-condensed",android.graphics.Typeface.BOLD));paint.setAlpha((int)(255*Math.max(0,life/maxLife)));canvas.drawText(String.valueOf(amount),x,y,paint);}
}
