package com.example.burgerbash;

import android.graphics.Bitmap;
import android.graphics.Canvas;

public class Chef extends GameObject {
    // Additional properties for the Chef
    private int speed;

    // Constructors
    public Chef(int xIn, int yIn, Bitmap bitmap) {
        super(xIn, yIn); // Initialize the base class
        this.map = bitmap; // Set the Chef's image
        this.speed = 600; // Default speed, can change based on difficulty settings?
    }

    // Method to move the Chef horizontally
    public void moveLeft() {
        x = (int)Math.max(map.getWidth()/2.0, x - speed*deltaTime); // Ensure the chef doesn't move out of bounds
    }

    public void moveRight(int screenWidth) {
        x = (int)Math.min(screenWidth - map.getWidth()/2.0, x + speed*deltaTime); // Ensure the chef doesn't move out of bounds
    }

    @Override
    public void update() {
        // No automatic updates for Chef
    }
}
