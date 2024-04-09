package com.example.androidexample.gamepanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import androidx.core.content.ContextCompat;

import com.example.androidexample.R;

//Game over is a panel that draws Game Over to the screen

public class Pause {
    @SuppressLint("StaticFieldLeak")
    private static Context context;

    public Pause(Context context){
        Pause.context = context;
    }

    public static void draw(Canvas canvas) {
        String pauseText = "Pause";

        float pauseX = 900;
        float pauseY = 200;
        float textSize = 150;


        int color = ContextCompat.getColor(context, R.color.white);



        Paint paint = new Paint();
        paint.setColor(color);
        paint.setTextSize(textSize);

        canvas.drawText(pauseText, pauseX, pauseY, paint);
    }
}

/*
    public static void draw(Canvas canvas) {
        String pauseText = "Pause";

        float x = 800;
        float y = 200;
        float textSize = 150;

        int color = ContextCompat.getColor(context, R.color.white);



        Paint paint = new Paint();
        paint.setColor(color);
        paint.setTextSize(textSize);

        canvas.drawText(text, x, y, paint);
    }
*/