package com.example.androidexample;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Game manages all objects in the game and is responsible for updating states and screen

public class Game extends SurfaceView implements SurfaceHolder.Callback {
    private final Player player;
    private final Joystick joystick;
    private GameLoop gameLoop;
    private List<Enemy> enemyList = new ArrayList<Enemy>();
    private List<Attack> attackList = new ArrayList<Attack>();
    private Context context;
    private int joystickPointerId = 0;
    private int numberOfAttacksToCheck = 0;

    /**
     * Game constructor creates a new game with given Context.
     * @param context Context of game
     */
    public Game(Context context) {
        super(context);

        //Get surfaceHolder and add callback
        SurfaceHolder surfaceHolder = getHolder();
        surfaceHolder.addCallback(this);

        this.context = context;
        gameLoop = new GameLoop(this, surfaceHolder);

        // Initialize joysticks
        joystick = new Joystick(275,700,70,40);

        // Initialize player
        player = new Player(1000, 500, 30, getContext(), joystick);
        // Initialize enemy
        setFocusable(true);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event){
        //Handle Touch Event Actions
        switch(event.getActionMasked()){
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN:
                if (joystick.getIsPressed()){
                    // Joystick was pressed before this event --> attack
                    numberOfAttacksToCheck++;
                }else if(joystick.isPressed((double)event.getX(), (double)event.getY())) {
                    // Joystick is pressed in this event --> setispressed(true)
                    joystickPointerId = event.getPointerId(event.getActionIndex());
                    joystick.setIsPressed(true);
                }else{
                    // Joystick was not pressed before and isn't pressed --> attack
                    numberOfAttacksToCheck++;
                }
                return true;
            case MotionEvent.ACTION_MOVE:
                if(joystick.getIsPressed()) {
                    joystick.setActuator((double) event.getX(), (double) event.getY());
                }
                return true;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP:
                if(joystickPointerId == event.getPointerId(event.getActionIndex())){
                    //joystick was let go of --> pressed false and reset actuator
                    joystick.setIsPressed(false);
                    joystick.resetActuator();
                }


                return true;
        }

        return super.onTouchEvent(event);
    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        gameLoop.startLoop();
    }

    @Override
    public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i, int i1, int i2) {

    }

    @Override
    public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {

    }

    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
        drawUPS(canvas);
        drawFPS(canvas);

        joystick.draw(canvas);
        player.draw(canvas);

        for (Enemy enemy : enemyList){
            enemy.draw(canvas);
        }

        for (Attack attack : attackList){
            attack.draw(canvas);
        }

    }

    /**
     * This method is used for debugging to display the updates per second on screen
     * @param canvas Canvas to draw to
     */
    public void drawUPS(Canvas canvas){
        String averageUPS = Double.toString(gameLoop.getAverageUPS());
        Paint paint = new Paint();
        int color = ContextCompat.getColor(context, R.color.magenta);
        paint.setColor(color);
        paint.setTextSize(50);
        canvas.drawText( "UPS" + averageUPS,100,100, paint);
    }

    /**
     * This method is used for debugging to display the frames per second on screen
     * @param canvas Canvas to draw to
     */
    public void drawFPS(Canvas canvas){
        String averageFPS = Double.toString(gameLoop.getAverageFPS());
        Paint paint = new Paint();
        int color = ContextCompat.getColor(context, R.color.magenta);
        paint.setColor(color);
        paint.setTextSize(50);
        canvas.drawText( "FPS" + averageFPS,100,200, paint);
    }

    /**
     * This method updates the game entities: joystick, player, enemies, and attacks.
     */
    public void update() {
        joystick.update();
        player.update();

        if (Enemy.readyToSpawn()){
            enemyList.add(new Enemy(getContext(), player));
        }

        while (numberOfAttacksToCheck > 0) {
            attackList.add(new Attack(getContext(), player));
            numberOfAttacksToCheck--;
        }
        for (Enemy enemy : enemyList){
            enemy.update();
        }

        for (Attack attack : attackList){
            attack.update();
        }

        //Iterate and check if colliding with enemy
        Iterator<Enemy> iteratorEnemy = enemyList.iterator();
        while(iteratorEnemy.hasNext()){
            Circle enemy = iteratorEnemy.next();
            if (Circle.isColliding(enemy, player)){
                iteratorEnemy.remove();
                continue;
            }

            Iterator<Attack> iteratorAttack = attackList.iterator();
            while (iteratorAttack.hasNext()){
                Circle attack = iteratorAttack.next();
                // remove
                if(Circle.isColliding(attack,enemy)){
                    iteratorAttack.remove();
                    iteratorEnemy.remove();
                    break;
                }
            }
        }


    }
}

