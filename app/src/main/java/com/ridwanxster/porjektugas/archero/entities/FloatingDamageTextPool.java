package com.ridwanxster.porjektugas.archero.entities;

import java.util.ArrayDeque;
import java.util.Deque;

public final class FloatingDamageTextPool {
    private final Deque<FloatingDamageText> free=new ArrayDeque<>();
    public FloatingDamageText acquire(float x,float y,int amount,boolean critical){FloatingDamageText t=free.pollFirst();if(t==null)t=new FloatingDamageText();t.reset(x,y,amount,critical);return t;}
    public void release(FloatingDamageText text){text.active=false;if(free.size()<96)free.offerFirst(text);}
}
