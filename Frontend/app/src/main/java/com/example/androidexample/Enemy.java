package com.example.androidexample;

import android.content.Context;

import androidx.core.content.ContextCompat;

/**
 * The Enemy class defines the Enemy entities and their movement, spawn rate, and generation.
 */
public class Enemy extends Circle{
    private static final double SPAWNS_PER_MINUTE = 20;
    private static final double SPAWNS_PER_SECOND = SPAWNS_PER_MINUTE / 60.0;
    private static final double UPDATES_PER_SPAWN = GameLoop.MAX_UPS/SPAWNS_PER_SECOND;
    private static double updatesUntilNextSpawn = UPDATES_PER_SPAWN;
    private final Player player;

    private static final double SPEED_PIXELS_PER_SECOND = 20.0;
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;

    /**
     * Constructor of a new Enemy with defined coordinates and radius.
     * @param positionX x coordinate position of enemy entity
     * @param positionY y coordinate position of enemy entity
     * @param context context of Enemy entity
     * @param player Player that Enemy entity is approaching
     * @param radius radius of Enemy entity
     */
    public Enemy(double positionX, double positionY, Context context, Player player, double radius) {
        super(positionX, positionY, context, ContextCompat.getColor(context, R.color.orange), radius);
        this.player = player;
    }

    /**
     * Constructor of a new Enemy with randomly generated coordinates and a defined radius.
     * @param context context of Enemy entity
     * @param player Player that Enemy entity is approaching
     */
    public Enemy(Context context, Player player) {
        super(Math.random() * 1000, Math.random() * 10000, context, ContextCompat.getColor(context, R.color.orange), 30);
        this.player = player;
    }

    /**
     * Returns a boolean of whether or not it is time to spawn a new Enemy. True if ready, false otherwise.
     * @return true or false, depending on whether it is time to spawn a new Enemy.
     */
    public static boolean readyToSpawn() {
        if (updatesUntilNextSpawn <= 0){
            updatesUntilNextSpawn += UPDATES_PER_SPAWN;
            return true;
        } else{
            updatesUntilNextSpawn--;
            return false;
        }
    }

    /**
     * This method updates the position of the Enemy entity.
     */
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
