package com.example.burgerbash;

import android.graphics.Bitmap;

public class Churro extends Projectile {
    // Constructor
    public Churro(int xIn, int yIn, Bitmap bitmap) {
        super(xIn, yIn, 900, 1, bitmap); // Speed: 5, Damage: 3
    }
}
