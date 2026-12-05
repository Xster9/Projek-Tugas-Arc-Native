package com.ridwanxster.porjektugas.archero.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;

public final class LobbyScreen {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    public final RectF startBounds = new RectF();
    public final RectF[] difficultyBounds = {new RectF(), new RectF(), new RectF()};
    public int selectedDifficulty = 1;
    public boolean visible = true;
    private static final String[] DIFFICULTY_LABELS = {"EASY", "NORMAL", "HARD"};

    public void draw(Canvas canvas, float width, float height, Bitmap playerSprite, int bestStage) {
        if (!visible) return;

        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(0, 0, 0, height, 0xff173039, 0xff080f13, Shader.TileMode.CLAMP));
        canvas.drawRect(0, 0, width, height, paint);
        paint.setShader(null);

        paint.setColor(0x22ffffff);
        float step = Math.max(48f, width * .11f);
        for (float y = 0; y < height; y += step) canvas.drawRect(0, y, width, y + 1.5f, paint);
        for (float x = 0; x < width; x += step) canvas.drawRect(x, 0, x + 1.5f, height, paint);

        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        paint.setTextSize(width * .155f);
        paint.setColor(0x66000000);
        canvas.drawText("ARCHERO", width / 2f + 3f, height * .165f + 3f, paint);
        paint.setColor(0xffffd57c);
        canvas.drawText("ARCHERO", width / 2f, height * .165f, paint);

        paint.setTypeface(Typeface.DEFAULT);
        paint.setTextSize(width * .042f);
        paint.setColor(0xffbcd3d0);
        canvas.drawText("SURVIVE THE DUNGEON", width / 2f, height * .215f, paint);

        if (playerSprite != null) {
            float drawHeight = height * .17f;
            float drawWidth = drawHeight * playerSprite.getWidth() / playerSprite.getHeight();
            float cx = width / 2f, cy = height * .405f;
            paint.setColor(0x44000000);
            canvas.drawOval(cx - drawWidth * .42f, cy + drawHeight * .32f, cx + drawWidth * .42f, cy + drawHeight * .52f, paint);
            RectF destination = new RectF(cx - drawWidth / 2f, cy - drawHeight / 2f, cx + drawWidth / 2f, cy + drawHeight / 2f);
            canvas.drawBitmap(playerSprite, null, destination, paint);
        }

        paint.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        paint.setTextSize(width * .04f);
        paint.setColor(0xffffe9b4);
        if (bestStage > 1) canvas.drawText("BEST STAGE " + bestStage, width / 2f, height * .515f, paint);

        paint.setTypeface(Typeface.DEFAULT);
        paint.setTextSize(width * .033f);
        paint.setColor(0xff8ba7a3);
        canvas.drawText("DIFFICULTY", width / 2f, height * .553f, paint);

        float margin = width * .06f, gap = width * .02f;
        float buttonWidth = (width - margin * 2f - gap * 2f) / 3f;
        float top = height * .572f, bottom = height * .632f;
        for (int i = 0; i < difficultyBounds.length; i++) {
            float left = margin + i * (buttonWidth + gap);
            difficultyBounds[i].set(left, top, left + buttonWidth, bottom);
            boolean selected = i == selectedDifficulty;
            if (selected) {
                paint.setColor(0xffffd57c);
                canvas.drawRoundRect(difficultyBounds[i], 14f, 14f, paint);
                paint.setColor(0xff1b2a30);
            } else {
                paint.setColor(0x33000000);
                canvas.drawRoundRect(difficultyBounds[i], 14f, 14f, paint);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2f);
                paint.setColor(0xff4d6a68);
                canvas.drawRoundRect(difficultyBounds[i], 14f, 14f, paint);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(0xffc3d4d0);
            }
            paint.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
            paint.setTextSize(width * .037f);
            canvas.drawText(DIFFICULTY_LABELS[i], difficultyBounds[i].centerX(), difficultyBounds[i].centerY() + width * .013f, paint);
        }

        float left = width * .20f, right = width * .80f;
        startBounds.set(left, height * .665f, right, height * .755f);
        paint.setColor(0x55000000);
        canvas.drawRoundRect(startBounds.left + 3f, startBounds.top + 4f, startBounds.right + 3f, startBounds.bottom + 4f, 18f, 18f, paint);
        paint.setColor(0xff52786e);
        canvas.drawRoundRect(startBounds, 18f, 18f, paint);
        paint.setColor(0xfff6efde);
        paint.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        paint.setTextSize(width * .062f);
        canvas.drawText("START", width / 2f, startBounds.centerY() + width * .022f, paint);

        paint.setTypeface(Typeface.DEFAULT);
        paint.setTextSize(width * .036f);
        paint.setColor(0xff93a9a6);
        canvas.drawText("Drag to move  ·  Auto attack", width / 2f, height * .815f, paint);
    }
}
