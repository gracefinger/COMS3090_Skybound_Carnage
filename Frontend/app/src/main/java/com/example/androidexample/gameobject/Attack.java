package com.example.androidexample.gameobject;

import static com.example.androidexample.CharacterCustomization.userClassGlobal;

import android.content.Context;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameLoop;
import com.example.androidexample.R;

public class Attack extends Circle{

    private static final double SPEED_PIXELS_PER_SECONDS = 50;
    public static final double MAX_SPEED = SPEED_PIXELS_PER_SECONDS / GameLoop.MAX_UPS;
    private final int groupID;

    public Attack(Context context, Player attacker, double velocityX, double velocityY, int groupID) {
        super(attacker.positionX, attacker.positionY, context, ContextCompat.getColor(context, R.color.white), 10);

        this.velocityX = velocityX + (attacker.getDirectionX() * MAX_SPEED);
        this.velocityY = velocityY + (attacker.getDirectionY() * MAX_SPEED);
        this.groupID = groupID;
    }


    public void update() {
        positionX += velocityX;
        positionY += velocityY;
    }

    public int getGroupId() {
        return groupID;
    }

    /*
    public void update() {
        //Ranged
        if (userClassGlobal == 1) {
            positionX += velocityX;
            positionY += velocityY;
        } else if (userClassGlobal == 2) { //Magic
            positionX += velocityX;
            positionY += velocityY;

        } else if (userClassGlobal == 3) {

        }
    }
     */
}
