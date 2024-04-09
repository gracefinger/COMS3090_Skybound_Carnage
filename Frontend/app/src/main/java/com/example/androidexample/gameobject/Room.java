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

    public Room(double positionX, double positionY, double xLen, double yLen, Context context) {
        super(positionX, positionY);
        paint = new Paint();
        paint.setColor(ContextCompat.getColor(context, R.color.gray));
        rectF = new RectF((float)positionX, (float)(positionY + yLen), (float)(positionX + xLen), (float)positionY);
    }

    @Override
    public void draw(Canvas canvas, GameDisplay gameDisplay) {
        canvas.drawRect(rectF, paint);
    }

    @Override
    public void update() {

    }
}
