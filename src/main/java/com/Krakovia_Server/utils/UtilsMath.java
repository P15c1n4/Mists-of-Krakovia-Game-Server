package com.Krakovia_Server.utils;

public class UtilsMath {


    public static float calcDistance2D(float x1, float x2, float y1, float y2){
        float deltaX = x2 - x1;
        float deltaY = y2 - y1;
        return (float) Math.sqrt((deltaX * deltaX) + (deltaY * deltaY));
    }

//    public static byte calcHuntingDirection(float playerX, float playerY, float entityX, float entityY){
//
//        float dx = playerX - entityX;
//        float dy = playerY - entityY;
//
//        boolean prioritizeX = Math.abs(dx) > Math.abs(dy);
//
//        if (prioritizeX) {
//            if (dx > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 1)) {
//                return 1;
//            } else if (dx < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 3)) {
//                return 3;
//            }
//
//            if (dy > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 0)) {
//                return 0;
//            } else if (dy < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 2)) {
//                return 2;
//            }
//        } else {
//            if (dy > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 0)) {
//                return 0;
//            } else if (dy < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 2)) {
//                return 2;
//            }
//
//            if (dx > 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 1)) {
//                return 1;
//            } else if (dx < 0 && !getGameScreen().collisionCheck.checkCollision(this, delta, 3)) {
//                return 3;
//            }
//        }
//
//        return new Random().nextInt(4);
//    }
//    }


}
