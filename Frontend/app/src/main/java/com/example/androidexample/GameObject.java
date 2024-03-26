package com.example.androidexample;

import android.graphics.Canvas;

/**
 * GameObject is an abstract class which is the foundation of objects in the game.
 */
public abstract class GameObject {
    protected double positionX;
    protected double positionY;
    protected double velocityX;
    protected double velocityY;
    protected double directionX;
    protected double directionY;

    /**
     * Initializes a Game Object to be at given position coordinates.
     * @param positionX x coordinate position of object
     * @param positionY y coordinate position of object
     */
    public GameObject(double positionX, double positionY){
        this.positionX = positionX;
        this.positionY = positionY;
    }

    /**
     * Computes the distance between the two given objects.
     * @param obj1 first object
     * @param obj2 second object
     * @return distance between objects
     */
    protected static double getDistanceBetweenObjects(GameObject obj1, GameObject obj2) {
        return Math.sqrt(
                Math.pow(obj2.getPositionX() - obj1.getPositionX(), 2) +
                        Math.pow(obj2.getPositionY() - obj1.getPositionY(), 2)
        );
    }

    /**
     * Draws the game details to Canvas
     * @param canvas Canvas to be drawn to
     */
    public abstract void draw(Canvas canvas);

    /**
     * Updates game details.
     */
    public abstract void update();

    /**
     * Sets the position of an entity to given x and y coordinates.
     * @param x x coordinate of object
     * @param y y coordinate of object
     */
    public void setPosition(double x, double y) {
        this.positionX = x;
        this.positionY = y;
    }

    /**
     * Returns the x coordinate position of the object.
     * @return x coordinate
     */
    protected double getPositionX() {
        return positionX;
    }

    /**
     * Returns the y coordinate position of the object.
     * @return y coordinate
     */
    protected double getPositionY() {
        return positionY;
    }

    /**
     * Returns the x direction the object is facing.
     * @return x direction
     */
    protected double getDirectionX() {
        return directionX;
    }

    /**
     * Returns the y direction the object is facing.
     * @return y direction
     */
    protected double getDirectionY() {
        return directionY;
    }
}
