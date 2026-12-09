package com.Krakovia_Server.game.event;

import com.Krakovia_Server.PlayerSession;
import com.Krakovia_Server.game.entity.character.Character;
import com.Krakovia_Server.game.entity.enemy.Enemy;
import com.Krakovia_Server.game.map.WordMap;
import com.Krakovia_Server.handler.opcode.OpcodeHandlerSend;

public class PlayerEnteredMapEvent implements MapEvent {
    private final PlayerSession PLAYER_SESSION;
    private final Character CHARACTER;

    public PlayerEnteredMapEvent(PlayerSession session, Character character) {
        this.PLAYER_SESSION = session;
        this.CHARACTER = character;
    }

    @Override
    public void execute(WordMap wordMap) {
        wordMap.addCharacter(CHARACTER);

        for(Enemy enemy : wordMap.getEnemies().values()){
            OpcodeHandlerSend.S_Spawn_Enemy(PLAYER_SESSION, enemy);
        }


//        ArrayList<ChannelId> channelIds = new ArrayList<>();
//        for(Character character : wordMap.getCharacters().values()){
//            channelIds.add(character.getCHANNEL_ID());
//        }
//
//        for(Enemy enemy : wordMap.getEnemies().values()){
//            if(enemy == null) return;
//
//            for(ChannelId channelId : channelIds){
//                if(!ServerHandler.sessions.containsKey(channelId)) return;
//                PlayerSession anotherSession = ServerHandler.sessions.get(channelId);
//                OpcodeHandlerSend.S_Spawn_Enemy(anotherSession, ENEMY);
//            }
//
//        }
    }
}