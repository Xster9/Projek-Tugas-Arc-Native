package com.ridwanxster.porjektugas.archero.levels;

import com.ridwanxster.porjektugas.archero.entities.Obstacle;
import java.util.ArrayList;
import java.util.List;

public final class RoomData {
    public enum Type { COMBAT, HEALER, BOSS }
    public final int number;
    public final Type type;
    public final List<Obstacle> obstacles=new ArrayList<>();
    public RoomData(int number){this.number=number;type=number==5?Type.HEALER:number==10?Type.BOSS:Type.COMBAT;}
}
