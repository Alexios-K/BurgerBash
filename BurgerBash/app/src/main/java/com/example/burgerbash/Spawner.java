package com.example.burgerbash;

import android.graphics.Canvas;

import androidx.annotation.NonNull;

public class Spawner extends GameObject {

    private double enemySpeedMultiplier;
    private double spawnDelay;  // Time between updates
    private double timeSinceUpdate;

    private GameView gameView;


    public Spawner(int enemySpeedMultiplier, int spawnDelay, GameView gameView) {
        super();
        this.enemySpeedMultiplier = enemySpeedMultiplier;
        this.spawnDelay = spawnDelay;
        this.gameView = gameView;
        this.timeSinceUpdate = 0;
    }

    public void update(){
        if(timeSinceUpdate >= spawnDelay){
            FatChild fatChild = new FatChild((int) (Math.random() * 800)+100, 1, gameView.child, gameView.getWidth(), gameView.getHeight(), gameView);
            fatChild.speedX *= enemySpeedMultiplier;
            fatChild.speedY *= enemySpeedMultiplier;
            if(score > 25){
                AverageChild averageChild = new AverageChild((int) (Math.random() * 800)+100, 1, gameView.avgchild, gameView.getWidth(), gameView.getHeight(), gameView);
                averageChild.speedX *= enemySpeedMultiplier;
                averageChild.speedY *= enemySpeedMultiplier;
            }
            if(score > 50){
                SkinnyChild skinnyChild = new SkinnyChild((int) (Math.random() * 800)+100, 1, gameView.skinnyChild, gameView.getWidth(), gameView.getHeight(), gameView);
                skinnyChild.speedX *= enemySpeedMultiplier;
                skinnyChild.speedY *= enemySpeedMultiplier;

            }

            timeSinceUpdate = 0;
        }
        timeSinceUpdate += deltaTime;

    }

    public void setEnemySpeedMultiplier(double enemySpeedMultiplier) {
        this.enemySpeedMultiplier = enemySpeedMultiplier;
    }

    public double getEnemySpeedMultiplier() {
        return this.enemySpeedMultiplier;
    }

    public void setSpawnDelay(double spawnDelay) {
        this.spawnDelay = spawnDelay;
    }

    @Override
    public void draw(@NonNull Canvas canvas) {}

}
