package com.ridwanxster.porjektugas.archero.entities;

public final class MeleeChaser extends Enemy {
    public MeleeChaser(float x, float y) { super(x, y, 70f, 22f); speed = 86f; }
    @Override public void update(float dt, Player player, GameActions actions) { moveToward(player, dt, 1f); updateAnimation(dt); updateBurn(dt); }
}
