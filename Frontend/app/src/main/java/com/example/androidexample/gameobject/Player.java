package com.example.androidexample.gameobject;

import android.content.Context;
import android.graphics.Canvas;
import android.util.Log;

import androidx.core.content.ContextCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.example.androidexample.GameDisplay;
import com.example.androidexample.GameLoop;
import com.example.androidexample.LobbyChat;
import com.example.androidexample.VolleySingleton;
import com.example.androidexample.WebSocketListener;
import com.example.androidexample.WebSocketManager;
import com.example.androidexample.gamepanel.HealthBar;
import com.example.androidexample.gamepanel.Joystick;
import com.example.androidexample.R;
import com.example.androidexample.Utils;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import org.java_websocket.client.WebSocketClient;

import java.net.URI;

//Main player, extends Circle, which extends GameObject
public class Player extends Circle implements WebSocketListener {
    public static final int MAX_HEALTH_POINTS = 20;
    private static final double SPEED_PIXELS_PER_SECOND = 40.0;
    //WILL HAVE TO ACCOUNT FOR PLAYER MOVEMENT SPEED VARIABLE
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;
    private final Joystick joystick;
    private HealthBar healthBar;
    private int healthPoints;
    private String url;


    public static String[] playerIdArray = new String[3];
    public static int totalPlayerIds = 1;

    private String userColor;
    public Player(double positionX, double positionY, double radius, Context context, Joystick joystick, int pColor){
        super(positionX, positionY, context, ContextCompat.getColor(context, pColor), radius);
        this.joystick = joystick;
        this.healthBar = new HealthBar(this, context);
        this.healthPoints = MAX_HEALTH_POINTS;
        //this.userColor = userColor;
    }



    public void update() {
        //Update velocity based on actuator of joystick
        velocityX = joystick.getActuatorX() * MAX_SPEED;
        velocityY = joystick.getActuatorY() * MAX_SPEED;

        //Update position
        positionX += velocityX;
        positionY += velocityY;

        //WE NEED TO BROADCAST ON THE WEBSOCKET OUR VELOCITY X AND VELOCITY Y
        //SO THAT OTHER PLAYERS CAN GET THEM
        String serverUrl = base_URL + username.getText().toString();

        // Establish WebSocket connection and set listener
        WebSocketManager.getInstance().connectWebSocket(serverUrl);
        WebSocketManager.getInstance().setWebSocketListener(Player.this);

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
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public void setHealthPoints(int healthPoints) {
        this.healthPoints = healthPoints;
    }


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








    @Override
    public void onWebSocketMessage(String message) {
        /**
         * In Android, all UI-related operations must be performed on the main UI thread
         * to ensure smooth and responsive user interfaces. The 'runOnUiThread' method
         * is used to post a runnable to the UI thread's message queue, allowing UI updates
         * to occur safely from a background or non-UI thread.
         */
        runOnUiThread(() -> {
            if(isMuted == false) {
                String s = msgTv.getText().toString();
                msgTv.setText(s + "\n"+message);
            }
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        String closedBy = remote ? "server" : "local";
        runOnUiThread(() -> {
            String s = msgTv.getText().toString();
            msgTv.setText(s + "---\nconnection closed by " + closedBy + "\nreason: " + reason);
        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {
        msgTv.setText("Salutations!");
    }

    @Override
    public void onWebSocketError(Exception ex) {}
}
