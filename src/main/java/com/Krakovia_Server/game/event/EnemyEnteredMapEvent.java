package com.Krakovia_Server.game.event;

import com.Krakovia_Server.PlayerSession;
import com.Krakovia_Server.game.entity.character.Character;
import com.Krakovia_Server.game.entity.enemy.Enemy;
import com.Krakovia_Server.game.map.WordMap;
import com.Krakovia_Server.handler.ServerHandler;
import com.Krakovia_Server.handler.opcode.OpcodeHandlerSend;
import io.netty.channel.ChannelId;

public class EnemyEnteredMapEvent implements MapEvent{

    private final Enemy ENEMY;

    public EnemyEnteredMapEvent(Enemy enemy) {
        this.ENEMY = enemy;
    }

    @Override
    public void execute(WordMap wordMap) {
        wordMap.addEnemy(ENEMY);

        for(Character character : wordMap.getCharacters().values()){
            if(character == null) return;
            ChannelId channelId = character.getCHANNEL_ID();

            if(!ServerHandler.sessions.containsKey(channelId)) return;

            PlayerSession anotherSession = ServerHandler.sessions.get(channelId);
            OpcodeHandlerSend.S_Spawn_Enemy(anotherSession, ENEMY);
        }


    }
}
