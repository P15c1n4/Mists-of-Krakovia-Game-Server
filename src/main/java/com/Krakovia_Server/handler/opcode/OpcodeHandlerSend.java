package com.Krakovia_Server.handler.opcode;

import com.Krakovia_Server.PlayerSession;
import com.Krakovia_Server.game.entity.character.Character;
import com.Krakovia_Server.game.entity.enemy.Enemy;
import io.netty.buffer.ByteBuf;

import java.awt.geom.Point2D;

public class OpcodeHandlerSend {

    public static void S_Ping(PlayerSession session, ByteBuf msg) {
        session.updateLastPing();

        ByteBuf pong = session.alloc().buffer(3);
        pong.writeShort(1);

        pong.writeByte(101);
        session.sendSafe(pong);
    }

    public static void S_Login(PlayerSession session, Character character) {

        byte map = session.getMapId();
        long characterId = session.getCharacterId();
        byte direction = character.getDirection();
        short speed = character.getSpeed();

        float x = character.getPosition().x;
        float y = character.getPosition().y;

        boolean visible = character.isVisible();

        int hp = character.getHp();
        int maxHp = character.getMaxHp();

        //BYTEBUFFER TO SEND
        int totalPacketSize = 32;
        int packetSize = totalPacketSize - 2;

        ByteBuf sLogin = session.alloc().buffer(totalPacketSize);
        sLogin.writeShort(packetSize);
        sLogin.writeByte(4);

        sLogin.writeByte(map);
        sLogin.writeLong(characterId);
        sLogin.writeByte(direction);
        sLogin.writeShort(speed);
        sLogin.writeFloat(x);
        sLogin.writeFloat(y);
        sLogin.writeBoolean(visible);
        sLogin.writeInt(hp);
        sLogin.writeInt(maxHp);

        session.sendSafe(sLogin);
    }

    public static void S_Spawn_Character(PlayerSession session, Character character) {

        //BYTEBUFFER TO SEND
        int totalPacketSize = 31;
        int packetSize = totalPacketSize - 2;

        ByteBuf sSpawnCharacter = session.alloc().buffer(totalPacketSize);
        sSpawnCharacter.writeShort(packetSize);
        sSpawnCharacter.writeByte(5);

        sSpawnCharacter.writeLong(character.getCHARACTER_ID());
        sSpawnCharacter.writeByte(character.getDirection());
        sSpawnCharacter.writeShort(character.getSpeed());
        sSpawnCharacter.writeFloat(character.getPosition().x);
        sSpawnCharacter.writeFloat(character.getPosition().y);
        sSpawnCharacter.writeBoolean(character.isVisible());
        sSpawnCharacter.writeInt(character.getHp());
        sSpawnCharacter.writeInt(character.getMaxHp());

        session.sendSafe(sSpawnCharacter);
    }

    public static void S_Move_Character(PlayerSession session, long characterId, byte direction, float x, float y) {

        int totalPacketSize = 20;
        int packetSize = totalPacketSize - 2;

        ByteBuf sMoveCharacter = session.alloc().buffer(totalPacketSize);
        sMoveCharacter.writeShort(packetSize);
        sMoveCharacter.writeByte(6);

        sMoveCharacter.writeLong(characterId);
        sMoveCharacter.writeByte(direction);
        sMoveCharacter.writeFloat(x);
        sMoveCharacter.writeFloat(y);

        session.sendSafe(sMoveCharacter);
    }

    public static void S_Despawn_Character(PlayerSession session, long characterId) {
        int totalPacketSize = 11;
        int packetSize = totalPacketSize - 2;

        ByteBuf sDespawnCharacter = session.alloc().buffer(totalPacketSize);
        sDespawnCharacter.writeShort(packetSize);
        sDespawnCharacter.writeByte(7);

        sDespawnCharacter.writeLong(characterId);

        session.sendSafe(sDespawnCharacter);
    }

public static void S_Spawn_Enemy(PlayerSession session, Enemy enemy){
        int totalPacketSize = 36;
        int packetSize = totalPacketSize - 2;

        ByteBuf sSpawnEnemy = session.alloc().buffer(totalPacketSize);
        sSpawnEnemy.writeShort(packetSize);
        sSpawnEnemy.writeByte(8);

        sSpawnEnemy.writeLong(enemy.getGLOBAL_ID());
        sSpawnEnemy.writeShort(enemy.getId());
        sSpawnEnemy.writeShort(enemy.getTemplateId());
        sSpawnEnemy.writeFloat(enemy.getPosition().x);
        sSpawnEnemy.writeFloat(enemy.getPosition().y);
        sSpawnEnemy.writeByte(enemy.getDirection());
        sSpawnEnemy.writeShort(enemy.getSpeed());
        sSpawnEnemy.writeBoolean(enemy.isVisible());
        sSpawnEnemy.writeBoolean(enemy.isAlive());
        sSpawnEnemy.writeInt(enemy.getHp());
        sSpawnEnemy.writeInt(enemy.getMaxHp());

        session.sendSafe(sSpawnEnemy);
    }
}
