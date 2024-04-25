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
    private Player player;


    //positionX and positionY represent the left corner coordinates of the room
    public Room(int positionX, int positionY, int xLen, int yLen, int id, boolean isRoom, int hallCount, Context context, Player player) {
        super(positionX, positionY);

        this.id = id;
        this.x = positionX;
        this.y = positionY;
        this.xLen = xLen;
        this.yLen = yLen;
        this.isRoom = isRoom;
        this.hallCount = hallCount;
        this.player = player;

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
