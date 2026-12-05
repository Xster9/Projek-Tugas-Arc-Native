package com.ridwanxster.porjektugas.archero.entities;

import java.util.ArrayDeque;
import java.util.Deque;

public final class ProjectilePool {
    private final Deque<Projectile> free = new ArrayDeque<>();
    public Projectile acquire(){Projectile p=free.pollFirst();return p==null?new Projectile():p;}
    public void release(Projectile projectile){projectile.deactivate();if(free.size()<128)free.offerFirst(projectile);}
}
