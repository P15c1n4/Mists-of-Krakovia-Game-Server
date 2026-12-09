package com.Krakovia_Server.game.entity;

import com.Krakovia_Server.game.entity.enemy.Enemy;
import com.Krakovia_Server.utils.Utils;
import com.Krakovia_Server.utils.UtilsMath;

public class EnemyMove {

    public EnemyMove() {
    }

    public void enemyMove(){

    }

    private void enemyPassiveMove(Enemy enemy){
        float distanceFromRespawn = UtilsMath.calcDistance2D(enemy.getPosition().x, enemy.getRespawnPoint().x, enemy.getPosition().y, enemy.getRespawnPoint().y);
        if(distanceFromRespawn > enemy.getMaxMoveDistance()){

        }


    }

    private void enemyHunterMove(){

    }

    private void enemyResetMove(){

    }

}
