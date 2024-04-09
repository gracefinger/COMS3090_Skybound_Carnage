package com.example.androidexample.gamepanel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;

import androidx.core.content.ContextCompat;

import com.example.androidexample.R;

//Game over is a panel that draws Game Over to the screen

public class ExitButton {
    private Context context;

    private static Rect buttonBounds = new Rect(500, 400, 1200, 1200);

    public ExitButton(Context context){
        this.context = context;
    }

    public static boolean contains(int x, int y) {
        return buttonBounds.contains(x, y);
    }

    public void draw(Canvas canvas) {
        String exitText = "Exit";

        float exitX = 1000;
        float exitY = 600;
        float textSize = 150;

        int color = ContextCompat.getColor(context, R.color.white);



        Paint paint = new Paint();
        paint.setColor(color);
        paint.setTextSize(textSize);

        canvas.drawText(exitText, exitX, exitY, paint);
    }
}
