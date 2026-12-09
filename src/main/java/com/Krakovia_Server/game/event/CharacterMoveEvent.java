package com.Krakovia_Server.game.event;

import com.Krakovia_Server.game.entity.character.Character;
import com.Krakovia_Server.game.map.WordMap;

import java.awt.geom.Point2D;


public class CharacterMoveEvent implements MapEvent{
    private final Point2D.Float POSITION;
    private final long CHARACTER_ID;
    private final byte DIRECTION;

    public CharacterMoveEvent(long characterId, byte direction, float x, float y) {
        this.CHARACTER_ID = characterId;
        this.POSITION = new Point2D.Float(x,y);
        this.DIRECTION = direction;
    }

    @Override
    public void execute(WordMap wordMap) {
        Character character = wordMap.getCharacterById(CHARACTER_ID);
        if(character == null) return;

        character.setPosition(POSITION);
        character.setDirection(DIRECTION);
    }
}
