package com.example.androidexample;

import android.graphics.Canvas;
import android.view.Surface;
import android.view.SurfaceHolder;

import java.util.zip.Adler32;

/**
 * GameLoop class is a Thread that updates the FPS and UPS.
 */
public class GameLoop extends Thread{
    public static final double MAX_UPS = 60.0;
    private static final double UPS_PERIOD = 1E+3/MAX_UPS;
    private boolean isRunning = false;
    private SurfaceHolder surfaceHolder;
    private Game game;
    private double averageUPS;
    private double averageFPS;

    /**
     * GameLoop constructor creates a new GameLoop for a specific game and surfaceholder.
     * @param game Game to create GameLoop for
     * @param surfaceHolder surfaceHolder of GameLoop
     */
    public GameLoop(Game game, SurfaceHolder surfaceHolder) {
        this.surfaceHolder = surfaceHolder;
        this.game = game;
    }

    /**
     * This method returns the average UPS
     * @return average UPS
     */
    public double getAverageUPS() {
        return averageUPS;
    }

    /**
     * This class returns the average FPS
     * @return average FPS
     */
    public double getAverageFPS() {
        return averageFPS;
    }

    /**
     * This method causes the GameLoop to begin.
     */
    public void startLoop() {
        isRunning = true;
        start();
    }

    /**
     * This method makes the GameLoop run, allowing the Game to function.
     */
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
}
