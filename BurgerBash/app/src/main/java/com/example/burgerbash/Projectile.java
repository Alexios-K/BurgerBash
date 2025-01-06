package com.example.burgerbash;

import android.graphics.Bitmap;
import android.graphics.Canvas;

public class Projectile extends GameObject {
    // Additional fields for Projectile
    protected int velocity;
    protected int damage;

    // Constructor
    public Projectile(int xIn, int yIn, int velocity, int damage, Bitmap bitmap) {
        super(xIn, yIn);
        this.velocity = velocity;
        this.damage = damage;
        this.map = bitmap;
    }

    // Update method to move the projectile
    @Override
    public void update() {
        // Call the contact method to check for collision
        GameObject touchingObject = contact();

        // Check if the collided object is an Enemy
        if (touchingObject instanceof Enemy && isAlive) {
            Enemy enemy = (Enemy) touchingObject;
            // Subtract the projectile's damage from the enemy's health
            enemy.takeDamage(damage);

            // Remove the projectile after hitting the enemy
            isAlive = false;

        }
        if(y < -5){
            isAlive = false;
        }

        // Additional logic for moving the projectile, etc., can be added here

        y-= (int)(velocity*deltaTime);
    }

    // Getters for velocity and damage
    public int getVelocity() {
        return velocity;
    }

    public int getDamage() {
        return damage;
    }
}