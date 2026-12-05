package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import com.ridwanxster.porjektugas.archero.core.Vector2D;

public final class VirtualJoystick {
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Vector2D origin=new Vector2D();
    private final Vector2D knob=new Vector2D();
    private final Vector2D direction=new Vector2D();
    private float radius;
    private int pointerId=-1;
    private boolean active;
    public boolean onTouch(MotionEvent event,float width,float height){
        int action=event.getActionMasked();
        if(action==MotionEvent.ACTION_DOWN){if(event.getY()<height*.48f)return false;pointerId=event.getPointerId(0);origin.set(event.getX(),event.getY());knob.set(origin);radius=Math.min(width,height)*.14f;active=true;direction.set(0,0);return true;}
        if(!active)return false;
        if(action==MotionEvent.ACTION_POINTER_UP&&event.getPointerId(event.getActionIndex())==pointerId||action==MotionEvent.ACTION_UP||action==MotionEvent.ACTION_CANCEL){active=false;pointerId=-1;direction.set(0,0);return true;}
        if(action==MotionEvent.ACTION_MOVE){int index=event.findPointerIndex(pointerId);if(index<0)return true;float dx=event.getX(index)-origin.x,dy=event.getY(index)-origin.y;float length=(float)Math.hypot(dx,dy);if(length>radius){dx*=radius/length;dy*=radius/length;}knob.set(origin.x+dx,origin.y+dy);direction.set(dx/radius,dy/radius);if(direction.length()<.12f)direction.set(0,0);else direction.normalize();return true;}
        return true;
    }
    public Vector2D direction(){return direction;}
    public boolean active(){return active;}
    public void reset(){active=false;pointerId=-1;direction.set(0,0);}
    public void draw(Canvas canvas){if(!active)return;paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(3);paint.setColor(0x99ffffff);canvas.drawCircle(origin.x,origin.y,radius,paint);paint.setStyle(Paint.Style.FILL);paint.setColor(0x448bd9d2);canvas.drawCircle(origin.x,origin.y,radius,paint);paint.setColor(0xddf4e7c8);canvas.drawCircle(knob.x,knob.y,radius*.34f,paint);paint.setStyle(Paint.Style.FILL);}
}
