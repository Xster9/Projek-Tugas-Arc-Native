package com.ridwanxster.porjektugas.archero.skills;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class SkillManager {
    private final Map<SkillType, Integer> levels = new EnumMap<>(SkillType.class);
    private final Random random = new Random();

    public List<SkillType> drawChoices() {
        List<SkillType> available = new ArrayList<>();
        Collections.addAll(available, SkillType.values());
        Collections.shuffle(available, random);
        return new ArrayList<>(available.subList(0, 3));
    }
    public int level(SkillType type) { Integer value = levels.get(type); return value == null ? 0 : value; }
    public int add(SkillType type) { int value = level(type) + 1; levels.put(type, value); return value; }
    public boolean has(SkillType type) { return level(type) > 0; }
    public float damageMultiplier() { return (float) Math.pow(1.25, level(SkillType.ATK_DMG_BOOST)); }
    public float speedMultiplier() { return (float) Math.pow(1.25, level(SkillType.ATK_SPEED_BOOST)); }
    public Map<SkillType, Integer> snapshot() { return Collections.unmodifiableMap(levels); }
    public void clear() { levels.clear(); }
}
