package com.example.androidexample;

import static java.security.AccessController.getContext;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.animation.Animator;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;
/**
 * Main Activity is the entry point
 **/
public class SinglePlayerGameplay extends AppCompatActivity {


    private com.example.androidexample.Game game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d("SinglePlayerGameplay.java","onCreate()");
        super.onCreate(savedInstanceState);


        game = new com.example.androidexample.Game(this);
        setContentView(game);



//        Window window = getWindow();
//        window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
//
//        setContentView(new Game(this));             // link to Main activity XML

    }

    @Override
    protected void onStart(){
        Log.d("SinglePlayerGameplay.java","onStart()");
        super.onStart();

    }

    @Override
    protected void onResume(){
        Log.d("SinglePlayerGameplay.java","onResume()");
        super.onResume();

    }

    @Override
    protected void onPause(){
        Log.d("SinglePlayerGameplay.java","onPause()");
        game.pause();
        super.onPause();

    }

    @Override
    protected void onStop(){
        Log.d("SinglePlayerGameplay.java","onStop()");
        super.onStop();

    }

    @Override
    protected void onDestroy(){
        Log.d("SinglePlayerGameplay.java","onDestroy()");
        super.onDestroy();

    }

    @Override
    public void onBackPressed() {
        Log.d("SinglePlayerGameplay.java", "onBackPressed()");
        // This prevents the back button from doing anything
        // super.onBackPressed();
    }

    public void draw(Canvas canvas) {
        String text = "Pause";

        float x = 800;
        float y = 200;
        float textSize = 150;

        int color = ContextCompat.getColor(game.getContext(), R.color.white);



        Paint paint = new Paint();
        paint.setColor(color);
        paint.setTextSize(textSize);

        canvas.drawText(text, x, y, paint);
    }
}