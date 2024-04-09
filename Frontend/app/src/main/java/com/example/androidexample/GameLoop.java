package com.example.androidexample;

import static com.example.androidexample.Game.drawPause;

import android.graphics.Canvas;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;

import java.util.zip.Adler32;

public class GameLoop extends Thread{
    public static final double MAX_UPS = 60.0;
    private static final double UPS_PERIOD = 1E+3/MAX_UPS;
    public static boolean isRunning = false;
    private SurfaceHolder surfaceHolder;
    private com.example.androidexample.Game game;
    private double averageUPS;
    private double averageFPS;

    final Object lock = new Object();

    public GameLoop(com.example.androidexample.Game game, SurfaceHolder surfaceHolder) {
        this.surfaceHolder = surfaceHolder;
        this.game = game;
    }

    public double getAverageUPS() {
        return averageUPS;
    }

    public double getAverageFPS() {
        return averageFPS;
    }

    public void startLoop() {
        Log.d("GameLoop.java", "startLoop()");
            isRunning = true;
        start();
    }

    @Override
    public void run() {
        super.run();
        //Time and cycle count variables
        int updateCount = 0;
        int frameCount = 0;

        long startTime;
        long elapsedTime;
        long sleepTime;

        Canvas canvas;
        startTime = System.currentTimeMillis();
        while(isRunning) {
            //try to update and render objects from games
            try{
                canvas = surfaceHolder.lockCanvas();
                synchronized (surfaceHolder) {
                    game.update();
                    updateCount++;

                    game.draw(canvas);
                }
                surfaceHolder.unlockCanvasAndPost(canvas);
                frameCount++;
            }
            catch (IllegalArgumentException e){
                e.printStackTrace();
            }

           /* while (drawPause) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    // Handle exception here
                }
            }

            synchronized (lock) {
                drawPause = false;
                lock.notify();
            }*/




            // Pause game Loop to not exceed target UPS
            elapsedTime = System.currentTimeMillis() - startTime;
            sleepTime = (long)(updateCount * UPS_PERIOD - elapsedTime);
            if(sleepTime > 0){
                try {
                    sleep(sleepTime);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }

            // Skip Frames to keep up with target UPS
            while(sleepTime < 0 && updateCount < MAX_UPS - 1){
                game.update();
                updateCount++;
                elapsedTime = System.currentTimeMillis() - startTime;
                sleepTime = (long)(updateCount * UPS_PERIOD - elapsedTime);
            }


            // Calculate average UPS and FPS
            elapsedTime = System.currentTimeMillis() - startTime;
            if(elapsedTime >= 1000){
                averageUPS = updateCount / (1E-3 * elapsedTime);
                averageFPS = frameCount / (1E-3 * elapsedTime);
                updateCount = 0;
                frameCount = 0;
                startTime = System.currentTimeMillis() - startTime;
            }

        }
    }

    public void stopLoop() {
        Log.d("GameLoop.java", "stopLoop()");
        isRunning = false;
        // Wait for thread to join
        try {
            join();
        } catch (InterruptedException e){
            e.printStackTrace();;
        }
    }
}
