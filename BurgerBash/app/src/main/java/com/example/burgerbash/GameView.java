package com.example.burgerbash;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import android.graphics.Paint;

import java.util.Iterator;
import java.util.ListIterator;

import androidx.annotation.NonNull;
import android.media.AudioAttributes;
import android.media.SoundPool;


// This updated GameView file implements a handler and set frame rate for the gameRunnable,
// allowing updates to be made to the game status as gameplay progresses.
// Other methods and fields have been mostly unaltered. Movement has been
// implemented for the children, which currently resets when the child passes the chef.
// Can use/Requires updated logic, to account for actual gameplay & not just implement a child
// that walks down the screen and then resets at the top.

public class GameView extends View {

    public Bitmap burgerBitmap;
    public Bitmap pretzelBitmap;
    public Bitmap churroBitmap;
    public Bitmap averageChildBitmap;
    public Bitmap skinnyChildBitmap;

    public boolean invertColors;
    Paint paint = new Paint();
    ColorMatrix invertColorMatrix = new ColorMatrix(new float[]{
            -1, 0, 0, 0, 255, // Red
            0, -1, 0, 0, 255, // Green
            0, 0, -1, 0, 255, // Blue
            0, 0, 0, 1, 0  // Alpha
    });


    private Chef chef; // Player bitmap
    private boolean moveLeft, moveRight; // Player movement flags
    public Bitmap child; // Child bitmap
    public Bitmap avgchild; // Child bitmap
    public Bitmap skinnyChild; // Child bitmap
    private int childX, childY; // Child position
    // Game loop handler and frame rate
    private final Handler handler = new Handler();
    private boolean chefPlaced = false;
    private final int FRAME_RATE = 16; // ~60 FPS

    private int foodSelectorHeight;
    private TextView scoreTextView; // Reference to the score in the xml

    private SoundPool soundPool;
    private int eatingSound;
    private int poppingSound;

    private Spawner spawner;

    private long lastFrameTime = System.nanoTime();

    private boolean gameOver = false;
    private MainActivity mainActivity;

    // for phone movement, should update with start screen button
    public boolean tiltMode = false;

    private int difficulty = 0; // 0 -> easy,  1 -> medium, 2 -> hard
    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public GameView(Context context) {
        super(context);
        init(context);
    }

    public Chef getChef() {
        return chef;
    }

    public void saveHighScore(Context context, int highScore) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("HighScorePrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt("highScore", highScore);
        editor.apply();
    }

    public int getHighScore(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("HighScorePrefs", Context.MODE_PRIVATE);
        return sharedPreferences.getInt("highScore", 0); // Default to 0
    }

    public void setScoreTextView(TextView scoreTextView) {
        this.scoreTextView = scoreTextView;
    }

    public void setMoveLeft(boolean moveLeft) {
        this.moveLeft = moveLeft;
    }
    public void setMoveRight(boolean moveRight) {
        this.moveRight = moveRight;
    }

    public void setSelectedFood(String food) {
        switch (food) {
            case "Burger":
                new Burger(chef.x, chef.y, burgerBitmap);
                break;
            case "Pretzel":
                new Pretzel(chef.x, chef.y, pretzelBitmap);
                break;
            case "Churro":
                new Churro(chef.x, chef.y, churroBitmap);
                break;
        }
    }

    private void initSounds(Context context) {
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(5) // Maximum number of simultaneous sounds
                .setAudioAttributes(audioAttributes)
                .build();

        // Load sound effects
        eatingSound = soundPool.load(context, R.raw.munch_sound_effect, 1);
        poppingSound = soundPool.load(context, R.raw.bubble_sound_43207, 1);
    }

    public void playEatingSound() {
        if (soundPool != null) {
            soundPool.play(eatingSound, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public void playPoppingSound() {
        if (soundPool != null) {
            soundPool.play(poppingSound, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public void setFoodSelectorHeight(int height) {
        foodSelectorHeight = height;
    }

    private void init(Context context) {
        // Load and scale the player image
        Bitmap originalPlayer = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.player);
        Bitmap player = Bitmap.createScaledBitmap(originalPlayer, 150, 150, false);
        chef = new Chef(0, 0, player);

        // Load and scale the child image
        Bitmap originalChild = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.child);
        child = Bitmap.createScaledBitmap(originalChild, 100, 100, false);

        Bitmap originalSkinnyChild = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.skinnychild);
        skinnyChild = Bitmap.createScaledBitmap(originalSkinnyChild, 100, 100, false);

        Bitmap originalAverageChild = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.averagechild);
        avgchild = Bitmap.createScaledBitmap(originalAverageChild, 100, 100, false);


        burgerBitmap = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.burger);
        burgerBitmap = Bitmap.createScaledBitmap(burgerBitmap, 50, 50, false);

        pretzelBitmap = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.pretzel);
        pretzelBitmap = Bitmap.createScaledBitmap(pretzelBitmap, 50, 50, false);

        churroBitmap = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.churro);
        churroBitmap = Bitmap.createScaledBitmap(churroBitmap, 50, 50, false);

