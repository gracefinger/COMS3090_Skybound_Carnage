package com.example.androidexample;

import static com.example.androidexample.CharacterCustomization.userColorGlobal;
import static com.example.androidexample.GameLoop.isRunning;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import androidx.annotation.NonNull;

import com.example.androidexample.gameobject.Ally;
import com.example.androidexample.gameobject.Attack;
import com.example.androidexample.gameobject.Circle;
import com.example.androidexample.gameobject.Enemy;
import com.example.androidexample.gameobject.Player;
import com.example.androidexample.gamepanel.GameOver;
import com.example.androidexample.gamepanel.Joystick;
import com.example.androidexample.gamepanel.Pause;
import com.example.androidexample.gamepanel.PauseButton;
import com.example.androidexample.gamepanel.Performance;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Game manages all objects in the game and is responsible for updating states and screen

public class Game extends SurfaceView implements SurfaceHolder.Callback {
    private final Player player;
    //private final Ally ally;

    public static ArrayList<Ally> allyArrayList = new ArrayList<>();

    private final Joystick joystick;
    private final Performance performance;
    private boolean gameIsPaused = false;
    private GameLoop gameLoop;
    private List<Enemy> enemyList = new ArrayList<Enemy>();
    private List<Attack> attackList = new ArrayList<Attack>();
    private Context context;
    private int joystickPointerId = 0;
    private int numberOfAttacksToCheck = 0;
    private GameOver gameOver;
    private Pause pause;
    private PauseButton pauseButton;
    private GameDisplay gameDisplay;
    public static boolean drawPause = false;

    public Game(Context context) {
        super(context);

        //Get surfaceHolder and add callback
        SurfaceHolder surfaceHolder = getHolder();
        surfaceHolder.addCallback(this);

        this.context = context;
        gameLoop = new GameLoop(this, surfaceHolder);

        // Initialize game panels
        performance = new Performance(getContext(), gameLoop);
        gameOver = new GameOver(getContext());
        pause = new Pause(getContext());
        pauseButton = new PauseButton(getContext());
        joystick = new Joystick(275,700,70,40);

        // Initialize player
        //player = new Player(1000, 500, 30, getContext(), joystick, userColorGlobal);
        player = new Player(1000, 500, 30, getContext(), joystick, userColorGlobal);
        WebSocketManager.getInstance().sendMessage(String.valueOf(userColorGlobal));
        // Initialize enemy
        setFocusable(true);
        // Initialize Allies
        //ally = new Ally(1000, 500, 30, getContext(), joystick, )
        // Here we need to call to wherever the Lobby id was given and connect to /Multi/{id}/{session} or lobbyid

        // We then send a single message with OUR COLOR SETTING

        // We then take every response and add the usernames into an array and for each element in the array non-null
        // We draw another Ally to the screen and bind them someone, whether we add the username to the constructor or whatever
        /*for (int i = 0; i < messageResponseCounter; i++) {
            allyArrayList.add(new Ally(1000, 500, getContext(), 30));
        }*/
        //ally = new Ally(1000, 500, 30, getContext(), joystick, )

        // Initialize game display to follow player
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        gameDisplay = new GameDisplay(displayMetrics.widthPixels, displayMetrics.heightPixels, player);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event){
        //Handle Touch Event Actions
        switch(event.getActionMasked()){
            case MotionEvent.ACTION_DOWN:
                    if (PauseButton.contains((int) event.getX(), (int) event.getY())) {
                        // The text was clicked, perform an action
                        if (!drawPause) {
                            drawPause = true;
                            gameIsPaused = true;
                        } else {
                            drawPause = false;
                            gameIsPaused = false;
                        }
                    }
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

        joystick.draw(canvas);
        pauseButton.draw(canvas);
        player.draw(canvas, gameDisplay);

        if (drawPause) {
            Pause.draw(canvas);
        }

        for (Enemy enemy : enemyList){
            enemy.draw(canvas, gameDisplay);
        }

        for (Attack attack : attackList){
            attack.draw(canvas, gameDisplay);
        }
        for (Ally ally : allyArrayList) {
            ally.draw(canvas, gameDisplay);
        }
        // Draw Game over if the player dies
        if (player.getHealthPoints() <= 0) {
            gameOver.draw(canvas);
        }
    }



    public void update() {

        if (!gameIsPaused) {
            //If player dead, stop updating
            if (player.getHealthPoints() <= 0) {
                return;
            }

            joystick.update();
            player.update();
            for (Ally ally : allyArrayList) {
                ally.update();
            }

            if (Enemy.readyToSpawn()) {
                enemyList.add(new Enemy(getContext(), player));
            }

            while (numberOfAttacksToCheck > 0) {
                attackList.add(new Attack(getContext(), player));
                numberOfAttacksToCheck--;
            }
            for (Enemy enemy : enemyList) {
                enemy.update();
            }

            for (Attack attack : attackList) {
                attack.update();
            }

            //Iterate and check if colliding with enemy
            Iterator<Enemy> iteratorEnemy = enemyList.iterator();
            while (iteratorEnemy.hasNext()) {
                Circle enemy = iteratorEnemy.next();
                if (Circle.isColliding(enemy, player)) {
                    iteratorEnemy.remove();
                    player.setHealthPoints(player.getHealthPoints() - 1);
                    continue;
                }

                Iterator<Attack> iteratorAttack = attackList.iterator();
                while (iteratorAttack.hasNext()) {
                    Circle attack = iteratorAttack.next();
                    // remove
                    if (Circle.isColliding(attack, enemy)) {
                        iteratorAttack.remove();
                        iteratorEnemy.remove();
                        break;
                    }
                }
            }

            gameDisplay.update();
        }

    }

    public void pause() {
        gameLoop.stopLoop();
    }
}

