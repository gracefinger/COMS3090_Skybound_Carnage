package com.example.androidexample;

import static com.example.androidexample.CharacterCustomization.userColorGlobal;
import static com.example.androidexample.Game.allyArrayList;

import static java.security.AccessController.getContext;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import com.example.androidexample.gameobject.Ally;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;

/*
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
 */
public class MultiPlayerGameplay extends AppCompatActivity implements WebSocketListener {

    private com.example.androidexample.Game game;
    public static int messageResponseCounter = 0;

    private String url = "ws://coms-309-020.class.las.iastate.edu:8080/multi/3";
    private String messageEcho = "";
    private boolean hasUser = false;
    private boolean xVelocityDone = false;
    private String allyXVelocity = "";
    private String allyYVelocity = "";
    private String username = "";
    private String userMessage = "";
    private String velocityMessage = "";
    private boolean usernameExists = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.home);
        setContentView(R.layout.multiplayer_gameplay);

        game = new com.example.androidexample.Game(this);
        setContentView(game);

        //String serverUrl = url;

        // Establish WebSocket connection and set listener
        WebSocketManager.getInstance().connectWebSocket(url);
        WebSocketManager.getInstance().setWebSocketListener(MultiPlayerGameplay.this);
    }

    @Override
    protected void onStart(){
        Log.d("MainActivity.java","onStart()");
        super.onStart();

    }

    @Override
    protected void onResume(){
        Log.d("MainActivity.java","onResume()");
        super.onResume();

    }

    @Override
    protected void onPause(){
        Log.d("MainActivity.java","onPause()");
        game.pause();
        super.onPause();

    }

    @Override
    protected void onStop(){
        Log.d("MainActivity.java","onStop()");
        super.onStop();

    }

    @Override
    protected void onDestroy(){
        Log.d("MainActivity.java","onDestroy()");
        super.onDestroy();

    }

    @Override
    public void onBackPressed() {
        Log.d("MainActivity.java", "onBackPressed()");
        // This prevents the back button from doing anything
        // super.onBackPressed();
    }

    @Override
    public void onWebSocketMessage(String message) {

        boolean usernameDone = false;

        if (allyArrayList.contains(username)) {
            usernameExists = true;
        } else {
            usernameExists = false;
        }

        String usernameTextString = "";
        String colorTextString = "";
        String yVelocityString = "";
        String colorString = "";

        for (int i = 0; i < message.length(); i++) {
            if (message.charAt(i) == ':' && !usernameDone) {
                username = usernameTextString;
                Log.d("Username", username);
                i++;
                usernameDone = true;
            }
            usernameTextString += message.charAt(i);

            if (usernameDone && usernameExists) {
                colorTextString += message.charAt(i);
                if (message.charAt(i) == ':' && !xVelocityDone) {
                    allyXVelocity = colorTextString;
                    Log.d("X velo", allyXVelocity);
                    i++;
                    xVelocityDone = true;
                }
            }

            if (usernameDone && xVelocityDone && usernameExists) {
                yVelocityString += message.charAt(i);
            }

            if (usernameDone && !usernameExists) {
                colorString += message.charAt(i);
            }

        }

        allyYVelocity = yVelocityString;
        Log.d("Y velo", allyYVelocity);

        double xVelDouble = Double.parseDouble(allyXVelocity);
        double yVelDouble = Double.parseDouble(allyYVelocity);



        runOnUiThread(() -> {
            //messageResponseCounter++;
            //username:message //color

            if (allyArrayList.contains(username)) {
                for (int i = 0; i < allyArrayList.size(); i++) {
                    if (allyArrayList.get(i).allyUsername.equals(username)) {
                        allyArrayList.get(i).setXVelocity(xVelDouble);
                        allyArrayList.get(i).setXVelocity(yVelDouble);
                    }
                }
            } else {
                allyArrayList.add(new Ally(1000, 500, this, 30, username));

            }
            //WebSocketManager.getInstance().sendMessage(messageEcho);
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        runOnUiThread(() -> {

        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {


        // Send the message
        WebSocketManager.getInstance().sendMessage(String.valueOf(userColorGlobal));

    }

    @Override
    public void onWebSocketError(Exception ex) {//Log.d(ex.toString());}
}
