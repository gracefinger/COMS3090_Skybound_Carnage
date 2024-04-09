package com.example.androidexample.gameobject;

import android.graphics.Canvas;

import com.example.androidexample.Game;
import com.example.androidexample.GameDisplay;

//GameObject is an abstract class which is the foundation of objects in the game.

public abstract class GameObject {
    protected double positionX;
    protected double positionY;
    protected double velocityX;
    protected double velocityY;
    protected double directionX;
    protected double directionY;

    public GameObject(double positionX, double positionY){
        this.positionX = positionX;
        this.positionY = positionY;
    }

    protected static double getDistanceBetweenObjects(GameObject obj1, GameObject obj2) {
        return Math.sqrt(
                Math.pow(obj2.getPositionX() - obj1.getPositionX(), 2) +
                        Math.pow(obj2.getPositionY() - obj1.getPositionY(), 2)
        );
    }

    public abstract void draw(Canvas canvas, GameDisplay gameDisplay);

    public abstract void update();

    public void setPosition(double x, double y) {
        this.positionX = x;
        this.positionY = y;
    }

    public double getPositionX() {
        return positionX;
    }

    public double getPositionY() {
        return positionY;
    }

    protected double getDirectionX() {
        return directionX;
    }

    protected double getDirectionY() {
        return directionY;
    }

    public void setXVelocity(double velocityX) {
        this.velocityX = velocityX;
    }

    public void setYVelocity(double velocityY) {
        this.velocityY = velocityY;
    }
}
