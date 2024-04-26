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
import java.util.Locale;
import java.util.Map;

public class Leaderboard extends AppCompatActivity {

    //STRICTLY USED FOR LINCOLN'S LEADERBOARD TESTING
    public static boolean lifetimeGetInitiated = false;
    public static boolean globalGetInitiated = false;
    public static boolean localGetInitiated = false;
    public static boolean isLeaderboardTest = false;




    private TextView rank; //variable holding player's rank
    private TextView name; //variable holding player's name
    private TextView floor; //variable holding player's floor
    private TextView time; //variable holding player's completion time
    private TextView leaderboard; //variable holding leaderboard textview in xml
    private TextView kills;
    private TextView levels;

    private Button backBtn; //Takes user back to main screen
    private TextView textBox;
    private String playerStats;
    private int rankCounter;
    private String JsonString;
    private int semiColonCounter = 0;
    private boolean setTextUsed = false;

    private String textBoxString = "";
    private int nameLength = 0;
    private int floorLength = 0;
    private int timeLength = 0;
    private int killLength = 0;
    private int levelLength = 0;
    private boolean notFirstRankFloor = false;
    private boolean notFirstRankTime = false;
    private boolean notFirstRankKills = false;
    private boolean isFirstClickLifetime = true;
    //private boolean isFirstClickGlobalLocal = true;
    private boolean lifetimeToGlobalLocal = false;

    private Button localBtn;
    private Button globalBtn;
    private Button lifetimeBtn;


