package com.Krakovia_Server.game.entity.enemy;

import com.Krakovia_Server.game.entity.EntityType;
import com.google.gson.annotations.SerializedName;

public class EnemyTemplateModel {

    @SerializedName("template_id")
    private short templateId;
    @SerializedName("box_left_x")
    private byte boxLeftX;
    @SerializedName("box_right_x")
    private byte boxRightX;
    @SerializedName("up_box_y")
    private byte upBoxY;
    @SerializedName("down_box_y")
    private byte downBoxY;
    @SerializedName("aggro_size")
    private short aggroSize;
    @SerializedName("aggro_end_size")
    private short aggroEndSize;
    @SerializedName("max_move_distance")
    private short maxMoveDistance;
    private EntityType type;


    public EnemyTemplateModel() {
    }

    public short getTemplateId() {
        return templateId;
    }

    public void setTemplateId(short templateId) {
        this.templateId = templateId;
    }


    public byte getBoxLeftX() {
        return boxLeftX;
    }

    public void setBoxLeftX(byte boxLeftX) {
        this.boxLeftX = boxLeftX;
    }

    public byte getBoxRightX() {
        return boxRightX;
    }

    public void setBoxRightX(byte boxRightX) {
        this.boxRightX = boxRightX;
    }

    public byte getUpBoxY() {
        return upBoxY;
    }

    public void setUpBoxY(byte upBoxY) {
        this.upBoxY = upBoxY;
    }

    public byte getDownBoxY() {
        return downBoxY;
    }

    public void setDownBoxY(byte downBoxY) {
        this.downBoxY = downBoxY;
    }

    public EntityType getType() {
        return type;
    }

    public void setType(EntityType type) {
        this.type = type;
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

    public short getMaxMoveDistance() {
        return maxMoveDistance;
    }

    public void setMaxMoveDistance(short maxMoveDistance) {
        this.maxMoveDistance = maxMoveDistance;
    }
}
