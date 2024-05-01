package com.example.androidexample.gameobject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameDisplay;
import com.example.androidexample.R;

public class Room extends GameObject{

    protected Paint paint;
    protected Rect rect;
    protected int left, top, right, bottom;
    //private int id;
    private int x;
    private int y;
    private int xLen;
    private int yLen;
    private boolean isRoom;
    private int hallCount;
    private boolean isStart;
    private boolean isExit;
    private Player player;

//    private int offsetRoomX;
//    private int offsetRoomY;

    //positionX and positionY represent the left corner coordinates of the room
    public Room(int positionX, int positionY, int xLen, int yLen, boolean isRoom, int hallCount, boolean isStart, boolean isExit, Context context, Player player) {
        super(positionX, positionY);

        this.x = positionX;
        this.y = positionY;
        this.xLen = xLen;
        this.yLen = yLen;
        this.isRoom = isRoom;
        this.hallCount = hallCount;
        this.isStart = isStart;
        this.isExit = isExit;
        this.player = player;

        paint = new Paint();
        if(isExit){
            paint.setColor(ContextCompat.getColor(context, R.color.exit_purple));
        }else {
            paint.setColor(ContextCompat.getColor(context, R.color.gray));
        }

        left = positionX;
        top = positionY;
        right = positionX + xLen;
        bottom = positionY + yLen;
        rect = new Rect(left, top, right, bottom);
    }

    @Override
    public void draw(Canvas canvas, GameDisplay gameDisplay) {
        rect.set((int) gameDisplay.gameToDisplayCoordinatesX(left),
                (int) gameDisplay.gameToDisplayCoordinatesY(top),
                (int) gameDisplay.gameToDisplayCoordinatesX(right),
                (int) gameDisplay.gameToDisplayCoordinatesY(bottom));
        canvas.drawRect(rect, paint);
    }

    @Override
    public void update() {

    }

//    public void adjustCoordinates() {
//        //if room is start, set offsets and set it as player current room
//            if (this.isStart()) {
//                int centerX = this.getX() + (this.getxLen() / 2);
//                int centerY = this.getY() + (this.getyLen() / 2);
//
//                offsetRoomX = 1000 - centerX;
//                offsetRoomY = 500 - centerY;
//            }
//        //offset every room in array to move to center of player
//            this.setX(offsetRoomX);
//            this.setY(offsetRoomY);
//    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public void setX(int offset) {
        x+= offset;
        left+= offset;
        right+= offset;
    }

    public void setY(int offset) {
        y+= offset;
        bottom+= offset;
        top+= offset;
    }

    public int getxLen(){
        return xLen;
    }

    public int getyLen(){
        return yLen;
    }

    public boolean isStart() {
        return isStart;
    }

    public int getLeft() {
        return left;
    }

    public int getRight() {
        return right;
    }

    public int getTop() {
        return top;
    }

    public int getBottom() {
        return bottom;
    }

    public boolean isRoom() {
        return isRoom;
    }

    public boolean isExit(){
        return isExit;
    }
}
