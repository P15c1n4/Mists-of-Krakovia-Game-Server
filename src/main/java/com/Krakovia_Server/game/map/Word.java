package com.Krakovia_Server.game.map;

import com.Krakovia_Server.game.entity.LoadEntity;
import com.Krakovia_Server.game.entity.enemy.WrapperMapEnemy;
import com.Krakovia_Server.game.entity.enemy.WrapperTemplateEnemy;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Word {
    private ConcurrentHashMap<Byte, WordMap> wordMap;

    private final WrapperTemplateEnemy wrapperTemplateEnemies;
    private final Map<Byte, WrapperMapEnemy> wrapperMapEnemies;

    public Word() {
        var loadEntity = new LoadEntity();
        this.wordMap = new ConcurrentHashMap<>();
        this.wrapperTemplateEnemies = loadEntity.loadWrapperTemplateEnemy("datasheet/enemy/enemy_template.json");

        this.wrapperMapEnemies = new HashMap<>();
        //TODO: TENTAR MELHORAR ISSO PARA N PRECISAR FICAR USANDO UM BANDO DE MAPA MANUAL
        var map1 = loadEntity.loadWrapperMapEnemy("datasheet/enemy/enemy_map_1.json");
        this.wrapperMapEnemies.put(map1.getMapId(), map1);
    }

    public WordMap getWordMapById(Byte wordMapId) {
        return wordMap.get(wordMapId);
    }

    public void addWordMap(byte mapId) {
        WrapperMapEnemy wrapperMapEnemy = wrapperMapEnemies.get(mapId);

        if(wrapperMapEnemy.getMapId() != mapId) {
            System.err.println("Error (addWordMap): Enemy list mapId is not the same as the mapId! MAP: "
                    + mapId + " EnemyList: " + wrapperMapEnemy.getMapId());
            return;
        }

        var wordMap = new WordMap(mapId, wrapperMapEnemy.getEnemyList(), wrapperTemplateEnemies.getEnemyTemplateModels());

        this.wordMap.put(mapId, wordMap);
        new Thread(wordMap).start();
    }

    public void removeWordMapById(Byte wordMapId) {
        getWordMapById(wordMapId).stop();
        this.wordMap.remove(wordMapId);
    }
}
