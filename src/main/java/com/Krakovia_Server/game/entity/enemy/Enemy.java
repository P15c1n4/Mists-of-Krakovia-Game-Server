package com.Krakovia_Server.game.entity.enemy;

import com.Krakovia_Server.game.entity.EntityType;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Enemy {

    private final long GLOBAL_ID;
    private EntityType type;
    //private
    private short id;
    private short templateId;
    private Point2D.Float position;
    private byte direction;
    private short maxMoveDistance;
    private long targetId;
    private boolean hunting;
    private short aggroSize;
    private short aggroEndSize;
    private final Point2D.Float respawnPoint;
    private byte rMap;
    private short respawnTime;
    private long deathTime;
    private short speed;
    private boolean visible;
    private boolean alive;
    private int hp;
    private int maxHp;
    private Rectangle2D.Float collisionBox;
    private HashMap<Integer, Long> skillCd;
    private Set<Integer> skillLearned;

    public Enemy(long globalId, short id, short templateId, float x, float y, float rX, float rY, byte rMap) {
        this.GLOBAL_ID = globalId;
        this.id = id;
        this.templateId = templateId;
        this.skillCd = new HashMap<>();
        this.skillLearned = new HashSet<>();
        this.position = new Point2D.Float(x,y);

        this.respawnPoint = new Point2D.Float(rX, rY);
        this.rMap = rMap;

    }


    //TODO: PASSAR VALORES EM FLOAT E USAR NOS 2.
    //TODO: TALVEZ APENAS USAR FLOAT E NÃO POINT2D ? (CLARO Q ISSO É O CERTO ARRUMA ISSO AI EU DO FUTURO!)
    // -EU DO FUTURO: PORRA NEM UMA! QUEM VAI FAZER ISSO É O PROXIMO EU -->
    // -Vo nada
    // - Já arrumei cornus, tem q arrumar o do character agora e o opcode junto e o protocolo tb e o evento !! vailá cara
    // - se é loco mó role, to fazendo a parada de mover os mobs, alias, q q seis acha; a thered do mapa deve mover os mobs tambem ou ter uma só para isso ?
    public void setPosition(float newX, float newY) {
        this.position.x = newX;
        this.position.y = newY;
        this.collisionBox.x = newX;
        this.collisionBox.y = newY;
    }

    public Point2D.Float getRespawnPoint() {
        return respawnPoint;
    }

    public void setRespawnPoint(float x, float y, byte map) {
        this.respawnPoint.x = x;
        this.respawnPoint.y = y;
        this.rMap = map;
    }

    public HashMap<Integer, Long> getSkillCd() {
        return skillCd;
    }

    public void setSkillCd(HashMap<Integer, Long> skillCd) {
        this.skillCd = skillCd;
    }


    public Point2D.Float getPosition() {
        return position;
    }

    public Set<Integer> getSkillLearned() {
        return skillLearned;
    }

    public void setSkillLearned(Set<Integer> skillLearned) {
        this.skillLearned = skillLearned;
    }

    public byte getDirection() {
        return direction;
    }

    public void setDirection(byte direction) {
        this.direction = direction;
    }

    public Rectangle2D.Float getCollisionBox() {
        return collisionBox;
    }

    public short getSpeed() {
        return speed;
    }

    public void setSpeed(short speed) {
        this.speed = speed;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public short getRespawnTime() {
        return respawnTime;
    }

    public void setRespawnTime(short respawnTime) {
        this.respawnTime = respawnTime;
    }

    public byte getRMap() {
        return rMap;
    }

    public long getGLOBAL_ID() {
        return GLOBAL_ID;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public long getDeathTime() {
        return deathTime;
    }

    public void setDeathTime(long deathTime) {
        this.deathTime = deathTime;
    }

    public void setCollisionBox(float x, float y, int width, int height) {
        this.collisionBox = new Rectangle2D.Float(x,y, width,height);
    }

    public EntityType getType() {
        return type;
    }

    public void setType(EntityType type) {
        this.type = type;
    }

    public short getId() {
        return id;
    }

    public short getTemplateId() {
        return templateId;
    }

    public short getAggroSize() {
        return aggroSize;
    }

    public void setAggroSize(short aggroSize) {
        this.aggroSize = aggroSize;
    }

    public short getAggroEndSize() {
        return aggroEndSize;
    }

    public void setAggroEndSize(short aggroEndSize) {
        this.aggroEndSize = aggroEndSize;
    }

    public long getTargetId() {
        return targetId;
    }

    public void setTargetId(long targetId) {
        this.targetId = targetId;
    }

    public short getMaxMoveDistance() {
        return maxMoveDistance;
    }

    public void setMaxMoveDistance(short maxMoveDistance) {
        this.maxMoveDistance = maxMoveDistance;
    }
}
