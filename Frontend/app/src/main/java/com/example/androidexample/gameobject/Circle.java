package com.example.androidexample.gameobject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import com.example.androidexample.GameDisplay;

//Circle is an abstract class that implements a draw method from GameObject for drawing the object as a circle
public abstract class Circle extends GameObject{
    protected double radius;
    protected Paint paint;
    public Circle(double positionX, double positionY, Context context, int color, double radius) {
        super(positionX, positionY);
        this.radius = radius;
        paint = new Paint();
        //HERE WE MAKE REFERENCE TO PLAYER COLOR IN colors.xml
        paint.setColor(color);
    }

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

    public void draw(Canvas canvas, GameDisplay gameDisplay) {
        canvas.drawCircle((float) gameDisplay.gameToDisplayCoordinatesX(positionX),
                (float) gameDisplay.gameToDisplayCoordinatesY(positionY),
                (float)radius, paint);
    }

}
