package com.Krakovia_Server.game.entity.character;

import io.netty.channel.ChannelId;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Character {

    private final int USER_ID;
    private ChannelId CHANNEL_ID;
    private final long CHARACTER_ID;
    private Point2D.Float position;
    private byte direction;
    private short speed;
    private boolean visible;
    private int hp;
    private int maxHp;
    private final Rectangle2D.Float collisionBox;
    private int[] respawnPoint;
    private HashMap<Integer, Long> skillCd;
    private Set<Integer> skillLearned;

    public Character(int userId, long characterId, ChannelId channelId) {
        this.USER_ID = userId;
        this.CHANNEL_ID = channelId;
        this.CHARACTER_ID = characterId;
        this.skillCd = new HashMap<>();
        this.skillLearned = new HashSet<>();
        this.respawnPoint  = new int[3];
        this.collisionBox = new Rectangle2D.Float(0,0, 16,20);
    }

    public long getUSER_ID() {
        return USER_ID;
    }

    public long getCHARACTER_ID() {
        return CHARACTER_ID;
    }

    public Point2D.Float getPosition() {
        return position;
    }

    //TODO: PASSAR VALORES EM FLOAT E USAR NOS 2
    //TODO: TALVEZ APENAS USAR FLOAT E NÃO POINT2D ? (CLARO Q ISSO É O CERTO ARRUMA ISSO AI EU DO FUTURO!) -EU DO FUTURO: PORRA NEM UMA! QUEM VAI FAZER ISSO É O PROXIMO EU -->
    public void setPosition(Point2D.Float position) {
        this.position = position;
        this.collisionBox.x = (float) position.getX() + 8f;
        this.collisionBox.y = (float) position.getY();
    }

    public int[] getRespawnPoint() {
        return respawnPoint;
    }

    public void setRespawnPoint(int x,int y, int map) {
        var respawnPoint = new int[3];
        respawnPoint[0] = x;
        respawnPoint[1] = y;
        respawnPoint[2] = map;

        this.respawnPoint = respawnPoint;
    }

    public HashMap<Integer, Long> getSkillCd() {
        return skillCd;
    }

    public void setSkillCd(HashMap<Integer, Long> skillCd) {
        this.skillCd = skillCd;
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

    public ChannelId getCHANNEL_ID() {
        return CHANNEL_ID;
    }
}
