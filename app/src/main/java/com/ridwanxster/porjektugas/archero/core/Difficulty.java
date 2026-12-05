package com.ridwanxster.porjektugas.archero.core;

public enum Difficulty {
    EASY("EASY", .72f, .65f, .90f, -1),
    NORMAL("NORMAL", 1f, 1f, 1f, 0),
    HARD("HARD", 1.45f, 1.35f, 1.12f, 2);

    public final String label;
    public final float healthMultiplier;
    public final float damageMultiplier;
    public final float speedMultiplier;
    public final int extraEnemies;

    Difficulty(String label, float healthMultiplier, float damageMultiplier, float speedMultiplier, int extraEnemies) {
        this.label = label;
        this.healthMultiplier = healthMultiplier;
        this.damageMultiplier = damageMultiplier;
        this.speedMultiplier = speedMultiplier;
        this.extraEnemies = extraEnemies;
    }
}
