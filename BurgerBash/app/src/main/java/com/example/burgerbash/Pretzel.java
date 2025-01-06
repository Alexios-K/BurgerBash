package com.example.burgerbash;

import android.graphics.Bitmap;

public class Pretzel extends Projectile {
    // Constructor
    public Pretzel(int xIn, int yIn, Bitmap bitmap) {
        super(xIn, yIn, 600, 2, bitmap); // Speed: 10, Damage: 2
    }
}

