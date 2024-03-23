package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class GameModeSelect extends AppCompatActivity{

    private Button mPlayerBtn, sPlayerBtn, changeAvatarBtn, exitGameBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.game_mode_select);            // link to Login activity XML

        mPlayerBtn = findViewById(R.id.multiplayer_btn);
        sPlayerBtn = findViewById(R.id.singleplayer_btn);
        changeAvatarBtn = findViewById(R.id.change_avatar_btn);
        exitGameBtn = findViewById(R.id.exit_game_btn);

        mPlayerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when multiplayer button is pressed, use intent to switch to join/create lobby Activity */
                Intent intent = new Intent(GameModeSelect.this, JoinOrCreateLobby.class);
                startActivity(intent);
            }
        });

        sPlayerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when singlePlayer button is pressed, use intent to switch to singleplayer gameplay Activity */
                Intent intent = new Intent(GameModeSelect.this, SinglePlayerGameplay.class);
                startActivity(intent);
            }
        });

        changeAvatarBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameModeSelect.this, CharacterCustomization.class);
                startActivity(intent);  // go to Character Customization
            }
        });

        exitGameBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameModeSelect.this, Home.class);
                startActivity(intent);  // go to Home
            }
        });

    }

}
