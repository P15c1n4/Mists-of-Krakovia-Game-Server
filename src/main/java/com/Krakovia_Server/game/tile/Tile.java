package com.Krakovia_Server.game.tile;

public class Tile {
    private byte id;
    private boolean solid;

    public Tile() {
    }

    public byte getId() {
        return id;
    }

    public void setId(byte id) {
        this.id = id;
    }

    public boolean isSolid() {
        return solid;
    }

    public void setSolid(boolean solid) {
        this.solid = solid;
    }
}
