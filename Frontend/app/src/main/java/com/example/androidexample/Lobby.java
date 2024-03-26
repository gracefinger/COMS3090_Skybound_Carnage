package com.example.androidexample;

import static com.example.androidexample.CreateLobby.fromCreate;
import static com.example.androidexample.JoinLobby.fromJoin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

/**
 * The Lobby class defines the Lobby activity in which a multiplayer player awaits the game to begin.
 */
public class Lobby extends AppCompatActivity{
    private Button backButton;
    private Button playButton;
    private Button lobbyChatButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lobby);

        backButton = findViewById(R.id.backBtn);
        playButton = findViewById(R.id.playBtn);
        lobbyChatButton = findViewById(R.id.LobbyChatButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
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