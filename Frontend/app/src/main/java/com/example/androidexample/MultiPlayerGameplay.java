package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import org.java_websocket.handshake.ServerHandshake;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);

        game = new com.example.androidexample.Game(this);
        setContentView(game);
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
        /**
         * In Android, all UI-related operations must be performed on the main UI thread
         * to ensure smooth and responsive user interfaces. The 'runOnUiThread' method
         * is used to post a runnable to the UI thread's message queue, allowing UI updates
         * to occur safely from a background or non-UI thread.
         */
        runOnUiThread(() -> {
                String s = msgTv.getText().toString();
                msgTv.setText(s + "\n"+message);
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
