package com.example.burgerbash;

import android.graphics.Bitmap;
import android.graphics.Canvas;

import java.util.LinkedList;
import java.util.ListIterator;

public abstract class GameObject {
    // Fields

    // Stores all the objects on the screen. We iterate through this in GameView to draw and to
    // update all objects.

    static LinkedList<GameObject> objects = new LinkedList<GameObject>();
    static ListIterator<GameObject> iterator = objects.listIterator();
    static double deltaTime;
    static int score = 0;
    public boolean isAlive = true;
    protected Bitmap map = null;
    float radius = 50;
    public int x, y;

    // Constructors
    GameObject(){
        iterator.add(this);
    }

    GameObject(int xIn, int yIn){
        this();
        x = xIn;
        y = yIn;
    }

    GameObject(int xIn, int yIn, Bitmap mapIn){
        this(xIn, yIn);
        this.map = mapIn;
    }

    // Setters
    public void setMap(Bitmap map) {
        this.map = map;
    }
    public static void setScore(int amount) {score = amount;}

    public Bitmap getMap() {
        return map;
    }

    public static int getScore() {return score;}

    // Public Methods
    public void draw(Canvas canvas){
        if(isAlive && map != null) {
            canvas.drawBitmap(map, x-map.getWidth()/2, y-map.getHeight()/2, null);
        }
    }

    // Return the game object that is touching this object.
    // If multiple are in contact return the one that was created first.
    // Does not consider same Class type for contact so that projectiles don't
        // get blocked by themselves.
    // Returns null if not touching anything
    public GameObject contact(){
        for (GameObject object:objects) {
            if(isInContact(object)){
                if(this.getClass() == object.getClass()){
                    continue;
                }
                return object;
            }
        }
        return null;
    }

    public int getBottom() {
        if (map != null) {
            return y + map.getHeight();
        } else {
            return y;
        }
    }

    // Returns true if the parameter is in contact with this object. Does much less checks than contact()
    public native boolean isInContact(GameObject object);

    static {
        System.loadLibrary("burgerbash");
    }

    // In GameObject.java
    public abstract void update();


}
