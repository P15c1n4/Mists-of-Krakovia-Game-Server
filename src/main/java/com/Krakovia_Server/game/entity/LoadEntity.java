package com.Krakovia_Server.game.entity;

import com.Krakovia_Server.utils.Utils;
import com.Krakovia_Server.game.entity.enemy.WrapperMapEnemy;
import com.Krakovia_Server.game.entity.enemy.WrapperTemplateEnemy;
import com.google.gson.Gson;

import java.io.InputStreamReader;

public class LoadEntity {
    private final Gson gson;

    public LoadEntity() {
        this.gson = new Gson();
    }


    public WrapperMapEnemy loadWrapperMapEnemy(String fileName) {
        InputStreamReader file = Utils.loadFileByPathAsInputStream(fileName);

        return gson.fromJson(file, WrapperMapEnemy.class);
    }

    public WrapperTemplateEnemy loadWrapperTemplateEnemy(String fileName) {
        InputStreamReader file = Utils.loadFileByPathAsInputStream(fileName);

        return gson.fromJson(file, WrapperTemplateEnemy.class);
    }

}
