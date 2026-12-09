package com.Krakovia_Server.game.entity.enemy;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

public class WrapperMapEnemy {
    private float version;

    @SerializedName("map_id")
    private byte mapId;

    @SerializedName("enemy_list")
    private Map<Short,EnemyMapModel> enemyList;

    public WrapperMapEnemy() {
    }

    public float getVersion() {
        return version;
    }

    public void setVersion(float version) {
        this.version = version;
    }

    public byte getMapId() {
        return mapId;
    }

    public void setMapId(byte mapId) {
        this.mapId = mapId;
    }

    public Map<Short, EnemyMapModel> getEnemyList() {
        return enemyList;
    }

    public void setEnemyList(Map<Short, EnemyMapModel> enemyList) {
        this.enemyList = enemyList;
    }
}
