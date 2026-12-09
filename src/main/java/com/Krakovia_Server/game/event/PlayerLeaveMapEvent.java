package com.Krakovia_Server.game.event;

import com.Krakovia_Server.game.map.WordMap;

public class PlayerLeaveMapEvent implements MapEvent{
    private final long CHARACTER_ID;

    public PlayerLeaveMapEvent(long characterId) {
        this.CHARACTER_ID = characterId;
    }

    @Override
    public void execute(WordMap wordMap) {
        wordMap.removeCharacterById(CHARACTER_ID);
    }
}
