package com.example.androidexample.gameobject;

import android.content.Context;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameLoop;
import com.example.androidexample.R;

public class Attack extends Circle{

    private final double SPEED_PIXELS_PER_SECONDS = 200;
    private final double MAX_SPEED = SPEED_PIXELS_PER_SECONDS / GameLoop.MAX_UPS;

    public Attack(Context context, Player attacker) {
        super(attacker.positionX, attacker.positionY, context, ContextCompat.getColor(context, R.color.white), 10);

        velocityX = attacker.getDirectionX() * MAX_SPEED;
        velocityY = attacker.getDirectionY() * MAX_SPEED;
    }

    @Override
    public void update() {
        positionX += velocityX;
        positionY += velocityY;
    }
}
