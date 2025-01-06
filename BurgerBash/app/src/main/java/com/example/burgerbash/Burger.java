package com.example.burgerbash;

import android.graphics.Bitmap;

public class Burger extends Projectile {
    // Constructor
    public Burger(int xIn, int yIn, Bitmap bitmap) {
        super(xIn, yIn, 300, 3, bitmap); // Speed: 15, Damage: 1
    }
}
