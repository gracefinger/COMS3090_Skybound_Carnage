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

public class LobbyChat extends AppCompatActivity implements WebSocketListener{
    private static final int MAX_PLAYERS = 4;
    private Button backButton;
    private Button connectButton;
    private Button sendButton;
    private Button readyButton;
    private EditText message;
    private EditText username;
    private TextView msgTv;
    private int numPlayers = 0;

    private static final String noPlayer = "Empty";
    private static final String playerNotReady = "Player Not Ready";
    private static final String playerReady = "Ready";
    private String[] players = {"", "", "", ""};
    private String[] statuses = {noPlayer, noPlayer, noPlayer, noPlayer};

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
        //readyButton = findViewById(R.id.readyBtn);
        msgTv = findViewById(R.id.chatTextBox);

        connectButton.setOnClickListener(view -> {
            String serverUrl = base_URL + username.getText().toString();

            // Establish WebSocket connection and set listener
            WebSocketManager.getInstance().connectWebSocket(serverUrl);
            WebSocketManager.getInstance().setWebSocketListener(LobbyChat.this);

//            //this is simply here for mini-demo functionality - modify later (Gracie)
//            if(numPlayers < MAX_PLAYERS){
//                players[numPlayers] = username.getText().toString();
//                statuses[numPlayers] = playerNotReady;
//                numPlayers++;
//                // Establish WebSocket connection and set listener
//                WebSocketManager.getInstance().connectWebSocket(serverUrl);
//                WebSocketManager.getInstance().setWebSocketListener(LobbyChat.this);
//            }else{
//                Toast.makeText(getApplicationContext(), "Lobby is full.", Toast.LENGTH_LONG).show();
//            }
        });

        sendButton.setOnClickListener(v -> {
            try {

                // send message
                WebSocketManager.getInstance().sendMessage(message.getText().toString());
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage().toString());
            }
        });

//        readyButton.setOnClickListener(v -> {
//            try {
//                String str = "User is ready to play!";
//                // send message that user has readied up
//                WebSocketManager.getInstance().sendMessage(str);
//
//                //add ready status to according player array
//                for(int i = 0; i < MAX_PLAYERS; i++){
//                    if(players[i].equals(username.getText().toString())){
//                        statuses[i] = playerReady;
//                    }
//                }
//            } catch (Exception e) {
//                Log.d("ExceptionSendMessage:", e.getMessage().toString());
//            }
//        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(LobbyChat.this, Lobby.class);
                intent.putExtra("PLAYERS_ARRAY", players);  // key-value to pass to the Lobby
                intent.putExtra("STATUS_ARRAY", statuses);  // key-value to pass to the Lobby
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