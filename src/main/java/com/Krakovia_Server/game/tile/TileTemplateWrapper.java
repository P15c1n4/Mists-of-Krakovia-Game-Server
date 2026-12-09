package com.Krakovia_Server.game.tile;

import com.google.gson.annotations.SerializedName;

import java.util.HashMap;
import java.util.Map;

public class TileTemplateWrapper {
    private float version;
    @SerializedName("tile_map_template")
    private Map<Short, Tile>  tileTemplates = new HashMap<>();

    public TileTemplateWrapper(Map<Byte, Tile> tileTemplates) {

    }

    public Map<Short, Tile> getTileTemplates() {
        return tileTemplates;
    }

    public void setTileTemplates(Map<Short, Tile> tileTemplates) {
        this.tileTemplates = tileTemplates;
    }

    public float getVersion() {
        return version;
    }

    public void setVersion(float version) {
        this.version = version;
    }
}
