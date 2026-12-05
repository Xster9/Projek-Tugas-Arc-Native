package com.ridwanxster.porjektugas.archero.levels;

import com.ridwanxster.porjektugas.archero.entities.Obstacle;
import java.util.ArrayList;
import java.util.List;

public final class RoomManager {
    public int stage=1;
    public int room=1;
    public boolean doorOpen;
    public RoomData current=new RoomData(1);
    public RoomData load(int number,float width,float height){
        room=Math.max(1,Math.min(10,number));current=new RoomData(room);doorOpen=false;
        float cx=width*.5f,cy=height*.51f,w=width*.20f,h=height*.045f;
        if(current.type==RoomData.Type.COMBAT){
            switch(room%4){
                case 0: current.obstacles.add(new Obstacle(cx-w*1.6f,cy-h,cx-w*.55f,cy+h,Obstacle.Type.STONE));current.obstacles.add(new Obstacle(cx+w*.55f,cy-h,cx+w*1.6f,cy+h,Obstacle.Type.WATER));current.obstacles.add(new Obstacle(cx-w*.25f,cy+h*2.3f,cx+w*.25f,cy+h*3.3f,Obstacle.Type.CRATE));break;
                case 1: current.obstacles.add(new Obstacle(cx-w,cy-h*2.5f,cx+w,cy-h,Obstacle.Type.STONE));current.obstacles.add(new Obstacle(cx-w,cy+h,cx+w,cy+h*2.5f,Obstacle.Type.WATER));break;
                case 2: current.obstacles.add(new Obstacle(cx-w*1.7f,cy-h*1.5f,cx-w*.7f,cy+h*1.5f,Obstacle.Type.WATER));current.obstacles.add(new Obstacle(cx+w*.7f,cy-h*1.5f,cx+w*1.7f,cy+h*1.5f,Obstacle.Type.STONE));current.obstacles.add(new Obstacle(cx-w*.3f,cy-h*3.2f,cx+w*.3f,cy-h*2.2f,Obstacle.Type.CRATE));break;
                default: current.obstacles.add(new Obstacle(cx-w*.5f,cy-h*2,cx+w*.5f,cy-h*.5f,Obstacle.Type.STONE));current.obstacles.add(new Obstacle(cx-w*1.5f,cy+h*.7f,cx-w*.5f,cy+h*2.2f,Obstacle.Type.WATER));current.obstacles.add(new Obstacle(cx+w*.5f,cy+h*.7f,cx+w*1.5f,cy+h*2.2f,Obstacle.Type.STONE));current.obstacles.add(new Obstacle(cx-w*.25f,cy+h*3f,cx+w*.25f,cy+h*4f,Obstacle.Type.CRATE));
            }
        }
        return current;
    }
    public boolean advance(){if(room>=10){stage++;room=1;}else room++;doorOpen=false;return room==1&&stage>1;}
    public List<Obstacle> obstacles(){return current.obstacles;}
}
