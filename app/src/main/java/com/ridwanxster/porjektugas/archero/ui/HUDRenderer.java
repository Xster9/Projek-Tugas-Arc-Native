package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.ridwanxster.porjektugas.archero.entities.Enemy;
import com.ridwanxster.porjektugas.archero.entities.Player;

public final class HUDRenderer {
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    public void draw(Canvas canvas,float width,float height,Player player,int stage,int room,float exp,float expNeeded,Enemy target,Enemy boss){
        float margin=width*.07f;
        paint.setColor(0xcc162630);canvas.drawRoundRect(margin,20,width-margin,35,9,9,paint);paint.setColor(0xff62d9d2);canvas.drawRoundRect(margin,20,margin+(width-2*margin)*Math.min(1,exp/expNeeded),35,9,9,paint);
        paint.setColor(0xfff7f0df);paint.setTextSize(width*.047f);paint.setTypeface(android.graphics.Typeface.create("sans-serif",android.graphics.Typeface.BOLD));canvas.drawText("STAGE "+stage+"   ROOM "+room,width*.5f,62,paint);
        float hpw=width*.42f;paint.setColor(0xff371f2a);canvas.drawRoundRect(margin,height-35,margin+hpw,height-24,6,6,paint);paint.setColor(0xff66d58a);canvas.drawRoundRect(margin,height-35,margin+hpw*player.health/player.maxHealth,height-24,6,6,paint);
        if(target!=null&&target.alive){paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(3);paint.setColor(0xffff3d4d);canvas.drawCircle(target.position.x,target.position.y+target.radius*.78f,target.radius*.52f,paint);paint.setStyle(Paint.Style.FILL);}
        if(boss!=null&&boss.alive){float left=width*.12f,right=width*.88f;paint.setColor(0xff381e25);canvas.drawRoundRect(left,82,right,99,8,8,paint);paint.setColor(0xffdf4e58);canvas.drawRoundRect(left,82,left+(right-left)*Math.max(0,boss.health/boss.maxHealth),99,8,8,paint);paint.setTextAlign(Paint.Align.CENTER);paint.setTextSize(13);paint.setColor(0xffffe5c0);canvas.drawText("GOLEM",width*.5f,77,paint);paint.setTextAlign(Paint.Align.LEFT);}
    }
}
