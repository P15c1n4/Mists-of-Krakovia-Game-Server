package com.Krakovia_Server.game.map;

import com.Krakovia_Server.game.Skill;
import com.Krakovia_Server.game.entity.character.Character;
import com.Krakovia_Server.game.entity.enemy.*;
import com.Krakovia_Server.game.event.MapEvent;
import com.Krakovia_Server.game.spawn.SpawnEnemy;
import com.Krakovia_Server.game.tile.Tile;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

public class WordMap implements Runnable {
    private final long TICK_RATE = 50;
    private final ConcurrentLinkedQueue<MapEvent> EVENT_QUEUE;
    private boolean running;

    private final byte MAP_ID;
    private Tile[][] tileMatrix;

    private Map<Short, EnemyMapModel> enemyMapModels;
    private Map<Short , EnemyTemplateModel> enemyTemplateModels;

    private final Map<Long, Character> characters;
    private final Map<Long, Enemy> enemies;
    private final Map<Long, Skill> skillAlive;

    private final SpawnEnemy spawnEnemy;

    public WordMap(byte MAP_ID, Map<Short,EnemyMapModel> enemyMapModels, Map<Short , EnemyTemplateModel> enemyTemplateModels) {
        this.MAP_ID = MAP_ID;

        this.EVENT_QUEUE = new ConcurrentLinkedQueue<>();
        this.characters = new HashMap<>();
        this.enemies = new HashMap<>();
        this.skillAlive = new HashMap<>();

        this.enemyMapModels = enemyMapModels;
        this.enemyTemplateModels = enemyTemplateModels;

        this.spawnEnemy = new SpawnEnemy(enemyMapModels, enemyTemplateModels);
        this.spawnEnemy.startSpawn(this);

        this.running = true;
    }

    private void processEvents() {
        MapEvent event;
        while ((event = EVENT_QUEUE.poll()) != null) {
            event.execute(this);
        }
    }

    @Override
    public void run() {

        while (running) {
            long startTime = System.currentTimeMillis();

            update();

            long runTotalTime = System.currentTimeMillis() - startTime;
            long sleepTime = TICK_RATE - runTotalTime;

            if (sleepTime > 0) {
                try {
                    Thread.sleep(sleepTime);
                } catch (InterruptedException e) {
                    break;
                }
            } else {
                System.out.println("Thread LAG: Map " + MAP_ID + " (" + runTotalTime + "ms over the default " + TICK_RATE + "ms)");
            }
        }
    }
    public void stop(){
        this.running = false;
    }

    private void update(){
        processEvents();
    }

    public void enqueueEvent(MapEvent event) {
        EVENT_QUEUE.offer(event);
    }


    //TODO: VERIFICAR SE O PERSONAGEM OU SKILL OU INIMIGO JÁ EXISTE ANTES DE ADCIONAR
    public void addCharacter(Character character){
        this.characters.put(character.getCHARACTER_ID(), character);
    }

    public void addEnemy(Enemy enemy){
        this.enemies.put(enemy.getGLOBAL_ID(), enemy);
    }

    public void addSkill(Skill skill){
        this.skillAlive.put(skill.getSKILL_ID(), skill);
    }

    public void removeCharacterById(long characterId){
        if (!characters.containsKey(characterId)) {
            System.err.println("Error: Word -> (removeCharacterById). character not fund: " + characterId);
            return;
        }

        this.characters.remove(characterId);
    }

    public void removeEnemyById(long enemyId){
        if (!enemies.containsKey(enemyId)){
            System.err.println("Error: Word -> (removeEnemyById). Enemy not fund: " + enemyId);
            return;
        }

        this.enemies.remove(enemyId);
    }

    public void removeSkillById(long skillId){
        if(!skillAlive.containsKey(skillId)){
            System.err.println("Error: Word -> (removeSkillById). Skill not fund: " + skillId);
            return;
        }

        this.skillAlive.remove(skillId);
    }

    public Character getCharacterById(long characterId){
        return this.characters.get(characterId);
    }

    public Enemy getEnemyById(long enemyId){
        return enemies.get(enemyId);
    }

    public Skill getSkillById(long skillId){
        return this.skillAlive.get(skillId);
    }

    public int getTotalCharacters(){
        return this.characters.size();
    }

    public int getTotalEnemies(){
        return this.enemies.size();
    }

    public int getTotalSkillsAlive(){
        return this.skillAlive.size();
    }

    //GAME WORLD

    public byte getMAP_ID() {
        return MAP_ID;
    }

    public Map<Long, Character> getCharacters() {
        return characters;
    }

    public Map<Long, Enemy> getEnemies() {
        return enemies;
    }

    public Tile[][] getTileMatrix() {
        return tileMatrix;
    }

    public void setTileMatrix(Tile[][] tileMatrix) {
        this.tileMatrix = tileMatrix;
    }
}
