package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.util.HashMap;
import java.util.Map;

public class PlayerSelection extends AppCompatActivity{
    private Button backButton;
    private Button firstSelectButton;
    private Button secondSelectButton;
    private Button thirdSelectButton;
    private TextView firstKillsText;
    private TextView secondKillsText;
    private TextView thirdKillsText;
    private TextView firstLevelText;
    private TextView secondLevelText;
    private TextView thirdLevelText;
    private TextView firstFloorsText;
    private TextView secondFloorsText;
    private TextView thirdFloorsText;

    //private String url = "http://coms-309-020.class.las.iastate.edu:8080/Leaderboards";
    private String url = "https://5351d551-1e3e-4908-ae9b-4c15882c75a0.mock.pstmn.io/Stats/playerdata";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.player_selection);

        backButton = findViewById(R.id.BackBtn);
        firstSelectButton = findViewById(R.id.selectBtn1);
        secondSelectButton = findViewById(R.id.selectBtn2);
        thirdSelectButton = findViewById(R.id.selectBtn3);

        firstKillsText = findViewById(R.id.player1Kills);
        firstLevelText = findViewById(R.id.player1Level);
        firstFloorsText = findViewById(R.id.player1Floors);

        secondKillsText = findViewById(R.id.player2Kills);
        secondLevelText = findViewById(R.id.player2Level);
        secondFloorsText = findViewById(R.id.player2Floors);

        thirdKillsText = findViewById(R.id.player3Kills);
        thirdLevelText = findViewById(R.id.player3Level);
        thirdFloorsText = findViewById(R.id.player3Floors);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(PlayerSelection.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

        firstSelectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(PlayerSelection.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

        secondSelectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(PlayerSelection.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

        thirdSelectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(PlayerSelection.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

        firstKillsText.setMovementMethod(new ScrollingMovementMethod());

        getRequest();

    }


    private void getRequest() {

        // Request a string response from the provided URL.
        JsonObjectRequest stringRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            for (int i = 0; i < response.length(); i++) {
                                int id = response.getInt("id");
                                if (id == 1) {
                                    firstKillsText.setText(response.getInt("kills"));
                                    firstLevelText.setText(response.getInt("level"));
                                    firstFloorsText.setText(response.getInt("floor"));
                                } else if (id == 2) {
                                    secondKillsText.setText(response.getInt("kills"));
                                    secondLevelText.setText(response.getInt("level"));
                                    secondFloorsText.setText(response.getInt("floor"));
                                } else if (id == 3) {
                                    thirdKillsText.setText(response.getInt("kills"));
                                    thirdLevelText.setText(response.getInt("level"));
                                    thirdFloorsText.setText(response.getInt("floor"));
                                }
                            }
                        } catch (JSONException e) {

                        }
                        //String kills = response.
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        firstKillsText.setText(error.toString());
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }
}