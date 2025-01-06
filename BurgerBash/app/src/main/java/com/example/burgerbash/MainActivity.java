package com.example.burgerbash;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.os.Handler;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private GameView gameView;
    private TextView scoreTextView; // Reference to TextView for the score
    private TextView highscoreTextView;

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private SensorEventListener sensorEventListener;
    LinearLayout foodSelector;
    LinearLayout startScreen;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Get Score Text Reference
        scoreTextView = findViewById(R.id.score_text); // Link to TextView in activity_main.xml
        highscoreTextView = findViewById(R.id.high_score_text);

        gameView = findViewById(R.id.game_area);

        gameView.setScoreTextView(scoreTextView);

        int highScore = gameView.getHighScore(this);
        TextView highScoreTextView = findViewById(R.id.high_score_text);
        highScoreTextView.setText("High Score: " + highScore);

        Chef chef = gameView.getChef();

        // Get references to the layouts
        startScreen = findViewById(R.id.start_screen);
        FrameLayout gameLayout = findViewById(R.id.game_layout);
        foodSelector = findViewById(R.id.food_selector);

        // info button
        Button InfoButton = findViewById(R.id.InfoButton);
        LinearLayout info_page = findViewById(R.id.info_page);
        info_page.setVisibility(View.GONE);
        InfoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                info_page.setVisibility(View.VISIBLE);
            }
        });


        Button BackInfoButton = findViewById(R.id.back_button);
        BackInfoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                info_page.setVisibility(View.GONE);
            }
        });


        // Get the Start Game button
        Button startButton = findViewById(R.id.start_button);
        Button leftButton = findViewById(R.id.button_left);
        Button rightButton = findViewById(R.id.button_right);

        Button tiltButton = findViewById(R.id.tilt_setting);

        Button difficultyEasy = findViewById(R.id.difficulty_easy);
        Button difficultyMedium = findViewById(R.id.difficulty_medium);
        Button difficultyHard = findViewById(R.id.difficulty_hard);

        Button invertColors = findViewById(R.id.invert_colors);
        TextView visualText = findViewById(R.id.visual_text);
        View rootView = findViewById(android.R.id.content); // Root layout of the activity

        invertColors.setOnClickListener(v -> {
            gameView.invertColors = !gameView.invertColors;

            // Call the method to invert colors
            invertLayoutColors(rootView);
            if (gameView.invertColors) {
                visualText.setText("Visuals: invert");

            } else {
                visualText.setText("Visuals: ");

            }
        });

        // Initialize SensorManager
        sensorManager = (SensorManager) getSystemService(this.SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        sensorEventListener = new SensorEventListener() {
            @Override
            public void onSensorChanged(SensorEvent event) {
                if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
                    float tiltX = event.values[0]; // Tilt along X-axis

                    if (tiltX < 1) {
                        gameView.tiltRight();
                    } else if (tiltX > -1) {
                        gameView.tiltLeft();
                    } else {
                        gameView.tiltStop();
                    }

                }
            }

            @Override
            public void onAccuracyChanged(Sensor sensor, int accuracy) {
            } // not used
        };


        TextView tiltText = findViewById(R.id.tilt_text);
        tiltButton.setOnClickListener(v -> {

            String newText = "Tilt movement: " + gameView.toggleTilt();
            tiltText.setText(newText);
        });

        TextView difficultyText = findViewById(R.id.difficulty_choice);
        difficultyEasy.setOnClickListener(v -> {
            gameView.setDifficulty(0);
            difficultyText.setText("Choose difficulty level: Easy");
        });
        difficultyMedium.setOnClickListener(v -> {
            gameView.setDifficulty(1);
            difficultyText.setText("Choose difficulty level: Medium");
        });
        difficultyHard.setOnClickListener(v -> {
            gameView.setDifficulty(2);
            difficultyText.setText("Choose difficulty level: Hard");
        });

        // Set click listener for the Start Game button using lambda
        startButton.setOnClickListener(v -> {
            // Hide the start screen and show the game layout
            startScreen.setVisibility(View.GONE);
            gameLayout.setVisibility(View.VISIBLE);
            foodSelector.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    // Remove the listener to avoid multiple calls
                    foodSelector.getViewTreeObserver().removeOnGlobalLayoutListener(this);

                    // Get and print the height
                    int foodSelectorHeight = foodSelector.getHeight();
                    gameView.setFoodSelectorHeight(foodSelectorHeight);

                    // Start the game after foodSelectorHeight is set
                    gameView.startGame();
                }
            });
        });

        if (!gameView.tiltMode) {
            leftButton.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            // Move the player left (decrement playerX)
                            gameView.setMoveLeft(true);
                            break;
                        case MotionEvent.ACTION_UP:
                            gameView.setMoveLeft(false);
                            break;
                    }
                    return true;
                }
            });
            rightButton.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            // Move the player right (increment playerX)
                            gameView.setMoveRight(true);
                            break;
                        case MotionEvent.ACTION_UP:
                            gameView.setMoveRight(false);
                            break;
                    }
                    return true;
                }
            });
        }


        Button BurgerButton = findViewById(R.id.select_burger);
        Button pretzelButton = findViewById(R.id.select_pretzel);
        Button churroButton = findViewById(R.id.select_churro);

        BurgerButton.setOnClickListener(v -> {

            gameView.setSelectedFood("Burger");
            // Optionally change button color briefly for feedback
            BurgerButton.setBackgroundColor(getResources().getColor(R.color.darker_shade));
            new Handler().postDelayed(() ->
                            BurgerButton.setBackgroundColor(getResources().getColor(R.color.normal_shade)),
                    500); // Brief delay for color feedback
        });

        pretzelButton.setOnClickListener(v -> {
            // Disable the button for 3 seconds
            pretzelButton.setEnabled(false);
            pretzelButton.setBackgroundColor(getResources().getColor(R.color.darker_shade)); // Change color

            // Call GameView to update the game state
            gameView.setSelectedFood("Pretzel");

            // Re-enable the button and restore color after 3 seconds
            new Handler().postDelayed(() -> {
                pretzelButton.setEnabled(true); // Re-enable button
                pretzelButton.setBackgroundColor(getResources().getColor(R.color.normal_shade)); // Restore original color
            }, 200); // 3 seconds
        });

        churroButton.setOnClickListener(v -> {
            // Disable the button for 5 seconds
            churroButton.setEnabled(false);
            churroButton.setBackgroundColor(getResources().getColor(R.color.darker_shade)); // Change color

            // Call GameView to update the game state
            gameView.setSelectedFood("Churro");

            // Re-enable the button and restore color after 5 seconds
            new Handler().postDelayed(() -> {
                churroButton.setEnabled(true); // Re-enable button
                churroButton.setBackgroundColor(getResources().getColor(R.color.normal_shade)); // Restore original color
            }, 200); // 5 seconds
        });

    }

    private void invertLayoutColors(View root) {
        // Skip inverting info_page
        if (root.getId() == R.id.info_page) {
            return;
        }

        // Handle ViewGroups recursively
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                invertLayoutColors(group.getChildAt(i)); // Recursive call for child views
            }
        }

        // Handle individual views
        if (root instanceof Button) {
            Button button = (Button) root;

            // Invert text color
            int currentTextColor = button.getCurrentTextColor();
            int invertedTextColor = 0xFFFFFF - currentTextColor | 0xFF000000;
            button.setTextColor(invertedTextColor);

            // Handle background tint
            if (button.getBackgroundTintList() != null) {
                int currentTint = button.getBackgroundTintList().getDefaultColor();
                int invertedTint = 0xFFFFFF - currentTint | 0xFF000000;
                button.setBackgroundTintList(ColorStateList.valueOf(invertedTint));
            }

            // Handle drawable backgrounds
            if (button.getBackground() != null) {
                Drawable background = button.getBackground();
                background.mutate();

                if (background instanceof ColorDrawable) {
                    // Invert ColorDrawable background
                    int color = ((ColorDrawable) background).getColor();
                    int invertedColor = 0xFFFFFF - color | 0xFF000000;
                    button.setBackgroundColor(invertedColor);
                }
            }
        } else if (root.getBackground() != null) {
            // Handle general views with backgrounds
            Drawable background = root.getBackground();
            background.mutate();

            if (background instanceof ColorDrawable) {
                // Invert ColorDrawable background
                int color = ((ColorDrawable) background).getColor();
                int invertedColor = 0xFFFFFF - color | 0xFF000000;
                root.setBackgroundColor(invertedColor);
            }
        }

        // Handle TextView and its subclasses
        if (root instanceof TextView) {
            TextView textView = (TextView) root;
            int currentTextColor = textView.getCurrentTextColor();
            int invertedTextColor = 0xFFFFFF - currentTextColor | 0xFF000000;
            textView.setTextColor(invertedTextColor);
        }
    }




    @Override
    protected void onResume() {
        super.onResume();
        sensorManager.registerListener(sensorEventListener, accelerometer, SensorManager.SENSOR_DELAY_GAME);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(sensorEventListener);
    }

    public void returnToStartScreen() {
        runOnUiThread(() -> {
            LinearLayout startScreen = findViewById(R.id.start_screen);
            FrameLayout gameLayout = findViewById(R.id.game_layout);

            gameLayout.setVisibility(View.GONE);
            startScreen.setVisibility(View.VISIBLE);

            // Reset high score display
            int highScore = gameView.getHighScore(this);
            highscoreTextView.setText("High Score: " + highScore);
        });
    }
}



