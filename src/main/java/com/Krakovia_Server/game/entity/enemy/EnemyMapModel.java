package com.Krakovia_Server.game.entity.enemy;

import com.google.gson.annotations.SerializedName;

public class EnemyMapModel {

    private short id;
    @SerializedName("template_id")
    private short templateId;
    private float x;
    private float y;
    private byte direction;
    private short speed;
    private int hp;
    @SerializedName("max_hp")
    private int maxHp;
    @SerializedName("respawn_time")
    private short respawnTime;
    @SerializedName("r_x")
    private float rX;
    @SerializedName("r_y")
    private float rY;
    @SerializedName("r_map")
    private byte rMap;
    private boolean visible;

    public EnemyMapModel() {
    }

    public short getId() {
        return id;
    }

    public void setId(short id) {
        this.id = id;
    }

    public short getTemplateId() {
        return templateId;
    }

    public void setTemplateId(short templateId) {
        this.templateId = templateId;
    }

    public short getSpeed() {
        return speed;
    }

    public void setSpeed(short speed) {
        this.speed = speed;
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

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public short getRespawnTime() {
        return respawnTime;
    }

    public void setRespawnTime(short respawnTime) {
        this.respawnTime = respawnTime;
    }

    public float getrX() {
        return rX;
    }

    public void setrX(float rX) {
        this.rX = rX;
    }

    public float getrY() {
        return rY;
    }

    public void setrY(float rY) {
        this.rY = rY;
    }

    public byte getrMap() {
        return rMap;
    }

    public void setrMap(byte rMap) {
        this.rMap = rMap;
    }

    public byte getDirection() {
        return direction;
    }

    public void setDirection(byte direction) {
        this.direction = direction;
    }
}
