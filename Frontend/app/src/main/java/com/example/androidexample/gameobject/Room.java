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

    //positionX and positionY represent the center coordinates of the room
    public Room(double positionX, double positionY, double xLen, double yLen, Context context) {
        super(positionX, positionY);
        paint = new Paint();
        paint.setColor(ContextCompat.getColor(context, R.color.gray));
        left = (float) (positionX - xLen/2);
        top = (float) (positionY + yLen/2);
        right = (float) (positionX + xLen/2);
        bottom = (float) (positionY - yLen/2);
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
