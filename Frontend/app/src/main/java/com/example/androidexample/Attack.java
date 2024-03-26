package com.example.androidexample;

import android.content.Context;

import androidx.core.content.ContextCompat;

/**
 * The Attack class defines the weapon used by Player to attack Enemy.
 */
public class Attack extends Circle{

    private final double SPEED_PIXELS_PER_SECONDS = 200;
    private final double MAX_SPEED = SPEED_PIXELS_PER_SECONDS / GameLoop.MAX_UPS;

    /**
     * The Attack method causes the attacker to shoot from the position they are facing.
     * @param context The context of Player.
     * @param attacker The Player that is attacking.
     */
    public Attack(Context context, Player attacker) {
        super(attacker.positionX, attacker.positionY, context, ContextCompat.getColor(context, R.color.white), 10);

        velocityX = attacker.getDirectionX() * MAX_SPEED;
        velocityY = attacker.getDirectionY() * MAX_SPEED;
    }

    /**
     * The update method updates the position of the attack object.
     */
    @Override
    public void update() {
        positionX += velocityX;
        positionY += velocityY;
    }
}
