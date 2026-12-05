package com.ridwanxster.porjektugas;

import com.ridwanxster.porjektugas.archero.core.EnemySpawnPosition;
import com.ridwanxster.porjektugas.archero.core.Vector2D;
import com.ridwanxster.porjektugas.archero.entities.BossGolem;
import com.ridwanxster.porjektugas.archero.entities.Enemy;
import com.ridwanxster.porjektugas.archero.entities.MeleeChaser;
import com.ridwanxster.porjektugas.archero.entities.Obstacle;
import com.ridwanxster.porjektugas.archero.entities.Player;
import com.ridwanxster.porjektugas.archero.entities.Projectile;
import com.ridwanxster.porjektugas.archero.levels.RoomData;
import com.ridwanxster.porjektugas.archero.levels.RoomManager;
import com.ridwanxster.porjektugas.archero.skills.SkillManager;
import com.ridwanxster.porjektugas.archero.skills.SkillType;
import org.junit.Test;
import java.util.HashSet;
import java.util.List;
import static org.junit.Assert.*;

public class ExampleUnitTest {
    @Test public void vectorNormalizesAndReflects(){Vector2D v=new Vector2D(3,4).normalize();assertEquals(1f,v.length(),.0001f);v.reflect(new Vector2D(1,0));assertEquals(-.6f,v.x,.0001f);assertEquals(.8f,v.y,.0001f);}
    @Test public void skillsStackAndMultiplyStats(){SkillManager manager=new SkillManager();manager.add(SkillType.ATK_DMG_BOOST);manager.add(SkillType.ATK_DMG_BOOST);manager.add(SkillType.ATK_SPEED_BOOST);assertEquals(2,manager.level(SkillType.ATK_DMG_BOOST));assertEquals(1.5625f,manager.damageMultiplier(),.0001f);assertEquals(1.25f,manager.speedMultiplier(),.0001f);}
    @Test public void skillChoicesContainThreeDistinctSkills(){List<SkillType> choices=new SkillManager().drawChoices();assertEquals(3,choices.size());assertEquals(3,new HashSet<>(choices).size());}
    @Test public void diagonalSkillAdvertisesFortyFiveDegrees(){assertTrue(SkillType.DIAGONAL_ARROWS.description.contains("45"));}
    @Test public void projectileReuseResetsState(){Projectile projectile=new Projectile();projectile.configure(2,3,new Vector2D(1,0),100,10,true,true,true,true,3,2);projectile.hitEnemies.add(new MeleeChaser(0,0));projectile.deactivate();projectile.configure(5,6,new Vector2D(0,1),80,4,false,false,false,false,0,0);assertTrue(projectile.hitEnemies.isEmpty());assertFalse(projectile.piercing);assertFalse(projectile.poison);assertFalse(projectile.blaze);assertEquals(0,projectile.ricochets);assertEquals(5,projectile.position.x,.0001f);}
    @Test public void crateCanBeDamagedAndDestroyed(){Obstacle crate=new Obstacle(0,0,40,40,Obstacle.Type.CRATE);assertTrue(crate.blocksMovement());assertTrue(crate.blocksProjectiles());assertFalse(crate.damage(20));assertFalse(crate.destroyed);assertTrue(crate.damage(30));assertTrue(crate.destroyed);assertFalse(crate.blocksMovement());assertFalse(crate.blocksProjectiles());}
    @Test public void waterBlocksMovementButAllowsArrows(){Obstacle water=new Obstacle(0,0,40,40,Obstacle.Type.WATER);Obstacle wall=new Obstacle(0,0,40,40,Obstacle.Type.STONE);assertTrue(water.blocksMovement());assertFalse(water.blocksProjectiles());assertTrue(wall.blocksMovement());assertTrue(wall.blocksProjectiles());}
    @Test public void poisonDealsDamageAndExpires(){MeleeChaser enemy=new MeleeChaser(0,0);float initial=enemy.health;enemy.applyPoison(10);enemy.updateBurn(.5f);assertEquals(initial-5,enemy.health,.001f);assertEquals(Enemy.DotType.POISON,enemy.lastDotType);enemy.updateBurn(3);assertEquals(0,enemy.poisonTime,.001f);assertTrue(enemy.health<initial);}
    @Test public void burnAndPoisonCanRunTogether(){MeleeChaser enemy=new MeleeChaser(0,0);float initial=enemy.health;enemy.applyBurn(10);enemy.applyPoison(10);enemy.updateBurn(.5f);assertEquals(initial-10,enemy.health,.001f);}
    @Test public void roomFiveAndTenUseSpecialTypes(){assertEquals(RoomData.Type.HEALER,new RoomData(5).type);assertEquals(RoomData.Type.BOSS,new RoomData(10).type);assertEquals(RoomData.Type.COMBAT,new RoomData(9).type);}
    @Test public void combatRoomsContainDestructibleCrates(){RoomManager rooms=new RoomManager();boolean found=false;for(int room:new int[]{1,2,3,4,6,7,8,9}){RoomData data=rooms.load(room,1080,1920);for(Obstacle obstacle:data.obstacles)if(obstacle.type==Obstacle.Type.CRATE)found=true;}assertTrue(found);}
    @Test public void roomSequenceAdvancesAcrossStageBoundary(){RoomManager rooms=new RoomManager();for(int i=0;i<9;i++)assertFalse(rooms.advance());assertEquals(10,rooms.room);assertTrue(rooms.advance());assertEquals(2,rooms.stage);assertEquals(1,rooms.room);}
    @Test public void playerDamageRespectsBriefInvulnerability(){Player player=new Player();assertTrue(player.damage(20));assertFalse(player.damage(20));assertEquals(80f,player.health,.001f);}
    @Test public void playerMovementStaysInsideArenaBounds(){Player player=new Player();player.radius=10;player.position.set(100,100);player.velocity.set(-1,1);player.update(1,50,250,100,500);assertEquals(60,player.position.x,.001f);assertEquals(360,player.position.y,.001f);}
    @Test public void enemySpawnAvoidsObstaclesAndOccupiedEntities(){List<EnemySpawnPosition.ObstacleArea> obstacles=List.of(new EnemySpawnPosition.ObstacleArea(0,175,400,225,true));List<Vector2D> occupied=List.of(new Vector2D(200,350));List<Float> radii=List.of(20f);Vector2D spawn=EnemySpawnPosition.find(0,0,400,400,22f,obstacles,occupied,radii,new java.util.Random(7));assertNotNull(spawn);assertTrue(spawn.x>=22f&&spawn.x<=378f);assertTrue(spawn.y>=22f&&spawn.y<=378f);assertTrue(spawn.y+22f<=175f||spawn.y-22f>=225f);assertTrue(spawn.distanceTo(occupied.get(0))>=50f);}
    @Test public void enemySpawnReturnsNullWhenArenaIsBlocked(){List<EnemySpawnPosition.ObstacleArea> obstacles=List.of(new EnemySpawnPosition.ObstacleArea(0,0,100,100,true));assertNull(EnemySpawnPosition.find(0,0,100,100,22f,obstacles,List.of(),List.of(),new java.util.Random(1)));}
    @Test public void enemySpawnAvoidsWaterThatBlocksMovement(){List<EnemySpawnPosition.ObstacleArea> obstacles=List.of(new EnemySpawnPosition.ObstacleArea(100,100,200,200,true));Vector2D spawn=EnemySpawnPosition.find(0,0,500,500,22f,obstacles,List.of(),List.of(),new java.util.Random(3));assertNotNull(spawn);float nearestX=Math.max(100f,Math.min(spawn.x,200f));float nearestY=Math.max(100f,Math.min(spawn.y,200f));float dx=spawn.x-nearestX,dy=spawn.y-nearestY;assertTrue(dx*dx+dy*dy>=22f*22f);}
    @Test public void bossHasLargeHealthAndScaledRadius(){BossGolem boss=new BossGolem(0,0);assertEquals(900f,boss.maxHealth,.001f);assertEquals(55f,boss.radius,.001f);}
}
