package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ridwanxster.porjektugas.archero.skills.SkillManager;
import com.ridwanxster.porjektugas.archero.skills.SkillType;
import java.util.ArrayList;
import java.util.List;

public final class SkillSelectionDialog {
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    private final List<SkillCard> cards=new ArrayList<>();
    public void show(SkillManager manager){cards.clear();for(SkillType type:manager.drawChoices())cards.add(new SkillCard(type));}
    public void draw(Canvas canvas,float width,float height,SkillManager manager){paint.setColor(0xc9001017);canvas.drawRect(0,0,width,height,paint);paint.setTextAlign(Paint.Align.CENTER);paint.setColor(0xffffe3a0);paint.setTypeface(android.graphics.Typeface.create("sans-serif",android.graphics.Typeface.BOLD));paint.setTextSize(width*.075f);canvas.drawText("LEVEL UP",width/2,height*.27f,paint);float gap=width*.035f,cardW=(width-2*gap-2*width*.06f)/3,cardH=height*.25f,y=height*.38f;for(int i=0;i<cards.size();i++){SkillCard card=cards.get(i);float x=width*.06f+i*(cardW+gap);card.bounds.set(new RectF(x,y,x+cardW,y+cardH));card.draw(canvas,manager.level(card.type));}}
    public SkillType choose(float x,float y){for(SkillCard card:cards)if(card.bounds.contains(x,y))return card.type;return null;}
    public boolean visible(){return !cards.isEmpty();}
    public void dismiss(){cards.clear();}
}
