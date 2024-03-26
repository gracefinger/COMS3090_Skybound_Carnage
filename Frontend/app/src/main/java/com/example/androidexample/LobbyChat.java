package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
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

/**
 * The LobbyChat class defines the Lobby Chat activity in which a multiplayer player can chat with other
 * player while awaiting the game to begin.
 */
public class LobbyChat extends AppCompatActivity implements WebSocketListener{
    private Button backButton;
    private Button connectButton;
    private Button sendButton;
    private Button unmuteButton;
    private Button muteButton;
    private Button applyButton;
    private EditText message;
    private EditText username;
    private TextView msgTv;
    private Boolean isMuted = false;

    private String base_URL = "ws://10.0.2.2:8080/chat/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lobby_chat);

        username = findViewById(R.id.usernameETX);
        message = findViewById(R.id.messageETX);
        backButton = findViewById(R.id.backButton);
        connectButton = findViewById(R.id.connectButton);
        sendButton = findViewById(R.id.sendButton);
        msgTv = findViewById(R.id.chatTextBox);
        muteButton = findViewById(R.id.muteButton);
        unmuteButton = findViewById(R.id.unmuteButton);
        applyButton = findViewById(R.id.applyButton);

        msgTv.setMovementMethod(new ScrollingMovementMethod());

        connectButton.setOnClickListener(view -> {
            String serverUrl = base_URL + username.getText().toString();

            // Establish WebSocket connection and set listener
            WebSocketManager.getInstance().connectWebSocket(serverUrl);
            WebSocketManager.getInstance().setWebSocketListener(LobbyChat.this);
        });

        sendButton.setOnClickListener(v -> {
            try {

                // send message
                WebSocketManager.getInstance().sendMessage(message.getText().toString());
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage().toString());
            }
        });

        muteButton.setOnClickListener(v -> {
            isMuted = true;
        });

        unmuteButton.setOnClickListener(v -> {
            isMuted = false;
        });

        applyButton.setOnClickListener(v -> {
            if (isMuted) {
                msgTv.setText("");
            }
        });


        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(LobbyChat.this, Lobby.class);
                startActivity(intent);
            }
        });

        /*
        connectButton.setOnClickListener(new View.OnClickListener() {
            String serverUrl = base_URL + username.getText().toString();

            // Establish WebSocket connection and set listener
            WebSocketManager.getInstance().connectWebSocket(serverUrl);
            WebSocketManager.getInstance().setWebSocketListener(MainActivity.this);
            @Override
            public void onClick(View v) {
                //Will go to gameplay eventually, nowhere for now
            }
        }); */

        /*
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Lobby.this, LobbyChat.class);
                startActivity(intent);
            }
        });*/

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