package com.example.burgerbash;

import android.graphics.Bitmap;

public class FatChild extends Enemy{
    //TODO: FIX IMAGE AND IMPLEMENT CHARACTER MOVEMENT
        private int screenWidth;
        private int screenHeight;

        public FatChild(int x, int y, Bitmap image, int screenWidth, int screenHeight, GameView gameView) {
            super(x, y, image, 2, gameView);
            this.screenWidth = screenWidth;
            this.screenHeight = screenHeight;
            this.speedX = 60;
            speedX *= (Math.random()>0.5)?-1:1;
            this.speedY = 60;
        }

        @Override
        public void update() {
            super.update();

            if (x-map.getWidth()/2 <= 0) {
                speedX = -speedX;
                int[] newPos = {55, y};
                setPos(newPos);
            }
            else if (x + map.getWidth()/2 >= screenWidth) {
                speedX = -speedX;
                int[] newPos = {screenWidth-55, y};
                setPos(newPos);
                }

            if (y-map.getHeight()/2 + map.getHeight()/2 >= screenHeight) {
                isAlive = false;
            }
        }
    }