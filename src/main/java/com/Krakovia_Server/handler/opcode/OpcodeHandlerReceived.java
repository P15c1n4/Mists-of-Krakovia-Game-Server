package com.Krakovia_Server.handler.opcode;

import com.Krakovia_Server.OpcodeType;
import com.Krakovia_Server.PlayerSession;
import com.Krakovia_Server.utils.Utils;
import com.Krakovia_Server.data.DataBase;
import com.Krakovia_Server.game.entity.character.Character;
import com.Krakovia_Server.game.map.Word;
import com.Krakovia_Server.game.map.WordMap;
import com.Krakovia_Server.game.event.CharacterMoveEvent;
import com.Krakovia_Server.game.event.PlayerEnteredMapEvent;
import com.Krakovia_Server.game.event.PlayerLeaveMapEvent;
import com.Krakovia_Server.handler.ServerHandler;
import io.netty.buffer.ByteBuf;

import java.util.Map;

public class OpcodeHandlerReceived {
    private final Word WORD;
    private final DataBase dataBase;

    public OpcodeHandlerReceived(Word word){
        this.WORD = word;
        this.dataBase = new DataBase();
    }

    public void processOpcode(PlayerSession session, short opcode, ByteBuf msg) {
        OpcodeType opcodeType = OpcodeType.fromValue(opcode);
        try {
            switch (opcodeType) {
                case C_LOGIN:
                    cLogin(session, msg);
                    break;
                case C_MOVE:
                    cCharacterMove(session, msg);
                    break;
                case C_PING:
                    cPing(session, msg);
                    break;
                default:
                    System.err.println("Cant process opcode (Unknow opcode): " + opcode);
            }
        }catch(IndexOutOfBoundsException e){
            System.err.println("Cant process opcode (IndexOutOfBoundsException): " + opcode);
            System.err.println("Error: " + e.getMessage());
        }
    }
    public void disconnectLeaveMap(PlayerSession session) {
        if(session == null) return;

        byte map = session.getMapId();
        if(map <= 0) return;

        WordMap wordMap = WORD.getWordMapById(map);
        if(wordMap == null){
            System.err.println("Cant disconnect (leave map), word map not found: " + map);
            return;
        }

        wordMap.enqueueEvent(new PlayerLeaveMapEvent(session.getCharacterId()));

        Map<Long, Character> characters = wordMap.getCharacters();
        if (characters.isEmpty()) return;

        long selfId = session.getCharacterId();
        for (Character anotherCharacter : characters.values()) {
            if (anotherCharacter.getCHARACTER_ID() == selfId) continue;

            PlayerSession anotherSession = ServerHandler.sessions.get(anotherCharacter.getCHANNEL_ID());
            if (anotherSession == null) {
                System.err.println("Error to process (cCharacterMove). Session of character not found: " + anotherCharacter.getCHARACTER_ID());
                continue;
            }

            OpcodeHandlerSend.S_Despawn_Character(anotherSession, selfId);
        }
    }


    public void cLogin(PlayerSession session, ByteBuf msg){
        int accountId = msg.readInt();
        long accountTicket = msg.readLong();

        if(!dataBase.login(accountId, accountTicket)) return;

        session.setTicketId(accountTicket);
        session.setMapId(dataBase.getMapId(accountId));
        session.setCharacterId(Utils.makeLongId(0x1000L));

        Character character = dataBase.getCharacter(session.getUserId(), session.getCharacterId(), session.getChannel().id());

        WordMap wordMap = WORD.getWordMapById(session.getMapId());
        wordMap.enqueueEvent(new PlayerEnteredMapEvent(session, character));

        OpcodeHandlerSend.S_Login(session, character);

        //TODO: MUITO RUIM ISSO! TA PEGANDO LISTA DOS CHARACTER DO MAP SEM FILA SAFE DIRETO DA THERED VAI DAR RUIM!

        Map<Long, Character> characters = wordMap.getCharacters();
        if (characters.isEmpty()) return;

        long selfId = session.getCharacterId();
        for (Character anotherCharacter : characters.values()) {
            if (anotherCharacter.getCHARACTER_ID() == selfId) continue;

            PlayerSession anotherSession = ServerHandler.sessions.get(anotherCharacter.getCHANNEL_ID());
            if (anotherSession == null) {
                System.err.println("Error to process (cLogin). Session of character not found: " + anotherCharacter.getCHARACTER_ID());
                continue;

            }

            OpcodeHandlerSend.S_Spawn_Character(anotherSession, character);
            OpcodeHandlerSend.S_Spawn_Character(session, anotherCharacter);
        }

    }

    public void cPing(PlayerSession session, ByteBuf msg) {
        OpcodeHandlerSend.S_Ping(session, msg);
    }

    public void cCharacterMove(PlayerSession session, ByteBuf msg) {
        byte direction = msg.readByte();
        float x = msg.readFloat();
        float y = msg.readFloat();

        if((int) (y / 32) > 18 ||  (int) (y / 32) < 0 || (int) (x / 32) > 25 ||  (int) (x / 32) < 0 ){
            System.err.println("Error to process (cCharacterMove). Invalid pos (out of tile) Hack?");
            return;
        }

        WordMap wordMap = WORD.getWordMapById(session.getMapId());
        wordMap.enqueueEvent(new CharacterMoveEvent(session.getCharacterId(), direction, x, y));

        Map<Long, Character> characters = wordMap.getCharacters();
        if (characters.isEmpty()) return;

        long selfId = session.getCharacterId();
        for (Character anotherCharacter : characters.values()) {
            if (anotherCharacter.getCHARACTER_ID() == selfId) continue;

            PlayerSession anotherSession = ServerHandler.sessions.get(anotherCharacter.getCHANNEL_ID());
            if (anotherSession == null) {
                System.err.println("Error to process (cCharacterMove). Session of character not found: " + anotherCharacter.getCHARACTER_ID());
                continue;
            }

            OpcodeHandlerSend.S_Move_Character(anotherSession, selfId, direction, x, y);
        }
    }
}
