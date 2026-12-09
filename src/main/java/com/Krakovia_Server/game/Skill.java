package com.Krakovia_Server.game;

import java.awt.geom.Point2D;

public class Skill {

    private final long SKILL_ID;
    private long skillOwnerId;
    private long skillTargetId;
    private SkillType skillType;
    private int skillDirection;
    private Point2D skillPosition;
    private int skillSpeed;
    private boolean skillAlive;
    private long startLifeTime;
    private int lifeTime;
    private int skillDamage;


    public Skill(long SKILL_ID) {
        this.SKILL_ID = SKILL_ID;

        this.skillAlive = true;
        this.startLifeTime = System.currentTimeMillis();
    }

    public void update(){

    }


    public long getSKILL_ID() {
        return SKILL_ID;
    }

    public long getSkillOwnerId() {
        return skillOwnerId;
    }

    public void setSkillOwnerId(long skillOwnerId) {
        this.skillOwnerId = skillOwnerId;
    }

    public long getSkillTargetId() {
        return skillTargetId;
    }

    public void setSkillTargetId(long skillTargetId) {
        this.skillTargetId = skillTargetId;
    }

    public SkillType getSkillType() {
        return skillType;
    }

    public void setSkillType(SkillType skillType) {
        this.skillType = skillType;
    }

    public int getSkillDirection() {
        return skillDirection;
    }

    public void setSkillDirection(int skillDirection) {
        this.skillDirection = skillDirection;
    }

    public Point2D getSkillPosition() {
        return skillPosition;
    }

    public void setSkillPosition(Point2D skillPosition) {
        this.skillPosition = skillPosition;
    }

    public int getSkillSpeed() {
        return skillSpeed;
    }

    public void setSkillSpeed(int skillSpeed) {
        this.skillSpeed = skillSpeed;
    }

    public boolean isSkillAlive() {
        return skillAlive;
    }

    public void setSkillAlive(boolean skillAlive) {
        this.skillAlive = skillAlive;
    }

    public long getStartLifeTime() {
        return startLifeTime;
    }

    public void setStartLifeTime(long startLifeTime) {
        this.startLifeTime = startLifeTime;
    }

    public int getLifeTime() {
        return lifeTime;
    }

    public void setLifeTime(int lifeTime) {
        this.lifeTime = lifeTime;
    }

    public int getSkillDamage() {
        return skillDamage;
    }

    public void setSkillDamage(int skillDamage) {
        this.skillDamage = skillDamage;
    }
}
