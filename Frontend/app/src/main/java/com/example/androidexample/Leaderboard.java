package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Leaderboard extends AppCompatActivity {

    private TextView Row0Col0; //variable holding text in row 0, column 0 of the grid
    private TextView Row1Col0; //variable holding text in row 1, column 0 of the grid
    private TextView Row2Col0; //variable holding text in row 2, column 0 of the grid
    private TextView Row0Col1; //variable holding text in row 0, column 1 of the grid
    private TextView Row1Col1; //variable holding text in row 1, column 1 of the grid
    private TextView Row2Col1; //variable holding text in row 2, column 1 of the grid
    private TextView Row0Col2; //variable holding text in row 0, column 2 of the grid
    private TextView Row1Col2; //variable holding text in row 1, column 2 of the grid
    private TextView Row2Col2; //variable holding text in row 2, column 2 of the grid
    private TextView Row0Col3; //variable holding text in row 0, column 3 of the grid
    private TextView Row1Col3; //variable holding text in row 1, column 3 of the grid
    private TextView Row2Col3; //variable holding text in row 2, column 3 of the grid
    private String rank1;
    private String rank2;
    private String rank3;
    private String name1;
    private String name2;
    private String name3;
    private String floor1;
    private String floor2;
    private String floor3;
    private String time1;
    private String time2;
    private String time3;


    private TextView rank; //variable holding player's rank
    private TextView name; //variable holding player's name
    private TextView floor; //variable holding player's floor
    private TextView time; //variable holding player's completion time
    private TextView leaderboard; //variable holding leaderboard textview in xml

    private Button backBtn; //Takes user back to main screen
    private TextView textBox;
    private String playerStats;
    private int rankCounter = 0;
    private String JsonString;
    private int semiColonCounter = 0;
    private boolean setTextUsed = false;

    private String textBoxString = "";
    private int nameLength = 0;

    //private String url = "http://coms-309-020.class.las.iastate.edu:8080/Stats/global"; //might be without the s at the end
    private String url = "https://5351d551-1e3e-4908-ae9b-4c15882c75a0.mock.pstmn.io/Stats/global"; //might be without the s at the end

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard);


        /*
        //Initializing each text block on the grid
        //Column 0 is Rank
        Row0Col0 = findViewById(R.id.Row0Col0);
        Row1Col0 = findViewById(R.id.Row1Col0);
        Row2Col0 = findViewById(R.id.Row2Col0);

        //Column 1 is Name
        Row0Col1 = findViewById(R.id.Row0Col1);
        Row1Col1 = findViewById(R.id.Row1Col1);
        Row2Col1 = findViewById(R.id.Row2Col1);

        //Column 2 is Floor
        Row0Col2 = findViewById(R.id.Row0Col2);
        Row1Col2 = findViewById(R.id.Row1Col2);
        Row2Col2 = findViewById(R.id.Row2Col2);

        //Column 3 is Time
        Row0Col3 = findViewById(R.id.Row0Col3);
        Row1Col3 = findViewById(R.id.Row1Col3);
        Row2Col3 = findViewById(R.id.Row2Col3); */

        //Initializing the other textview objects
        rank = findViewById(R.id.rank);
        name = findViewById(R.id.name); //link to top message in XML
        floor = findViewById(R.id.floor);
        time = findViewById(R.id.time);
        leaderboard = findViewById(R.id.leaderboard);
        textBox = findViewById(R.id.chatTextBox);

        //Button that takes user back to main screen
        backBtn = findViewById(R.id.backBtn);

        textBox.setMovementMethod(new ScrollingMovementMethod());

        //textBox.setText("hello");

        //GET REQUEST USED TO GET INFORMATION FROM BACKEND TO PUT ONTO SCREEN
        getRequest();

        //textBox.setText("hello");


        /* click listener on signup button pressed */
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //when signup button is pressed, use intent to switch to Signup Activity
                Intent intent = new Intent(Leaderboard.this, Home.class);
                startActivity(intent);  // go to SignupActivity
            }
        });
    }

    public static String padWithSpaces(String input, int width) {
        return String.format("%-" + width + "s", input);
    }


    private void getRequest () {

        // Request a string response from the provided URL.
        StringRequest response = new StringRequest(Request.Method.GET, url,

                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            for(int i = 0; i < response.length(); i++) {
                                textBoxString += response.charAt(i);
                                if (response.charAt(i) == ';') {
                                    //textBoxString += "        ";
                                    if (semiColonCounter == 0) {
                                        textBoxString += "                  ";
                                    } else if (semiColonCounter == 1) {
                                        for (int j = 0; j < 20-nameLength; j++) {
                                            textBoxString += " ";
                                        }
                                        nameLength = 0;
                                    } else if (semiColonCounter == 2) {
                                        textBoxString += "                  ";
                                    }
                                    semiColonCounter++;
                                }

                                if (semiColonCounter == 1){
                                    nameLength++;
                                }

                                if (semiColonCounter == 4) {
                                    textBoxString = textBoxString.replace(";", " ");
                                    textBoxString = textBoxString.replace("\"", "");
                                    textBoxString = textBoxString.replace(",", "");
                                    textBoxString = textBoxString.replace("[", "");
                                    if (setTextUsed) {
                                        //textBoxString += ' ';
                                        textBox.append(textBoxString + '\n');
                                    } else {
                                        textBox.setText(textBoxString + '\n');
                                        setTextUsed = true;
                                   }
                                    semiColonCounter = 0;
                                    textBoxString = "";
                                }
                            }

//                            if (response.charAt(i) == ';') {
//                                textBoxString.replace(";", " ");
//                                semiColonCounter++;
//                            }
                        } catch (ClassCastException e) {
                            e.printStackTrace();
                        }


                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        textBox.setText(error.toString());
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(response);
    }

    /*
    private void makeJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String name = response.getString("name");
                            String email = response.getString("email");
                            String phone = response.getString("phone");
                            textBox.setText("hello");




                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        textBox.setText(error.toString());
                    }
                }
        ) {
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    } */
}