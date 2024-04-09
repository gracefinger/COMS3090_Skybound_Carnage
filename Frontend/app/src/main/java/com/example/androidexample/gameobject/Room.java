package com.example.androidexample.gameobject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameDisplay;
import com.example.androidexample.R;

public class Room extends GameObject{

    protected Paint paint;
    protected RectF rectF;
    protected float left, top, right, bottom;
    private int id;
    private int x;
    private int y;
    private int xLen;
    private int yLen;
    private boolean isRoom;
    private int hallCount;


    //positionX and positionY represent the left corner coordinates of the room
    public Room(double positionX, double positionY, double xLen, double yLen, int id, boolean isRoom, int HallCount, Context context) {
        super(positionX, positionY);

        this.id = id;
        this.x = (int)positionX;
        this.y = (int)positionY;
        this.xLen = (int)xLen;
        this.yLen = (int)yLen;
        this.isRoom = isRoom;
        this.hallCount = hallCount;

        paint = new Paint();
        paint.setColor(ContextCompat.getColor(context, R.color.gray));
        left = (float) (positionX);
        top = (float) (positionY + yLen);
        right = (float) (positionX + xLen);
        bottom = (float) (positionY);
        rectF = new RectF(left, top, right, bottom);
    }

    @Override
    public void draw(Canvas canvas, GameDisplay gameDisplay) {
        rectF.set((float)gameDisplay.gameToDisplayCoordinatesX(left),
                (float)gameDisplay.gameToDisplayCoordinatesY(top),
                (float)gameDisplay.gameToDisplayCoordinatesX(right),
                (float)gameDisplay.gameToDisplayCoordinatesY(bottom));
        canvas.drawRect(rectF, paint);
    }

    @Override
    public void update() {
        //if player moves to room boundary, keep them in bounds
    }
}
