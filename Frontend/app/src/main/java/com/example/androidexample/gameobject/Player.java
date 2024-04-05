package com.example.androidexample.gameobject;

import android.content.Context;
import android.graphics.Canvas;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameDisplay;
import com.example.androidexample.GameLoop;
import com.example.androidexample.gamepanel.HealthBar;
import com.example.androidexample.gamepanel.Joystick;
import com.example.androidexample.R;
import com.example.androidexample.Utils;

//Main player, extends Circle, which extends GameObject
public class Player extends Circle{
    public static final int MAX_HEALTH_POINTS = 20;
    private static final double SPEED_PIXELS_PER_SECOND = 40.0;
    //WILL HAVE TO ACCOUNT FOR PLAYER MOVEMENT SPEED VARIABLE
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;
    private final Joystick joystick;
    private HealthBar healthBar;
    private int healthPoints;

    public Player(double positionX, double positionY, double radius, Context context, Joystick joystick, int Pcolor){
        super(positionX, positionY, context, ContextCompat.getColor(context, Pcolor), radius);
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

    public void draw(Canvas canvas, GameDisplay gameDisplay){
        super.draw(canvas, gameDisplay);
        healthBar.draw(canvas, gameDisplay);
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }
}