    private String url;
    //private String globalurl = "https://5351d551-1e3e-4908-ae9b-4c15882c75a0.mock.pstmn.io/Stats/global"; //might be without the s at the end

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard);



        //Initializing the other textview objects
        rank = findViewById(R.id.rank);
        name = findViewById(R.id.name); //link to top message in XML
        floor = findViewById(R.id.floor);
        time = findViewById(R.id.time);
        leaderboard = findViewById(R.id.leaderboard);
        textBox = findViewById(R.id.chatTextBox);
        kills = findViewById(R.id.kills);
        levels = findViewById(R.id.level);

        //Button that takes user back to main screen
        backBtn = findViewById(R.id.backBtn);
        localBtn = findViewById(R.id.localBtn);
        globalBtn = findViewById(R.id.globalBtn);
        lifetimeBtn = findViewById(R.id.lifetimeBtn);

        textBox.setMovementMethod(new ScrollingMovementMethod());

        //FOR LINCOLN TESTING PURPOSES
        if (isLeaderboardTest) {
            User testUser = new User(56765, "tempUser", "tempUser");
            User.id = testUser.getId();
            isLeaderboardTest = false;
        }



        //globalLocalGetRequest();

        //textBox.setText("hello");


        /* click listener on signup button pressed */
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Leaderboard.this, Home.class);
                intent.putExtra("IS_LOGGED_IN", true);
                startActivity(intent);  // go to SignupActivity
            }
        });

        globalBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rank.setText("Rank");
                name.setText("Name");
                floor.setText("Floor");
                time.setText("Time");
                kills.setText("Kills");
                levels.setText("Level");

                textBox.setText("");
                url = "http://coms-309-020.class.las.iastate.edu:8080/Stats/global";
                globalLocalGetRequest();
                globalGetInitiated = true;
            }
        });

        localBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rank.setText("Rank");
                name.setText("Name");
                floor.setText("Floor");
                time.setText("Time");
                kills.setText("Kills");
                levels.setText("Level");

                textBox.setText("");
                //url = "https://5351d551-1e3e-4908-ae9b-4c15882c75a0.mock.pstmn.io/Stats/global";
                url = "http://coms-309-020.class.las.iastate.edu:8080/Stats/local/" + User.id;
                globalLocalGetRequest();
                localGetInitiated = true;
            }
        });

        lifetimeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rank.setText("Kills");
                name.setText("Levels");
                floor.setText("Floors");
                time.setText("");
                kills.setText("");
                levels.setText("");
                //floors.setText()


                textBox.setText("");
                //url = "http://coms-309-020.class.las.iastate.edu:8080/Stats/lifetime/" + Signup.GlobalAccId;
                url = "http://coms-309-020.class.las.iastate.edu:8080/Stats/lifetime/" + User.id;
                lifetimeGetRequest();
                lifetimeGetInitiated = true;
            }
        });
    }


    private void globalLocalGetRequest () {

        // Request a string response from the provided URL.
        StringRequest response = new StringRequest(Request.Method.GET, url,

                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            rankCounter = 1;
                            semiColonCounter = 0;
                            textBoxString = "     " + rankCounter + "     ";
                            //floorLength = -2;
                            //killLength = -2;
                            //levelLength = -2;
                            for(int i = 1; i < response.length(); i++) {
                                textBoxString += response.charAt(i);
                                //textBoxString += nameLength;
                                if (response.charAt(i) == ';') {
                                    if (semiColonCounter == 0) {
                                        nameLength--;
                                        //textBoxString = textBoxString.substring(0, i - 1);
                                        //textBoxString += nameLength;
                                        for (int j = 0; j < 9-nameLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        nameLength = -2;
                                    } else if (semiColonCounter == 1) {
                                        if (notFirstRankFloor == false) {
                                            textBoxString += "  ";
                                            notFirstRankFloor = true;
                                        }
                                        for (int j = 0; j < 6-floorLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        floorLength = -2;
                                    } else if (semiColonCounter == 2) {
                                        if (notFirstRankTime == false) {
                                            textBoxString += "  ";
                                            notFirstRankTime = true;
                                        }
                                        for (int j = 0; j < 7-timeLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        timeLength = -2;
                                    } else if (semiColonCounter == 3) {
                                        if (notFirstRankKills == false ) {
                                            textBoxString += "  ";
                                            notFirstRankKills = true;
                                        }
                                        /*if (lifetimeToGlobalLocal == true) {
                                            killLength -= 2;
                                            lifetimeToGlobalLocal = false;
                                        }*/
                                        /*if (lifetimeToGlobalLocal) {
                                            textBoxString += "  ";
                                            lifetimeToGlobalLocal = false;
                                        }*/
                                        for (int j = 0; j < 6-killLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        killLength = -2;
                                    } else if (semiColonCounter == 4) {
                                        for (int j = 0; j < 5-levelLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        levelLength = -2;
                                    }
                                    semiColonCounter++;
                                }

                                if (semiColonCounter == 0){
                                    nameLength++;
                                } else if (semiColonCounter == 1) {
                                    floorLength++;
                                } else if (semiColonCounter == 2) {
                                    timeLength++;
                                } else if (semiColonCounter == 3) {
                                    killLength++;
                                } else if (semiColonCounter == 4) {
                                    levelLength++;
                                }

                                if (semiColonCounter == 5) {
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
                                    rankCounter++;
                                    textBoxString = "     " + rankCounter + "     ";
                                }
                            }
                            /*notFirstRankTime = false;
                            notFirstRankFloor = false;
                            notFirstRankKills = false;*/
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







    private void lifetimeGetRequest () {

        // Request a string response from the provided URL.
        StringRequest response = new StringRequest(Request.Method.GET, url,

                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            //lifetimeGetInitiated = true;
                            semiColonCounter = 0;
                            rankCounter = 1;
                            textBoxString = "    ";
                            for(int i = 0; i < response.length(); i++) {
                                textBoxString += response.charAt(i);
                                //textBoxString += nameLength;
                                if (response.charAt(i) == ';') {
                                    if (semiColonCounter == 0) {
                                        if (isFirstClickLifetime) {
                                            killLength -= 2;
                                            isFirstClickLifetime = false;
                                        }
                                        for (int j = 0; j < 7-killLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        killLength = 0;
                                    } else if (semiColonCounter == 1) {
                                        if (notFirstRankFloor == false) {
                                            textBoxString += "  ";
                                            notFirstRankFloor = true;
                                        }
                                        for (int j = 0; j < 6-levelLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        levelLength = -2;
                                    } /*else if (semiColonCounter == 2) {
                                        if (notFirstRankTime == false) {
                                            textBoxString += "  ";
                                            notFirstRankTime = true;
                                        }
                                        for (int j = 0; j < 7-floorLength; j++) {
                                            textBoxString = textBoxString + " ";
                                        }
                                        floorLength = -2;
                                    } */
                                    semiColonCounter++;
                                }

                                if (semiColonCounter == 0){
                                    killLength++;
                                } else if (semiColonCounter == 1) {
                                    levelLength++;
                                } else if (semiColonCounter == 2) {
                                    floorLength++;
                                }

                                if (semiColonCounter == 3) {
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
                                    floorLength = -2;
                                    levelLength = -2;
                                    //killLength = -2;
                                    //textBoxString = "     ";
                                    lifetimeToGlobalLocal = true;
                                }
                            }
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
}