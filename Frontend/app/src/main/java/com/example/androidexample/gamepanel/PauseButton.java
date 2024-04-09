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

public class PauseButton {
    private Context context;

    private static Rect buttonBounds = new Rect(1900, 0, 2100, 200);

    public PauseButton(Context context){
        this.context = context;
    }

    public static boolean contains(int x, int y) {
        return buttonBounds.contains(x, y);
    }

    public void draw(Canvas canvas) {
        String text = "I I";

        float x = 2000;
        float y = 200;
        float textSize = 150;

        int color = ContextCompat.getColor(context, R.color.white);



        Paint paint = new Paint();
        paint.setColor(color);
        paint.setTextSize(textSize);

        canvas.drawText(text, x, y, paint);
    }
}
