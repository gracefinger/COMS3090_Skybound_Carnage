package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import org.java_websocket.handshake.ServerHandshake;
import org.w3c.dom.Text;

public class ReadyUp extends AppCompatActivity implements WebSocketListener {
    private Button player1ReadyBtn, player2ReadyBtn, player3ReadyBtn, player4ReadyBtn;
    private Button playBtn;
    private Button wave;
    private TextView player1Status, player2Status, player3Status, player4Status;

    private boolean is1ready = false;
    private boolean is2ready = false;
    private boolean is3ready = false;
    private boolean is4ready = false;
    private TextView msgTv; //chat box

    private String base_URL = "ws://10.0.2.2:8080/chat/";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ready_up);

        player1Status = findViewById(R.id.player1StatusText);
        player2Status = findViewById(R.id.player2StatusText);
        player3Status = findViewById(R.id.player3StatusText);
        player4Status = findViewById(R.id.player4StatusText);

        player1ReadyBtn = findViewById(R.id.player1ReadyButton);
        player2ReadyBtn = findViewById(R.id.player2ReadyButton);
        player3ReadyBtn = findViewById(R.id.player3ReadyButton);
        player4ReadyBtn = findViewById(R.id.player4ReadyButton);

        playBtn = findViewById(R.id.play_button);

        wave = findViewById(R.id.wave);

        msgTv = findViewById(R.id.readyChatTextBox);

        /* connect this activity to the websocket instance */
        WebSocketManager2.getInstance().setWebSocketListener(ReadyUp.this);

        player1ReadyBtn.setOnClickListener(view -> {
            String serverUrl = base_URL + "player1";

            // Establish WebSocket connection and set listener
            WebSocketManager2.getInstance().connectWebSocket(serverUrl);
            WebSocketManager2.getInstance().setWebSocketListener(ReadyUp.this);

            //mark player 1 as ready
            is1ready = true;
            player1Status.setText("Ready!");

            if(is1ready && is2ready && is3ready && is4ready){
                playBtn.setVisibility(View.VISIBLE);
                try {
                    String msg = "All players ready!";
                    // send message
                    WebSocketManager2.getInstance().sendMessage(msg);
                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage().toString());
                }
            }
        });

        player2ReadyBtn.setOnClickListener(view -> {
            String serverUrl = base_URL + "player2";

            // Establish WebSocket connection and set listener
            WebSocketManager2.getInstance().connectWebSocket(serverUrl);
            WebSocketManager2.getInstance().setWebSocketListener(ReadyUp.this);

            //mark player 2 as ready
            is2ready = true;
            player2Status.setText("Ready!");

            if(is1ready && is2ready && is3ready && is4ready){
                playBtn.setVisibility(View.VISIBLE);
                try {
                    String msg = "All players ready!";
                    // send message
                    WebSocketManager2.getInstance().sendMessage(msg);
                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage().toString());
                }
            }
        });

        player3ReadyBtn.setOnClickListener(view -> {
            String serverUrl = base_URL + "player3";

            // Establish WebSocket connection and set listener
            WebSocketManager2.getInstance().connectWebSocket(serverUrl);
            WebSocketManager2.getInstance().setWebSocketListener(ReadyUp.this);

            //mark player 1 as ready
            is3ready = true;
            player3Status.setText("Ready!");

            if(is1ready && is2ready && is3ready && is4ready){
                playBtn.setVisibility(View.VISIBLE);
                try {
                    String msg = "All players ready!";
                    // send message
                    WebSocketManager2.getInstance().sendMessage(msg);
                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage().toString());
                }
            }
        });

        player4ReadyBtn.setOnClickListener(view -> {
            String serverUrl = base_URL + "player4";

            // Establish WebSocket connection and set listener
            WebSocketManager2.getInstance().connectWebSocket(serverUrl);
            WebSocketManager2.getInstance().setWebSocketListener(ReadyUp.this);

            //mark player 1 as ready
            is4ready = true;
            player4Status.setText("Ready!");

            if(is1ready && is2ready && is3ready && is4ready){
                playBtn.setVisibility(View.VISIBLE);
                try {
                    String msg = "All players ready!";
                    // send message
                    WebSocketManager2.getInstance().sendMessage(msg);
                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage().toString());
                }
            }
        });

        wave.setOnClickListener(view -> {
            //send ready message to chat
            String message = "Hey guys!";
            try {
                // send message
                WebSocketManager2.getInstance().sendMessage(message);
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage().toString());
            }
        });

        playBtn.setOnClickListener(view -> {
            //send ready message to chat
            String message = "All players ready!";
            try {
                // send message
                WebSocketManager2.getInstance().sendMessage(message);
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage().toString());
            }
        });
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
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}

