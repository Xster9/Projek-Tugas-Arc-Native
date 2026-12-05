package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ridwanxster.porjektugas.archero.skills.SkillType;

public final class SkillCard {
    public final SkillType type;
    public final RectF bounds=new RectF();
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    public SkillCard(SkillType type){this.type=type;}
    public void draw(Canvas canvas,int currentLevel){paint.setColor(0xff273840);canvas.drawRoundRect(bounds,18,18,paint);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(3);paint.setColor(0xffd9bd7e);canvas.drawRoundRect(bounds,18,18,paint);paint.setStyle(Paint.Style.FILL);paint.setTextAlign(Paint.Align.CENTER);paint.setTypeface(android.graphics.Typeface.create("sans-serif",android.graphics.Typeface.BOLD));paint.setTextSize(bounds.width()*.105f);paint.setColor(0xffffdf9a);canvas.drawText(type.title,bounds.centerX(),bounds.top+bounds.height()*.3f,paint);paint.setTypeface(android.graphics.Typeface.DEFAULT);paint.setTextSize(bounds.width()*.078f);paint.setColor(0xffedf2e9);canvas.drawText(type.description,bounds.centerX(),bounds.top+bounds.height()*.53f,paint);paint.setColor(0xff9edbc5);canvas.drawText("STACK " +(currentLevel+1),bounds.centerX(),bounds.top+bounds.height()*.76f,paint);}
}
