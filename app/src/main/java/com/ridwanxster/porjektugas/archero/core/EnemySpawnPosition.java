package com.ridwanxster.porjektugas.archero.core;

import java.util.List;
import java.util.Random;

public final class EnemySpawnPosition {
    private static final int RANDOM_ATTEMPTS = 128;
    private static final float CLEARANCE = 8f;

    private EnemySpawnPosition() {}

    public static Vector2D find(float left, float top, float right, float bottom, float radius, List<ObstacleArea> obstacles, List<Vector2D> occupiedPositions, List<Float> occupiedRadii, Random random) {
        float width = right - left;
        float height = bottom - top;
        if (width < radius * 2f || height < radius * 2f) return null;
        for (int i = 0; i < RANDOM_ATTEMPTS; i++) {
            float x = left + radius + random.nextFloat() * (width - radius * 2f);
            float y = top + radius + random.nextFloat() * (height - radius * 2f);
            if (isValid(x, y, radius, obstacles, occupiedPositions, occupiedRadii)) return new Vector2D(x, y);
        }
        float step = Math.max(24f, radius * 2f + CLEARANCE);
        for (float y = top + radius; y <= bottom - radius; y += step) {
            for (float x = left + radius; x <= right - radius; x += step) {
                if (isValid(x, y, radius, obstacles, occupiedPositions, occupiedRadii)) return new Vector2D(x, y);
            }
        }
        return null;
    }

    private static boolean isValid(float x, float y, float radius, List<ObstacleArea> obstacles, List<Vector2D> occupiedPositions, List<Float> occupiedRadii) {
        for (ObstacleArea obstacle : obstacles) {
            if (!obstacle.blocksMovement) continue;
            float nearestX = Math.max(obstacle.left, Math.min(x, obstacle.right));
            float nearestY = Math.max(obstacle.top, Math.min(y, obstacle.bottom));
            float dx = x - nearestX;
            float dy = y - nearestY;
            if (dx * dx + dy * dy < radius * radius) return false;
        }
        for (int i = 0; i < occupiedPositions.size(); i++) {
            Vector2D other = occupiedPositions.get(i);
            float minDistance = radius + occupiedRadii.get(i) + CLEARANCE;
            float dx = x - other.x;
            float dy = y - other.y;
            if (dx * dx + dy * dy < minDistance * minDistance) return false;
        }
        return true;
    }

    public static final class ObstacleArea {
        public final float left;
        public final float top;
        public final float right;
        public final float bottom;
        public final boolean blocksMovement;

        public ObstacleArea(float left, float top, float right, float bottom, boolean blocksMovement) {
            this.left = left;
            this.top = top;
            this.right = right;
            this.bottom = bottom;
            this.blocksMovement = blocksMovement;
        }
    }
}
