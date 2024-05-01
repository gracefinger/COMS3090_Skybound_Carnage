package com.example.androidexample.gameobject;

import android.content.Context;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameLoop;
import com.example.androidexample.R;

public class Enemy extends Circle{
    private static final double SPAWNS_PER_MINUTE = 20;
    private static final double SPAWNS_PER_SECOND = SPAWNS_PER_MINUTE / 60.0;
    private static final double UPDATES_PER_SPAWN = GameLoop.MAX_UPS/SPAWNS_PER_SECOND;
    private static double updatesUntilNextSpawn = UPDATES_PER_SPAWN;
    private final Player player;
    private int color;

    private static final double SPEED_PIXELS_PER_SECOND = 20.0;
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;

    public Enemy(double positionX, double positionY, Context context, Player player, int color, double radius) {
        super(positionX, positionY, context, color, radius);
        this.player = player;
        //ContextCompat.getColor(context, R.color.orange), was passed in super constructor originally
    }

    public Enemy(Context context, Player player) {
        super(Math.random() * 1000, Math.random() * 10000, context, ContextCompat.getColor(context, R.color.orange), 30);
        this.player = player;
    }

    public static boolean readyToSpawn() {
        if (updatesUntilNextSpawn <= 0){
            updatesUntilNextSpawn += UPDATES_PER_SPAWN;
            return true;
        } else{
            updatesUntilNextSpawn--;
            return false;
        }
    }

    @Override
    public void update() {
        double distToPlayerX = player.getPositionX() - positionX;
        double distToPlayerY = player.getPositionY() - positionY;

        double distToPlayer = GameObject.getDistanceBetweenObjects(this, player);

        double directionX = distToPlayerX / distToPlayer;
        double directionY = distToPlayerY / distToPlayer;

        if(distToPlayer > 0 && distToPlayer < 650){
            velocityX = directionX * MAX_SPEED;
            velocityY = directionY * MAX_SPEED;
        }else{
            velocityX = 0;
            velocityY = 0;
        }

        positionX += velocityX;
        positionY += velocityY;
    }
}
