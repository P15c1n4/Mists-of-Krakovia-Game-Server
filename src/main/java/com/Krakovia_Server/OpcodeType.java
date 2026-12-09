package com.Krakovia_Server;

public enum OpcodeType {
    C_LOGIN(1),
    C_MOVE(2),
    C_ATTACK(3),
    C_PING(100),
    S_PONG(101),
    S_Login(4),
    S_SPAWN_CHARACTER(5),
    S_MOVE_CHARACTER(6),
    S_DESPAWN_CHARACTER(7),
    S_SPAWN_ENEMY(8);

    private final int value;

    OpcodeType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static OpcodeType fromValue(int value) {
        for (OpcodeType opcodeType : values()) {
            if (opcodeType.getValue() == value) {
                return opcodeType;
            }
        }
        //throw new IllegalArgumentException("OpcodeType invalid: " + value);
        System.err.println("OpcodeType " + value + " not found");
        return OpcodeType.S_PONG;
    }
}