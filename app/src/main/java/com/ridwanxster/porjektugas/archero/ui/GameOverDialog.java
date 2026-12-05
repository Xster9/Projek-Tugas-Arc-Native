package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public final class GameOverDialog {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    public final RectF restartBounds = new RectF();
    public final RectF menuBounds = new RectF();
    public boolean visible;
    public boolean victory;
    private int stageReached;
    private int roomReached;
    private int kills;
    private float elapsedSeconds;
    private int damageTaken;

    public void setStats(int stage, int room, int kills, int damageTaken, float elapsedSeconds) {
        stageReached = stage;
        roomReached = room;
        this.kills = kills;
        this.damageTaken = damageTaken;
        this.elapsedSeconds = elapsedSeconds;
    }

    public void draw(Canvas canvas, float width, float height) {
        if (!visible) return;
        paint.setColor(0xd9001017);
        canvas.drawRect(0, 0, width, height, paint);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
        paint.setTextSize(width * .09f);
        paint.setColor(victory ? 0xffffd57c : 0xffff7770);
        canvas.drawText(victory ? "STAGE CLEAR" : "GAME OVER", width / 2, height * .35f, paint);
        paint.setTypeface(android.graphics.Typeface.DEFAULT);
        paint.setTextSize(width * .045f);
        paint.setColor(0xfff3ead7);
        canvas.drawText("STAGE " + stageReached + "  ·  ROOM " + roomReached, width / 2, height * .42f, paint);
        canvas.drawText("ENEMIES DEFEATED  " + kills, width / 2, height * .47f, paint);
        canvas.drawText("DAMAGE TAKEN  " + damageTaken, width / 2, height * .52f, paint);
        int seconds = (int) elapsedSeconds;
        canvas.drawText(String.format(java.util.Locale.US, "TIME  %02d:%02d", seconds / 60, seconds % 60), width / 2, height * .57f, paint);
        restartBounds.set(width * .22f, height * .62f, width * .78f, height * .70f);
        paint.setColor(0xff52786e);
        canvas.drawRoundRect(restartBounds, 15, 15, paint);
        paint.setColor(0xfff6efde);
        paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
        paint.setTextSize(width * .05f);
        canvas.drawText("PLAY AGAIN", width / 2, restartBounds.centerY() + width * .017f, paint);
        menuBounds.set(width * .28f, height * .735f, width * .72f, height * .795f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2f);
        paint.setColor(0xff8fa6a2);
        canvas.drawRoundRect(menuBounds, 13, 13, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0xffc9dbd7);
        paint.setTextSize(width * .042f);
        canvas.drawText("MENU", width / 2, menuBounds.centerY() + width * .014f, paint);
    }
}
