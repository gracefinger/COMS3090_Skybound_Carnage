package com.example.androidexample.gameobject;

import android.content.Context;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameLoop;
import com.example.androidexample.R;

public class Ally extends Circle{
    //private final Player player;
    private String allyUsername;

    private static final double SPEED_PIXELS_PER_SECOND = 20.0;
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;

    public Ally(double positionX, double positionY, Context context, double radius, String allyUsername) {
        super(positionX, positionY, context, ContextCompat.getColor(context, R.color.red), radius);
        this.allyUsername = allyUsername;
    }

    /*
    public Ally(Context context, Player player) {
        super(0, 0, context, ContextCompat.getColor(context, R.color.orange), 30);
        this.player = player;
    } */

    // WE NEED TO READ THE MESSAGES FROM WEBSOCKET TIED TO OUR USERNAME AND USE THE VALUES AS OUR VELOCITY
    // TO UPDATE OUR POSITION, MAKE SURE TO PUT THIS IN A TRY/CATCH IN CASE IT READS THE COLOR
    @Override
    public void update() {

        positionX += velocityX;
        positionY += velocityY;
    }

    public String getAllyUsername() {
        return allyUsername;
    }

    public void setAllyUsername(String allyUsername) {
        this.allyUsername = allyUsername;
    }
}
