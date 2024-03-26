package com.example.androidexample;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import androidx.core.content.ContextCompat;

/**
 * This class represents the main Player entity.
 */
public class Player extends Circle{
    public static final int MAX_HEALTH_POINTS = 20;
    private static final double SPEED_PIXELS_PER_SECOND = 40.0;
    //WILL HAVE TO ACCOUNT FOR PLAYER MOVEMENT SPEED VARIABLE
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;
    private final Joystick joystick;
    private HealthBar healthBar;
    private int healthPoints;

    /**
     * The Player constructor creates a Player with an initial position, radius, and joystick.
     * @param positionX x position of player
     * @param positionY y position of player
     * @param radius radius of player
     * @param context Context of player
     * @param joystick joystick associated with player
     */
    public Player(double positionX, double positionY, double radius, Context context, Joystick joystick){
        super(positionX, positionY, context, ContextCompat.getColor(context, R.color.red), radius);
        this.joystick = joystick;
        this.healthBar = new HealthBar(this, context);
        this.healthPoints = MAX_HEALTH_POINTS;
    }

    /**
     * Update method updates the position of the Player
     */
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

    /**
     * Draw method draws the Player and health bar on the Canvas.
     * @param canvas Canvas to draw an object on.
     */
    public void draw(Canvas canvas){
        super.draw(canvas);
        healthBar.draw(canvas);
    }

    /**
     * Returns the Player health points.
     * @return health points
     */
    public int getHealthPoints() {
        return healthPoints;
    }
}
