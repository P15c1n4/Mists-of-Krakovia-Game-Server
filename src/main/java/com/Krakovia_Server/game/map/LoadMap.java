package com.Krakovia_Server.game.map;

import com.Krakovia_Server.game.entity.enemy.WrapperTemplateEnemy;
import com.Krakovia_Server.game.tile.Tile;
import com.Krakovia_Server.game.tile.TileTemplateWrapper;
import com.Krakovia_Server.utils.Utils;
import com.google.gson.Gson;

import java.io.File;
import java.io.InputStreamReader;
import java.util.Map;

public class LoadMap {
    private Gson gson = new Gson();

    private Map<Byte, Tile[][]> tileMap;
    private TileTemplateWrapper tileTemplateWrapper;

    public LoadMap() {
        gson = new Gson();
        tileTemplateWrapper = loadTileTemplateWrapper();

        File[] maps = Utils.loadFilesByPathAsFile("src/main/resources/maps/");


    }

    private TileTemplateWrapper loadTileTemplateWrapper() {
        InputStreamReader file = Utils.loadFileByPathAsInputStream("datasheet/map/tile_map_template.json");

        return gson.fromJson(file, TileTemplateWrapper.class);
    }

    private void makeTileMaps(File[] files){
        for (File file : files) {
            String[] lines = Utils.getLinesFromFile(file);

            int height = lines.length - 1;

        }


    }
}
