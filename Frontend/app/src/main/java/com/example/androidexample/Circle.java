package com.example.androidexample;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import androidx.core.content.ContextCompat;

/**
 * Circle is an abstract class that implements a draw method from GameObject for drawing the object as a circle.
 */
public abstract class Circle extends GameObject{
    protected double radius;
    protected Paint paint;

    /**
     * Constructor defines a circle object at a certain position on screen, as well as color and size.
     * @param positionX the x coordinate of the circle position
     * @param positionY the y coordinate of the circle position
     * @param context the context of the circle object
     * @param color the color of the circle object
     * @param radius - the radius of the circle object
     */
    public Circle(double positionX, double positionY, Context context, int color, double radius) {
        super(positionX, positionY);
        this.radius = radius;
        paint = new Paint();
        //HERE WE MAKE REFERENCE TO PLAYER COLOR IN colors.xml
        paint.setColor(color);
    }

    /**
     * This method returns a boolean of whether or not the two circles are colliding. True if they are, false if they are not.
     * @param obj1 Circle 1
     * @param obj2 Circle 2
     * @return true or false depending on if the objects are colliding or not
     */
    public static boolean isColliding(Circle obj1, Circle obj2) {
        double dist = getDistanceBetweenObjects(obj1, obj2);
        double distToCollis = obj1.getRadius() + obj2.getRadius();
        if (dist < distToCollis){
            return true;
        }else {return false;}
    }

    private double getRadius() {
        return radius;
    }

    /**
     * Draws the circle on the specified Canvas.
     * @param canvas Canvas to draw a circle object on.
     */
    public void draw(Canvas canvas) {
        canvas.drawCircle((float)positionX, (float)positionY, (float)radius, paint);
    }

}
