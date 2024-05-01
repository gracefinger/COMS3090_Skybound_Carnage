package com.example.androidexample.gameobject;

import static com.example.androidexample.CharacterCustomization.userClassGlobal;

import android.content.Context;
import android.graphics.Canvas;

import androidx.core.content.ContextCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.example.androidexample.GameDisplay;
import com.example.androidexample.GameLoop;
import com.example.androidexample.Utils;
import com.example.androidexample.WebSocketManager;
import com.example.androidexample.gamepanel.ExpBar;
import com.example.androidexample.gamepanel.HealthBar;
import com.example.androidexample.gamepanel.Joystick;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

//Main player, extends Circle, which extends GameObject
public class Player extends Circle {
    public int MAX_HEALTH_POINTS = 100;
    private static final double SPEED_PIXELS_PER_SECOND = 40.0;
    //WILL HAVE TO ACCOUNT FOR PLAYER MOVEMENT SPEED VARIABLE
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;
    private final Joystick joystick;
    private HealthBar healthBar;
    private ExpBar expBar;
    private int healthPoints;
    private double exp = 0;
    private int level = 1;
    private double damage = 1;
    private int floor = 1;
    private String url;
    private String velocityString = "";
    private int userClass = 0;

    private Room currRoom;

    public static String[] playerIdArray = new String[3];
    public static int totalPlayerIds = 1;

    int i = 0;

    private String userColor;
    public Player(double positionX, double positionY, double radius, Context context, Joystick joystick, int pColor, int userClass){
        super(positionX, positionY, context, ContextCompat.getColor(context, pColor), radius);
        this.joystick = joystick;
        this.healthBar = new HealthBar(this, context);
        this.expBar = new ExpBar(this, context);
        this.healthPoints = MAX_HEALTH_POINTS;
        this.userClass = userClassGlobal;
        this.damage = 100 + Math.pow(2,1);
        //this.userColor = userColor;
    }



    public void update() {
        //Update velocity based on actuator of joystick
        velocityX = joystick.getActuatorX() * MAX_SPEED;
        velocityY = joystick.getActuatorY() * MAX_SPEED;

        velocityString = String.valueOf(velocityX) + ":" + String.valueOf(velocityY);
        WebSocketManager.getInstance().sendMessage(velocityString);

        //Update position
        positionX += velocityX;
        positionY += velocityY;

        //Update level
        //Update level
        if(exp >= (100 + Math.pow(3,level))){
            exp =- (100 + Math.pow(3,level));
            level++;
            MAX_HEALTH_POINTS += 15;
        }

        //Regen Health
        if(i >= 1200 && healthPoints < MAX_HEALTH_POINTS){
            healthPoints++;
            i = 0;
        }else{i++;}

        //Update damage
        damage = 100 + Math.pow(2,level);

        //Update direction
        if (velocityX != 0 || velocityY != 0){
            // Normalize velocity to get direction (unit vector of velocity)
            double distance = Utils.getDistanceBetweenPoints(0,0, velocityX, velocityY);
            directionX = velocityX / distance;
            directionY = velocityY / distance;
        }
    }

    public void draw(Canvas canvas, GameDisplay gameDisplay){
        super.draw(canvas, gameDisplay);
        healthBar.draw(canvas, gameDisplay);
        expBar.draw(canvas, gameDisplay);
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }

    public double getXVelocity() {
        return velocityX;
    }

    public double getYVelocity() {
        return velocityY;
    }

    public double getRadius(){
        return radius;
    }

//    public Room getCurrRoom() {
//        return currRoom;
//    }
//
//    public void setCurrRoom(Room room) {
//        currRoom = room;
//    }
//
//    public void scoochX(int pixels){
//        positionX+= pixels;
//    }
//
//    public void scoochY(int pixels){
//        positionY+= pixels;
//    }

    private void getRequest() {
        url = "http://coms-309-020.class.las.iastate.edu:8080/Players" + totalPlayerIds;

        // Request a string response from the provided URL.
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        JSONObject JObject;
                        //firstKillsText.setText(response);
                        try {
                            JObject = new JSONObject(response);
                            //firstKillsText.setText(response);
                            userColor = JObject.getString("color");
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                //                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                //                params.put("param1", "value1");
                //                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
       // VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }

    public double getExp() {
        return exp;
    }

    public void setExp(double exp) {
        this.exp = exp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public double getDamage() {
        return damage;
    }

    public void setDamage(double damage) {
        this.damage = damage;
    }

    public int getUserClass() {
        return userClass;
    }

    public void setUserClass(int userClass) {
        this.userClass = userClass;
    }
}
