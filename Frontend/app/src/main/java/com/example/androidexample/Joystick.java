package com.example.androidexample;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/**
 * This class represents the joystick object used for gameplay.
 */
public class Joystick {

    private final Paint outerCirclePaint;
    private final Paint innerCirclePaint;
    private int outerCircleCenterPositionX;
    private int outerCircleCenterPositionY;
    private int innerCircleCenterPositionX;
    private int innerCircleCenterPositionY;
    private int outerCircleRadius;
    private int innerCircleRadius;
    private double joystickCenterToTouchDistance;
    private boolean isPressed;
    private double actuatorX;
    private double actuatorY;

    /**
     * Joystick constructor creates a new Joystick with given center coordinates and radii.
     * @param centerPositionX center x position of joystick
     * @param centerPositionY center y position of joystick
     * @param outerCircleRadius radius of the outer circle
     * @param innerCircleRadius radius of the inner circle
     */
    public Joystick(int centerPositionX, int centerPositionY, int outerCircleRadius, int innerCircleRadius) {
        //Components of the joystick
        outerCircleCenterPositionX = centerPositionX;
        outerCircleCenterPositionY = centerPositionY;
        innerCircleCenterPositionX = centerPositionX;
        innerCircleCenterPositionY = centerPositionY;

        //radius of circles
        this.outerCircleRadius = outerCircleRadius;
        this.innerCircleRadius = innerCircleRadius;

        outerCirclePaint = new Paint();
        outerCirclePaint.setColor(Color.GRAY);
        outerCirclePaint.setStyle(Paint.Style.FILL_AND_STROKE);

        innerCirclePaint = new Paint();
        innerCirclePaint.setColor(Color.BLUE);
        innerCirclePaint.setStyle(Paint.Style.FILL_AND_STROKE);

    }

    /**
     * Draws the joystick to the given Canvas.
     * @param canvas Canvas to draw to
     */
    public void draw(Canvas canvas){
        //draw outer circle
        canvas.drawCircle(outerCircleCenterPositionX, outerCircleCenterPositionY, outerCircleRadius, outerCirclePaint);
        //draw inner circle
        canvas.drawCircle(innerCircleCenterPositionX, innerCircleCenterPositionY, innerCircleRadius, innerCirclePaint);
    }

    /**
     * Updates the position of the inner joystick circle given user input.
     */
    public void update(){
        updateInnerCirclePosition();

    }

    /**
     * Updates the inner circle position of the joystick given user input.
     */
    private void updateInnerCirclePosition() {
        innerCircleCenterPositionX = (int) (outerCircleCenterPositionX + actuatorX * outerCircleRadius);
        innerCircleCenterPositionY = (int) (outerCircleCenterPositionY + actuatorY * outerCircleRadius);
    }

    /**
     * Returns a boolean that determines whether or not the joystick is pressed.
     * @param touchPositionX the position of the joystick in the x direction
     * @param touchPositionY the position of the joystick in the y direction
     * @return true if touched, false if not
     */
    public boolean isPressed(double touchPositionX, double touchPositionY) {
        joystickCenterToTouchDistance = Math.sqrt(
                Math.pow(outerCircleCenterPositionX - touchPositionX, 2) +
                        Math.pow(outerCircleCenterPositionY - touchPositionY, 2)
        );
        return joystickCenterToTouchDistance < outerCircleRadius;
    }

    /**
     * Sets the isPressed variable to the boolean given.
     * @param isPressed true or false
     */
    public void setIsPressed(boolean isPressed) {
        this.isPressed = isPressed;
    }

    /**
     * Returns the value of isPressed.
     * @return isPressed - true or false
     */
    public boolean getIsPressed() {
        return isPressed;
    }

    /**
     * Sets the joystick actuator to the touch position coordinates.
     * @param touchPositionX x coordinate position
     * @param touchPositionY y coordinate position
     */
    public void setActuator(double touchPositionX, double touchPositionY) {
        double deltaX = touchPositionX - outerCircleCenterPositionX;
        double deltaY = touchPositionY - outerCircleCenterPositionY;
        double deltaDist = Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));

        if(deltaDist < outerCircleRadius){
            actuatorX = deltaX/outerCircleRadius;
            actuatorY = deltaY/outerCircleRadius;
        } else {
            actuatorX = deltaX/deltaDist;
            actuatorY = deltaY/deltaDist;
        }
    }

    /**
     * Resets the Actuator to 0 in both directions.
     */
    public void resetActuator() {
        actuatorX = 0.0;
        actuatorY = 0.0;
    }

    /**
     * Returns the x value of the actuator.
     * @return actuatorX
     */
    public double getActuatorX() {
        return actuatorX;
    }

    /**
     * Returns the y value of the actuator
     * @return actuatorY
     */
    public double getActuatorY() {
        return actuatorY;
    }
}
