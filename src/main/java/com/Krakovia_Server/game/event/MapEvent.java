package com.Krakovia_Server.game.event;

import com.Krakovia_Server.game.map.WordMap;

public interface MapEvent {
    void execute(WordMap wordMap);
}
