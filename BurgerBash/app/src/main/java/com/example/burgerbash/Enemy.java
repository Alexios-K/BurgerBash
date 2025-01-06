package com.example.burgerbash;

import android.graphics.Bitmap;

public abstract class Enemy extends GameObject {
    protected int health;
    private GameView gameView;
    protected int speedX;
    protected int speedY;

    protected Enemy(int x, int y, Bitmap image, int health, GameView gameView) {
        super(x,y, image);
        this.health = health;
        this.gameView = gameView;
    }

    // getters
    public int getHealth() {
        return health;
    }

    // Modifying or getting positions is in a int array format
    public int[] getPos() {
        return new int[]{x, y};
    }

    public void setPos(int[] Pos) {
            this.x = Pos[0];
            this.y = Pos[1];
    }

    // Damage Modification
    public void takeDamage(int amount) {
        health -= amount;
        gameView.playEatingSound();
        if (health <= 0) {
            isAlive = false;
            gameView.playPoppingSound();
            score++;
        }
    }
    public void heal(int amount) {
        health += amount;
    }

    // for updating each enemy's movement, should be called every frame update
    @Override
    public  void  update(){
        x += (int)(speedX*deltaTime);
        y += (int)(speedY*deltaTime);

    }


}
