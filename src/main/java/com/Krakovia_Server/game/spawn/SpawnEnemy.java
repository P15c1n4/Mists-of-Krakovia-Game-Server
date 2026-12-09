package com.Krakovia_Server.game.spawn;

import com.Krakovia_Server.utils.Utils;
import com.Krakovia_Server.game.entity.EntityType;
import com.Krakovia_Server.game.entity.enemy.Enemy;
import com.Krakovia_Server.game.entity.enemy.EnemyMapModel;
import com.Krakovia_Server.game.entity.enemy.EnemyTemplateModel;
import com.Krakovia_Server.game.event.EnemyEnteredMapEvent;
import com.Krakovia_Server.game.map.WordMap;

import java.util.Map;

public class SpawnEnemy {
    private Map<Short, EnemyMapModel> enemyMapModels;
    private Map<Short , EnemyTemplateModel> enemyTemplateModels;

    public SpawnEnemy(Map<Short, EnemyMapModel> enemyMapModels, Map<Short , EnemyTemplateModel> enemyTemplateModels) {
        this.enemyMapModels = enemyMapModels;
        this.enemyTemplateModels = enemyTemplateModels;
    }

    public Enemy makeNewEnemy(short enemyId){
        EnemyMapModel enemyModel = enemyMapModels.get(enemyId);
        EnemyTemplateModel enemyTemplateModel = enemyTemplateModels.get(enemyModel.getTemplateId());

        long enemyGlobalId = Utils.makeLongId(0x2000L);
        float x = enemyModel.getX();
        float y = enemyModel.getY();

        var newEnemy = new Enemy(enemyGlobalId, enemyModel.getId(), enemyModel.getTemplateId(), x, y, enemyModel.getrX(), enemyModel.getrY(), enemyModel.getrMap());
        newEnemy.setDirection(enemyModel.getDirection());
        newEnemy.setHp(enemyModel.getHp());
        newEnemy.setMaxHp(enemyModel.getMaxHp());
        newEnemy.setRespawnTime(enemyModel.getRespawnTime());
        newEnemy.setRespawnPoint(enemyModel.getrX(), enemyModel.getrY(), enemyModel.getrMap());
        newEnemy.setSpeed(enemyModel.getSpeed());
        newEnemy.setVisible(enemyModel.isVisible());
        newEnemy.setAggroSize(enemyTemplateModel.getAggroSize());
        newEnemy.setAggroEndSize(enemyTemplateModel.getAggroEndSize());

        x += enemyTemplateModel.getBoxLeftX();
        y += enemyTemplateModel.getDownBoxY();

        newEnemy.setCollisionBox(x, y, enemyTemplateModel.getBoxRightX(), enemyTemplateModel.getUpBoxY());
        newEnemy.setType(EntityType.ENEMY);

        return newEnemy;
    }

    public void startSpawn(WordMap wordMap){
        if(wordMap.getTotalEnemies() > 0) return;

        for(Short enemyId : enemyMapModels.keySet()){
            Enemy newEnemy = makeNewEnemy(enemyId);

            wordMap.enqueueEvent(new EnemyEnteredMapEvent(newEnemy));
        }
    }

}
