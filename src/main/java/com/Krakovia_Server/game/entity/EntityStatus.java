package com.Krakovia_Server.game.entity;


public enum EntityStatus {
    PASSIVE(1),
    HUNTING(2),
    DEAD(3),
    RELOADING(4),
    ATTENTION(5);
    
    private final int value;

    EntityStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static EntityStatus fromValue(int value) {
        for (EntityStatus EntityStatus : values()) {
            if (EntityStatus.getValue() == value) {
                return EntityStatus;
            }
        }
        System.err.println("EntityStatus: " + value + " not found");
        return EntityStatus.PASSIVE;
    }

}
