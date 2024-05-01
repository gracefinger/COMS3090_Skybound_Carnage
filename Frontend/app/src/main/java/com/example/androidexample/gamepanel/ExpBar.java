package com.example.androidexample.gamepanel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import androidx.core.content.ContextCompat;

import com.example.androidexample.GameDisplay;
import com.example.androidexample.R;
import com.example.androidexample.gameobject.Player;

public class ExpBar {

    private Player player;
    private int width, height, margin;
    private Paint borderPaint, expPaint;

    public ExpBar(Player player, Context context) {
        this.player = player;
        this.width = 100;
        this.height = 20;
        this.margin = 4;

        this.borderPaint = new Paint();
        int borderColor = ContextCompat.getColor(context, R.color.gray);
        borderPaint.setColor(borderColor);

        this.expPaint = new Paint();
        int expColor = ContextCompat.getColor(context, R.color.yellow);
        expPaint.setColor(expColor);
    }

    public void draw(Canvas canvas, GameDisplay gameDisplay){
        float x = (float) player.getPositionX();
        float y = (float) player.getPositionY();
        float distanceToPlayer = 30;
        float expPointPercentage =(float) ((float) player.getExp() / (100 + Math.pow(3,player.getLevel())));

        // Draw border [CHANGE THESE TO STATIC VARIABLES AT SOME POINT]
        float borderLeft, borderTop, borderRight, borderBottom;
        borderLeft = (float) width /2;
        borderRight = (float) width /2;
        borderBottom =  distanceToPlayer;
        borderTop = borderBottom - height;
        canvas.drawRect((float) gameDisplay.gameToDisplayCoordinatesX(borderLeft), (float) gameDisplay.gameToDisplayCoordinatesY(borderTop), (float) gameDisplay.gameToDisplayCoordinatesX(borderRight), (float) gameDisplay.gameToDisplayCoordinatesY(borderBottom), borderPaint);

        // Draw exp
        float expLeft, expTop, expRight, expBottom, expWidth, expHeight;
        expWidth = width - 2*margin;
        expHeight = height - 2*margin;
        expLeft = borderLeft + margin;
        expRight = expLeft +expWidth*expPointPercentage;
        expBottom = borderBottom - margin;
        expTop = expBottom - expHeight;
        canvas.drawRect((float) gameDisplay.gameToDisplayCoordinatesX(expLeft), (float) gameDisplay.gameToDisplayCoordinatesY(expTop), (float) gameDisplay.gameToDisplayCoordinatesX(expRight), (float) gameDisplay.gameToDisplayCoordinatesY(expBottom), expPaint);

    }
}