        averageChildBitmap = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.averagechild);
        averageChildBitmap = Bitmap.createScaledBitmap(averageChildBitmap, 100, 100, false);

        skinnyChildBitmap = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.skinnychild);
        skinnyChildBitmap = Bitmap.createScaledBitmap(skinnyChildBitmap, 100, 100, false);
        initSounds(context);

        // Start the game loop
        handler.postDelayed(gameRunnable, FRAME_RATE);

        GameObject.setScore(0);

        // starts off at easy
        spawner = new Spawner( 1, 3,this);


        mainActivity = (MainActivity) context;
    }

    // Game loop
    private final Runnable gameRunnable = new Runnable() {
        @Override
        public void run() {
            long currentFrameTime = System.nanoTime();          // Calculate deltaTime
            GameObject.deltaTime = (currentFrameTime - lastFrameTime)/1_000_000_000.0;  // Used to make movement speed independent of framerate
            lastFrameTime = currentFrameTime;

            updateGameState();
            invalidate();
            handler.postDelayed(this, FRAME_RATE);
            int score = GameObject.getScore();
            checkAndSaveHighScore();
            if (scoreTextView != null) {scoreTextView.setText(String.format("Score: %d", score));}
        }
    };



    // Update the game state
    private void updateGameState() {
        if(gameOver) return;

        if(moveLeft) {
            chef.moveLeft();
        }
        if(moveRight) {
            chef.moveRight(getWidth());
        }

        GameObject.iterator = GameObject.objects.listIterator();
        while(GameObject.iterator.hasNext()) {
            GameObject object = GameObject.iterator.next();
            object.update();

            if(object instanceof Enemy && object.y > chef.y) {
                gameOver();
                break;
            }

            if(!object.isAlive) {
                GameObject.iterator.remove();
            }
        }

        // Add more game logic here as needed

    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        if (!chefPlaced) {
            chef.x = getWidth() / 2;
            chef.y = getHeight() - foodSelectorHeight - chef.getMap().getHeight() / 2 - 10; // Adjust chef's position
            chefPlaced = true;
        }

        super.onDraw(canvas);

        // Save the current state of the canvas
        int saveCount = canvas.save();
        if(invertColors) {

            // Apply the color matrix to a ColorMatrixColorFilter
            ColorMatrixColorFilter filter = new ColorMatrixColorFilter(invertColorMatrix);
            paint.setColorFilter(filter);

            // Apply the paint with the color filter to the canvas
            canvas.saveLayer(null, paint);
        }

        for (GameObject object : GameObject.objects) {
            if (object != null) {
                object.draw(canvas);
            }
        }
        // Restore the canvas state
        canvas.restoreToCount(saveCount);
    }

    private void checkAndSaveHighScore() {
        int highScore = getHighScore(getContext()); // Retrieve current high score
        if (GameObject.getScore() > highScore) {
            saveHighScore(getContext(), GameObject.getScore()); // Save the new high score
        }
    }

    // Handle player input (placeholder)
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        // Example: Move player or perform an action
        // (Implementation would go here)
        return super.onTouchEvent(event);
    }

    private void gameOver() {
        gameOver = true;
        handler.removeCallbacks(gameRunnable); // Stop game loop
        // Post on main thread to handle UI update
        post(() -> {
            // Reset game state
            GameObject.objects.clear();

            // Reset player movement
            setMoveRight(false);
            setMoveLeft(false);


            // Re-add the spawner to ensure it's available for the next game
            GameObject.objects.add(spawner);

            GameObject.setScore(0);
            gameOver = false;

            // Return to start screen
            if(mainActivity != null) {
                mainActivity.returnToStartScreen();
            }
        });
    }


    public void startGame() {
        gameOver = false;
        GameObject.objects.clear();
        GameObject.objects.add(spawner); // Re-add the spawner
        GameObject.objects.add(chef); // Re-add the chef
        GameObject.setScore(0);
        chefPlaced = false; // Ensure chef's position is reset
        lastFrameTime = System.nanoTime();
        handler.postDelayed(gameRunnable, FRAME_RATE);
        setMoveRight(false);
        setMoveLeft(false);
    }

    public void tiltRight() {
        if (tiltMode) {
            setMoveRight(true);
            setMoveLeft(false);
        }
    }

    public void tiltLeft() {
        if(tiltMode) {
            setMoveRight(false);
            setMoveLeft(true);
        }
    }

    public void tiltStop() {
        if(tiltMode) {
            setMoveRight(false);
            setMoveLeft(false);
        }
    }

    public boolean toggleTilt() {
        tiltMode = !tiltMode;
        return tiltMode;
    }

    public void setDifficulty(double difficulty) {
        this.spawner.setEnemySpeedMultiplier(difficulty + 2.0);
        this.spawner.setSpawnDelay(2.5 - difficulty);
    }

}
