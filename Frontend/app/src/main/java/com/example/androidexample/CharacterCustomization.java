package com.example.androidexample;

import static com.example.androidexample.User.id;
import static com.example.androidexample.gameobject.Player.playerIdArray;
import static com.example.androidexample.gameobject.Player.totalPlayerIds;

import static java.security.AccessController.getContext;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class CharacterCustomization extends AppCompatActivity{

    private String method;
    private User user;
    private TextView nameText;
    private Button doneBtn;
    private String url = "";
    private String classText = "";
    private String userDifficulty = "";
    private int userDifficultyInt = 0;

    private String userColor = "";
    private int userColorInt = 0;
    private int userClassInt = 0; //FOR SENDING CLASS TO THE BACKEND, MELEE = 1, RANGED = 2, MAGIC = 3
    public static int userColorGlobal = R.color.blue;

    public static int userClassGlobal = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.character_customization);

        //nameText = findViewById(R.id.character_name_text);
        doneBtn = findViewById(R.id.doneButton);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            user = (User)extras.getSerializable("USER"); //user comes from Login
            nameText.setText(user.getUsername());
        }
        
        Spinner spColor = findViewById(R.id.spColor);
        String[] colors = new String[]{"red", "magenta", "blue"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, colors);
        spColor.setAdapter(adapter);
        spColor.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                method = (String) parent.getItemAtPosition(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                method = "red";
            }
        });

        //color spinner
        Spinner spClass = findViewById(R.id.spClass);
        String[] classSelect = new String[]{"melee", "ranged", "magic"};
        ArrayAdapter<String> adapterClass = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, classSelect);
        spClass.setAdapter(adapterClass);
        spClass.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                method = (String) parent.getItemAtPosition(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                method = "red";
            }
        });

        //color spinner
        Spinner spDifficulty = findViewById(R.id.spDifficulty);
        String[] difficultySelect = new String[]{"easy", "medium", "hard"};
        ArrayAdapter<String> adapterDifficulty = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, difficultySelect);
        spDifficulty.setAdapter(adapterDifficulty);
        spDifficulty.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                method = (String) parent.getItemAtPosition(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                method = "easy";
            }
        });

        /* click listener on done button pressed */
        doneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when done button is pressed, use intent to switch to Game Mode Select*/
                classText = spClass.getSelectedItem().toString();
                userColor = spColor.getSelectedItem().toString();
                userDifficulty = spDifficulty.getSelectedItem().toString();
                postRequest();
                Intent intent = new Intent(CharacterCustomization.this, GameModeSelect.class);
                startActivity(intent);
            }
        });
    }



    private void postRequest() {

        Log.d("USERID", String.valueOf(User.id));

        url = "http://coms-309-020.class.las.iastate.edu:8080/" + User.id + "/Players";
        Log.d("url", url);

        if (userColor.equals("red")) {
            userColorInt = 1;
            userColorGlobal =  R.color.red;
        } else if (userColor.equals("magenta")) {
            userColorInt = 2;
            userColorGlobal = R.color.magenta;
        } else if (userColor.equals("blue")) {
            userColorInt = 3;
            userColorGlobal = R.color.blue;
        }

        if (classText.equals("melee")) {
            userClassGlobal = 1;
        } else if (classText.equals("ranged")) {
            userClassGlobal = 2;
        } else if (classText.equals("magic")) {
            userClassGlobal = 3;
        }

        Log.d("user diff", userDifficulty);

        if (userDifficulty.equals("easy")) {
            userDifficultyInt = 1;
        } else if (userDifficulty.equals("medium")) {
            userDifficultyInt = 2;
        } else if (userDifficulty.equals("hard")) {
            userDifficultyInt = 3;
        }




        // Convert input to JSONObject
        JSONObject putBody = new JSONObject();
        try{
            putBody.put("color", userColorInt);
            putBody.put("difficulty", userDifficultyInt);
            //putBody.put("class", userClassGlobal);
            putBody.put("health", 100);
            putBody.put("isSingleplayer", true);
            putBody.put("level", 1);
            //putBody.put("saveId", 2);
            putBody.put("shape", 3);
            putBody.put("xp", 0);
            putBody.put("active", true);
            Log.d("Volley Array", putBody.toString());
        } catch (Exception e){
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                url,
                putBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        //playerIdArray[totalPlayerIds] = response.toString();
                        //totalPlayerIds++;
                        //Log.d("Volley Array", response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("Volley Array", error.toString());
                    }
                }
        ){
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
    }
}
