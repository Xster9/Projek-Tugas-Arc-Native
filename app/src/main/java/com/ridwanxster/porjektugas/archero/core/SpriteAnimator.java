package com.ridwanxster.porjektugas.archero.core;

public final class SpriteAnimator {
    private static final float TURN_RATE = 14f;
    private static final float MOVE_BLEND_RATE = 9f;
    private static final float DIRECTION_THRESHOLD = .04f;
    private static final float MIN_FLIP_SCALE = .16f;

    private float facing = 1f;
    private float targetFacing = 1f;
    private float walkPhase;
    private float movingBlend;

    public void update(float dt, float velocityX, float velocityY, boolean moving) {
        if (Math.abs(velocityX) > DIRECTION_THRESHOLD) targetFacing = velocityX < 0f ? -1f : 1f;
        facing += (targetFacing - facing) * Math.min(1f, TURN_RATE * dt);
        if (Math.abs(targetFacing - facing) < .02f) facing = targetFacing;
        movingBlend += ((moving ? 1f : 0f) - movingBlend) * Math.min(1f, MOVE_BLEND_RATE * dt);
        walkPhase += dt * (5f + movingBlend * 9f);
    }

    public float scaleX() {
        if (Math.abs(facing) >= MIN_FLIP_SCALE) return facing;
        return targetFacing * MIN_FLIP_SCALE;
    }

    public float bob() {
        return (float) Math.sin(walkPhase) * movingBlend;
    }

    public void reset() {
        facing = 1f;
        targetFacing = 1f;
        walkPhase = 0f;
        movingBlend = 0f;
    }
}
