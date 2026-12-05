package com.ridwanxster.porjektugas.archero.skills;

public enum SkillType {
    MULTISHOT("Multi-shot", "Fire a second volley after 100 ms"),
    FRONT_ARROW("Front Arrow +1", "Fire two arrows in parallel"),
    DIAGONAL_ARROWS("Diagonal Arrows", "Add arrows at ±45 degrees"),
    RICOCHET("Ricochet", "Arrows bounce to up to 3 enemies"),
    BOUNCY_WALL("Bouncy Wall", "Arrows bounce off walls twice"),
    PIERCING_SHOT("Piercing Shot", "Arrows pass through enemies"),
    BLAZE("Blaze", "Burn enemies for 3 seconds"),
    POISON("Poison", "Poison enemies for 3 seconds"),
    ATK_SPEED_BOOST("Attack Speed", "+25% attack speed"),
    ATK_DMG_BOOST("Attack Damage", "+25% attack damage");

    public final String title;
    public final String description;
    SkillType(String title, String description) { this.title = title; this.description = description; }
}
