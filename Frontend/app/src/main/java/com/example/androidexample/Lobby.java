package com.example.androidexample;

import static com.example.androidexample.CreateLobby.fromCreate;
import static com.example.androidexample.JoinLobby.fromJoin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;

public class Lobby extends AppCompatActivity{
    private Button backButton;
    private Button playButton;
    private Button lobbyChatButton;

    private TextView player1Txt, player2Txt, player3Txt, player4Txt;

    private int code, playerCount, timeLimit;
    private Button readyUpBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lobby);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            code = extras.getInt("LOBBY_CODE");
            playerCount = extras.getInt("PLAYER_COUNT");
            timeLimit = extras.getInt("TIME_LIMIT");

            player1Txt = findViewById(R.id.Player1);
            player2Txt = findViewById(R.id.Player2);
            player3Txt = findViewById(R.id.Player3);
            player4Txt = findViewById(R.id.Player4);

            if(playerCount == 4){
                player1Txt.setVisibility(View.VISIBLE);
                player2Txt.setVisibility(View.VISIBLE);
                player3Txt.setVisibility(View.VISIBLE);
                player4Txt.setVisibility(View.VISIBLE);
            }else if(playerCount == 3){
                player1Txt.setVisibility(View.VISIBLE);
                player2Txt.setVisibility(View.VISIBLE);
                player3Txt.setVisibility(View.VISIBLE);
            }else{
                player1Txt.setVisibility(View.VISIBLE);
                player2Txt.setVisibility(View.VISIBLE);
            }
        }

        backButton = findViewById(R.id.backBtn);
        playButton = findViewById(R.id.playBtn);
        lobbyChatButton = findViewById(R.id.LobbyChatButton);
        readyUpBtn = findViewById(R.id.ReadyUp);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (fromJoin) {
                    Intent intent = new Intent(Lobby.this, JoinLobby.class);
                    startActivity(intent);
                } else if (fromCreate) {
                    Intent intent = new Intent(Lobby.this, CreateLobby.class);
                    startActivity(intent);
                }
            }
        });

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Lobby.this, SinglePlayerGameplay.class);
                startActivity(intent);
            }
        });

        lobbyChatButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(Lobby.this, LobbyChat.class);
                startActivity(intent);
            }
        });

    }
}