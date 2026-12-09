package com.Krakovia_Server.data;

import com.Krakovia_Server.game.entity.character.Character;
import io.netty.channel.ChannelId;

import java.awt.geom.Point2D;

public class DataBase {

    public boolean login(int accountId, long accountTicket) {
        return true;
    }

    public byte getMapId(int accountId) {
        return 1;
    }

    public Character getCharacter(int accountId, long characterId, ChannelId channelId) {
        var character = new Character(accountId, characterId, channelId);
        character.setDirection((byte) 1);
        character.setSpeed((short) 100);
        character.setPosition(new Point2D.Float(32, 7 * 32));
        character.setRespawnPoint(6, 6, 1);
        character.setVisible(true);
        character.setHp(100);
        character.setMaxHp(100);
        return character;
    }
}
