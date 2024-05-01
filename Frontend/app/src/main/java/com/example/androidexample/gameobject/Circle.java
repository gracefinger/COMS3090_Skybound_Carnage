package com.example.androidexample.gameobject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import com.example.androidexample.GameDisplay;

import java.util.ArrayList;

//Circle is an abstract class that implements a draw method from GameObject for drawing the object as a circle
public abstract class Circle extends GameObject{
    protected double radius;
    protected Paint paint;
    protected Room currRoom;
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

    //this method determines if the player is inside the boundaries of the map
    public boolean inBounds(ArrayList<Room> rooms){
        int xPos = (int)this.getPositionX();
        int yPos = (int)this.getPositionY();
        for(Room room:rooms){
            if(xPos >= room.getLeft() && xPos <= room.getRight() &&
                    yPos >= room.getTop() && yPos <= room.getBottom()){
                this.setCurrRoom(room);
                return true;
            }
        }
        return false;
    }

    //this method will scooch the player back into its room boundaries so they can keep playing and not get stuck
    public void scooch(){
        if(this.getPositionX() <= this.getCurrRoom().getLeft()){ //player hit left barrier
            this.scoochX(5);
        }else if(this.getPositionX() >= this.getCurrRoom().getRight()){ //player hit right barrier
            this.scoochX(-5);
        }
        if(this.getPositionY() <= this.getCurrRoom().getBottom()){ //player hit bottom barrier
            this.scoochY(5);
        }else if(this.getPositionY() >= this.getCurrRoom().getTop()){ //player hit top barrier
            this.scoochY(-5);
        }
    }

    public Room getCurrRoom() {
        return currRoom;
    }

    public void setCurrRoom(Room room) {
        currRoom = room;
    }

    public void scoochX(int pixels){
        positionX+= pixels;
    }

    public void scoochY(int pixels){
        positionY+= pixels;
    }
}

