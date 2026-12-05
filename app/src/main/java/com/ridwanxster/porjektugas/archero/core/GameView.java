package com.ridwanxster.porjektugas.archero.core;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

public final class GameView extends SurfaceView implements SurfaceHolder.Callback {
    private final GameLoop gameLoop;
    private GameThread gameThread;
    private boolean surfaceReady;

    public GameView(Context context){super(context);gameLoop=new GameLoop(context);init();}
    public GameView(Context context,AttributeSet attrs){super(context,attrs);gameLoop=new GameLoop(context);init();}
    private void init(){getHolder().addCallback(this);setFocusable(true);setKeepScreenOn(true);}
    @Override public void surfaceCreated(SurfaceHolder holder){surfaceReady=true;gameLoop.resize(getWidth(),getHeight());startThread();}
    @Override public void surfaceChanged(SurfaceHolder holder,int format,int width,int height){gameLoop.resize(width,height);}
    @Override public void surfaceDestroyed(SurfaceHolder holder){surfaceReady=false;stopThread();}
    public void resumeGame(){if(surfaceReady)startThread();}
    public void pauseGame(){stopThread();}
    private synchronized void startThread(){if(!surfaceReady||gameThread!=null&&gameThread.isAlive())return;gameThread=new GameThread(getHolder(),gameLoop);gameThread.start();}
    private synchronized void stopThread(){if(gameThread==null)return;GameThread old=gameThread;gameThread=null;old.requestStop();try{old.join(500);}catch(InterruptedException e){Thread.currentThread().interrupt();}}
    @Override public boolean onTouchEvent(MotionEvent event){boolean handled=gameLoop.onTouch(event);if(event.getActionMasked()==MotionEvent.ACTION_UP)performClick();return handled||super.onTouchEvent(event);}
    @Override public boolean performClick(){super.performClick();return true;}
}
