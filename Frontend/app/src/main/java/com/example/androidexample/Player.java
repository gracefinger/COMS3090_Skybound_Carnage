package com.example.androidexample;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import androidx.core.content.ContextCompat;

//Main player, extends Circle, which extends GameObject
public class Player extends Circle{
    public static final int MAX_HEALTH_POINTS = 20;
    private static final double SPEED_PIXELS_PER_SECOND = 40.0;
    //WILL HAVE TO ACCOUNT FOR PLAYER MOVEMENT SPEED VARIABLE
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;
    private final Joystick joystick;
    private HealthBar healthBar;
    private int healthPoints;

    public Player(double positionX, double positionY, double radius, Context context, Joystick joystick){
        super(positionX, positionY, context, ContextCompat.getColor(context, R.color.red), radius);
        this.joystick = joystick;
        this.healthBar = new HealthBar(this, context);
        this.healthPoints = MAX_HEALTH_POINTS;
    }



    public void update() {
        //Update velocity based on actuator of joystick
        velocityX = joystick.getActuatorX() * MAX_SPEED;
        velocityY = joystick.getActuatorY() * MAX_SPEED;

        //Update position
        positionX += velocityX;
        positionY += velocityY;

        //Update direction
        if (velocityX != 0 || velocityY != 0){
            // Normalize velocity to get direction (unit vector of velocity)
            double distance = Utils.getDistanceBetweenPoints(0,0, velocityX, velocityY);
            directionX = velocityX / distance;
            directionY = velocityY / distance;
        }
    }

    public void draw(Canvas canvas){
        super.draw(canvas);
        healthBar.draw(canvas);
    }

    public int getHealthPoints() {
        return healthPoints;
    }
}
