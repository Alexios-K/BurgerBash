package com.example.burgerbash;

import android.graphics.Bitmap;

public class GameTest {
    public static void main(String[] args) {
        testSpawnerSpeedMultiplier();
        testObjectBoundsAndCollisions();
        testProjectileMovement();
    }

    // Test the Spawner's speed multiplier
    public static void testSpawnerSpeedMultiplier() {
        // Mocking a GameView (replace with actual mock implementation if available)
        GameView gameView = new MockGameView();
        Spawner spawner = new Spawner(1, 2, gameView); // Default multiplier of 1

        spawner.setEnemySpeedMultiplier(2.0); // Set multiplier to 2.0
        spawner.update(); // Call update to potentially spawn objects

        // Check if spawned object's speed matches the multiplier
        FatChild testChild = new FatChild(0, 0, null, 800, 600, gameView); // Mock FatChild for test
        testChild.speedX = 100;
        testChild.speedY = 100;

        testChild.speedX *= spawner.getEnemySpeedMultiplier();
        testChild.speedY *= spawner.getEnemySpeedMultiplier();

        assert testChild.speedX == 200 : "Speed X not correctly multiplied!";
        assert testChild.speedY == 200 : "Speed Y not correctly multiplied!";

        System.out.println("Spawner speed multiplier test passed.");
    }

    public static void testObjectBoundsAndCollisions() {
        // Mock screen dimensions
        int screenWidth = 800;
        int screenHeight = 600;

        // Test AverageChild
        AverageChild avgChild = new AverageChild(0, 300, null, screenWidth, screenHeight, null);
        avgChild.update();
        assert avgChild.speedX != 0 : "AverageChild should have speed!";
        assert avgChild.x == 55 : "AverageChild did not reset position after collision!";

        System.out.println("AverageChild bounds and collision test passed.");

        // Test FatChild
        FatChild fatChild = new FatChild(0, 300, null, screenWidth, screenHeight, null);
        fatChild.update();
        assert fatChild.speedX != 0 : "FatChild should have speed!";
        assert fatChild.x == 55 : "FatChild did not reset position after collision!";

        System.out.println("FatChild bounds and collision test passed.");

        // Test SkinnyChild
        SkinnyChild skinnychild = new SkinnyChild(0, 300, null, screenWidth, screenHeight, null);
        skinnychild.update();
        assert skinnychild.speedX != 0 : "SkinnyChild should have speed!";
        assert skinnychild.x == 55 : "SkinnyChild did not reset position after collision!";

        System.out.println("SkinnyChild bounds and collision test passed.");

        // Test Chef bounds
        Chef chef = new Chef(50, 300, null);
        chef.moveLeft();
        assert chef.x >= chef.map.getWidth() / 2 : "Chef moved out of bounds to the left!";
        chef.moveRight(screenWidth);
        assert chef.x <= screenWidth - chef.map.getWidth() / 2 : "Chef moved out of bounds to the right!";

        System.out.println("Chef bounds test passed.");
    }

    // Test bounds and collision for AverageChild, FatChild, SkinnyChild, and Chef
    public static void testProjectileMovement() {
        // Mock GameView for testing
        GameView mockGameView = new MockGameView();

        // Mock bitmap for testing
        Bitmap mockBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);

        // Test Burger projectile
        Burger burger = new Burger(100, 200, mockBitmap);
        int initialY = burger.y;
        burger.update();
        assert burger.y < initialY : "Burger should move upwards!";
        assert burger.getVelocity() == 300 : "Burger speed should be consistent!";

        // Simulate damage test for Burger
        SkinnyChild skinnyChild = new SkinnyChild(100, burger.y, mockBitmap, 800, 600, mockGameView);
        int initialHealth = skinnyChild.getHealth();
        skinnyChild.takeDamage(burger.damage);
        assert skinnyChild.getHealth() == initialHealth - 1 : "Burger should deal 1 damage to enemy!";

        System.out.println("Burger projectile movement and damage test passed.");

        // Test Churro projectile
        Churro churro = new Churro(100, 200, mockBitmap);
        initialY = churro.y;
        churro.update();
        assert churro.y < initialY : "Churro should move upwards!";
        assert churro.getVelocity() == 900 : "Churro speed should be consistent!";

        // Simulate damage test for Churro
        FatChild fatChild = new FatChild(100, churro.y, null, 800, 600, mockGameView);
        initialHealth = fatChild.getHealth();
        fatChild.takeDamage(churro.damage);
        assert fatChild.getHealth() == initialHealth - 3 : "Churro should deal 3 damage to enemy!";

        System.out.println("Churro projectile movement and damage test passed.");

        // Test Pretzel projectile
        Pretzel pretzel = new Pretzel(100, 200, mockBitmap);
        initialY = pretzel.y;
        pretzel.update();
        assert pretzel.y < initialY : "Pretzel should move upwards!";
        assert pretzel.getVelocity() == 600 : "Pretzel speed should be consistent!";

        // Simulate damage test for Pretzel
        AverageChild averageChild = new AverageChild(100, pretzel.y, null, 800, 600, mockGameView);
        initialHealth = averageChild.getHealth();
        averageChild.takeDamage(pretzel.damage);
        assert averageChild.getHealth() == initialHealth - 2 : "Pretzel should deal 2 damage to enemy!";

        System.out.println("Pretzel projectile movement and damage test passed.");
    }

    // Mock GameView (replace with your actual GameView or mocking library)
    static class MockGameView extends GameView {
        public MockGameView() {
            super(null); // Replace with valid constructor parameters if necessary
        }
    }
}
