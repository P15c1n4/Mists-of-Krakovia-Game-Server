package com.Krakovia_Server.game.tile;

import com.Krakovia_Server.utils.Utils;
import com.google.gson.Gson;

import java.io.InputStreamReader;

public class LoadTile {

    private final Gson gson;

    public LoadTile() {
        this.gson = new Gson();
    }


    public TileTemplateWrapper loadTileTemplateWrapper(String fileName) {
        InputStreamReader file = Utils.loadFileByPathAsInputStream(fileName);

        return gson.fromJson(file, TileTemplateWrapper.class);
    }
}
