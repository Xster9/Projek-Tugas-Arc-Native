package com.ridwanxster.porjektugas.archero.core;

import android.graphics.Canvas;
import android.view.SurfaceHolder;

public final class GameThread extends Thread {
    private static final long FRAME_NANOS = 1_000_000_000L / 60L;
    private final SurfaceHolder holder;
    private final GameLoop gameLoop;
    private volatile boolean running;

    public GameThread(SurfaceHolder holder, GameLoop gameLoop) { this.holder = holder; this.gameLoop = gameLoop; }
    public void requestStop() { running = false; interrupt(); }

    @Override
    public void run() {
        running = true;
        long previous = System.nanoTime();
        while (running) {
            long frameStart = System.nanoTime();
            float deltaTime = Math.min((frameStart - previous) / 1_000_000_000f, 0.05f);
            previous = frameStart;
            Canvas canvas = null;
            try {
                if (holder.getSurface().isValid()) {
                    canvas = holder.lockCanvas();
                    if (canvas != null) {
                        gameLoop.update(deltaTime);
                        gameLoop.draw(canvas);
                    }
                }
            } catch (IllegalArgumentException ignored) {
                running = false;
            } finally {
                if (canvas != null) {
                    try { holder.unlockCanvasAndPost(canvas); } catch (IllegalArgumentException ignored) { running = false; }
                }
            }
            long remaining = FRAME_NANOS - (System.nanoTime() - frameStart);
            if (remaining > 0) {
                try { Thread.sleep(remaining / 1_000_000L, (int) (remaining % 1_000_000L)); }
                catch (InterruptedException ignored) { if (!running) return; }
            }
        }
    }
}
