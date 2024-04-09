package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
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
    public static int globalPlayerId = 0;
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
    private String textBoxString;
    private String firstUserId;
    private String secondUserId;
    private String thirdUserId;
    private int stringIterator = 0;
    private int playerIterator = 0;
    private boolean didPlayerIterate = false;

    private boolean firstPlayerExists = false;
    private boolean secondPlayerExists = false;
    private boolean thirdPlayerExists = false;

    private String literalLevelText = "Level: ";
    private String literalKillsText = "Kills: ";
    private String literalFloorsText = "Floors: ";
    private String printString = "";
    private String buttonText;

    public static Boolean firstButtonSelected = false;
    public static Boolean secondButtonSelected = false;
    public static Boolean thirdButtonSelected = false;

    private Button firstDeleteButton;
    private Button secondDeleteButton;
    private Button thirdDeleteButton;

    private boolean firstDeleteButtonPressed = false;
    private boolean secondDeleteButtonPressed = false;
    private boolean thirdDeleteButtonPressed = false;


    //FOLLOWING VARIABLES ARE FOR GETTING THE USER DATA SO I CAN PUT IT
    //BACK INTO A PUT REQUEST TO UPDATE THE ISACTIVE VARIABLE, BUT I NEED
    //ALL VARIABLES IN PUT REQUEST
    private String userColor;
    private int userShape;
    private double userHealth;
    private double userXp;
    private int userDifficulty;
    private int userLevel;
    private boolean userIsSinglePlayer;
    private boolean userIsActive;

    private JSONObject JObject = new JSONObject();




    private String url = "http://coms-309-020.class.las.iastate.edu:8080/Players/Play/" + User.id;
    //private String url = "https://5351d551-1e3e-4908-ae9b-4c15882c75a0.mock.pstmn.io/Stats/playerdata";
    private String deleteUrl = "http://coms-309-020.class.las.iastate.edu:8080/Players";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.player_selection);

        backButton = findViewById(R.id.BackBtn);
        firstSelectButton = findViewById(R.id.selectBtn1);
        secondSelectButton = findViewById(R.id.selectBtn2);
        thirdSelectButton = findViewById(R.id.selectBtn3);

        firstDeleteButton = findViewById(R.id.deleteBtn1);
        secondDeleteButton = findViewById(R.id.deleteBtn2);
        thirdDeleteButton = findViewById(R.id.deleteBtn3);

        firstKillsText = findViewById(R.id.player1Kills);
        firstLevelText = findViewById(R.id.player1Level);
        firstFloorsText = findViewById(R.id.player1Floors);

        secondKillsText = findViewById(R.id.player2Kills);
        secondLevelText = findViewById(R.id.player2Level);
        secondFloorsText = findViewById(R.id.player2Floors);

        thirdKillsText = findViewById(R.id.player3Kills);
        thirdLevelText = findViewById(R.id.player3Level);
        thirdFloorsText = findViewById(R.id.player3Floors);

        //url += Signup.GlobalAccId;
        //url += User.id;

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PlayerSelection.this, Home.class);
                intent.putExtra("IS_LOGGED_IN", true);
                startActivity(intent);
            }
        });

        firstSelectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                firstButtonSelected = true;
                buttonText = firstSelectButton.getText().toString();
                if (buttonText.equals("Select")) {
                    globalPlayerId = Integer.parseInt(firstUserId);
                }
                buttonTextHelper(buttonText);
            }
        });

        secondSelectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                secondButtonSelected = true;
                buttonText = secondSelectButton.getText().toString();
                if (buttonText.equals("Select")) {
                    globalPlayerId = Integer.parseInt(secondUserId);
                }
                buttonTextHelper(buttonText);
            }
        });

        thirdSelectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                thirdButtonSelected = true;
                buttonText = thirdSelectButton.getText().toString();
                if (buttonText.equals("Select")) {
                    globalPlayerId = Integer.parseInt(thirdUserId);
                }
                buttonTextHelper(buttonText);
            }
        });

        firstDeleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                firstDeleteButtonPressed = true;
                buttonText = firstDeleteButton.getText().toString();
                buttonTextHelper(buttonText);
                userDataGetRequest();
                recreate();
            }
        });

        secondDeleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                secondDeleteButtonPressed = true;
                buttonText = secondDeleteButton.getText().toString();
                buttonTextHelper(buttonText);
                userDataGetRequest();
                recreate();
            }
        });

        thirdDeleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                thirdDeleteButtonPressed = true;
                buttonText = thirdDeleteButton.getText().toString();
                buttonTextHelper(buttonText);
                userDataGetRequest();
                recreate();
            }
        });

        firstKillsText.setMovementMethod(new ScrollingMovementMethod());

        getRequest();


    }


    private void getRequest() {

        // Request a string response from the provided URL.
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        //Log.d("Player id", String.valueOf(User.id));
                        textBoxString = "";
                        //Log.d("DARESPONSE", response);
                        for (int i = 0; i < response.length(); i++) {
                            textBoxString += response.charAt(i);
                            if (response.charAt(i) == ';') {
                                if (playerIterator == 0) {
                                    firstPlayerExists = true;
                                    if (stringIterator == 0) {
                                        printString = literalLevelText + textBoxString;
                                        printStringHelper();
                                        firstLevelText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 1) {
                                        printString = literalKillsText + textBoxString;
                                        printStringHelper();
                                        firstKillsText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 2) {
                                        printString = literalFloorsText + textBoxString;
                                        printStringHelper();
                                        firstFloorsText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 3) {
                                        firstUserId = textBoxString;
                                        firstUserId = firstUserId.replace(";", "");
                                        //Log.d("FirstuserIdString", firstUserId);
                                        stringClearer();
                                        playerIterator++;
                                        didPlayerIterate = true;
                                    }
                                } else if (playerIterator == 1) {
                                    secondPlayerExists = true;
                                    if (stringIterator == 0) {
                                        didPlayerIterate = false;
                                        printString = literalLevelText + textBoxString;
                                        printStringHelper();
                                        secondLevelText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 1) {
                                        printString = literalKillsText + textBoxString;
                                        printStringHelper();
                                        secondKillsText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 2) {
                                        printString = literalFloorsText + textBoxString;
                                        printStringHelper();
                                        secondFloorsText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 3) {
                                        secondUserId = textBoxString;
                                        secondUserId = secondUserId.replace(";", "");
                                        stringClearer();
                                        playerIterator++;
                                        didPlayerIterate = true;
                                    }
                                } else if (playerIterator == 2) {
                                    thirdPlayerExists = true;
                                    if (stringIterator == 0) {
                                        didPlayerIterate = false;
                                        printString = literalLevelText + textBoxString;
                                        printStringHelper();
                                        thirdLevelText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 1) {
                                        printString = literalKillsText + textBoxString;
                                        printStringHelper();
                                        thirdKillsText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 2) {
                                        printString = literalFloorsText + textBoxString;
                                        printStringHelper();
                                        thirdFloorsText.setText(printString);
                                        stringClearer();
                                    } else if (stringIterator == 3) {
                                        //playerIdArray[] = textBoxString;
                                        thirdUserId = textBoxString;
                                        thirdUserId = thirdUserId.replace(";", "");
                                        stringClearer();
                                        playerIterator++;
                                        didPlayerIterate = true;
                                    }
                                }
                                if (didPlayerIterate == false) {
                                    stringIterator++;
                                } else {
                                    stringIterator = 0;
                                }
                            }
                        }

                        if (!firstPlayerExists) {
                            firstLevelText.setVisibility(View.INVISIBLE);
                            firstKillsText.setVisibility(View.INVISIBLE);
                            firstFloorsText.setVisibility(View.INVISIBLE);
                            firstSelectButton.setText("Create");
                            firstDeleteButton.setVisibility(View.INVISIBLE);
                        }
                        if (!secondPlayerExists) {
                            secondLevelText.setVisibility(View.INVISIBLE);
                            secondKillsText.setVisibility(View.INVISIBLE);
                            secondFloorsText.setVisibility(View.INVISIBLE);
                            secondSelectButton.setText("Create");
                            secondDeleteButton.setVisibility(View.INVISIBLE);
                        }
                        if (!thirdPlayerExists) {
                            thirdLevelText.setVisibility(View.INVISIBLE);
                            thirdKillsText.setVisibility(View.INVISIBLE);
                            thirdFloorsText.setVisibility(View.INVISIBLE);
                            thirdSelectButton.setText("Create");
                            thirdDeleteButton.setVisibility(View.INVISIBLE);
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        thirdFloorsText.setText(error.toString());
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




    private void userDataGetRequest() {
        StringRequest request = new StringRequest(
                Request.Method.GET,
                deleteUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        JSONObject JObject;
                        //firstKillsText.setText(response);
                        try {
                            JObject = new JSONObject(response);
                            //firstKillsText.setText(response);
                            userColor = JObject.getString("color");
                            userShape = JObject.getInt("shape");
                            userHealth = JObject.getDouble("health");
                            userXp = JObject.getDouble("xp");
                            userDifficulty = JObject.getInt("difficulty");
                            userLevel = JObject.getInt("level");
                            userIsSinglePlayer = JObject.getBoolean("isSingleplayer");
                            userIsActive = JObject.getBoolean("active");
                            Log.d("JObject", JObject.toString());
                            putRequest();
                            Log.d("UserTest1", "" + userColor + " " + userShape + " " + userHealth + " " + userXp + " " + userDifficulty + " " + userLevel + " " + userIsSinglePlayer + " " + userIsActive);
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("VolleyDelete", error.toString());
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




    private void putRequest() {

        //firstKillsText.setText(response);
        try {
            //firstKillsText.setText(response);
            JObject.put("color", userColor);
            JObject.put("shape", userShape);
            JObject.put("health", userHealth);
            JObject.put("xp", userXp);
            JObject.put("difficulty", userDifficulty);
            JObject.put("level", userLevel);
            JObject.put("isSingleplayer", userIsSinglePlayer);
            JObject.put("active", false);
            Log.d("PutJSon", JObject.toString());
            Log.d("UserTest2", "" + userColor + " " + userShape + " " + userHealth + " " + userXp + " " + userDifficulty + " " + userLevel + " " + userIsSinglePlayer + " " + userIsActive);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.PUT,
                deleteUrl,
                JObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("PutJSon", JObject.toString());
                        Log.d("UserTest2", "" + userColor + " " + userShape + " " + userHealth + " " + userXp + " " + userDifficulty + " " + userLevel + " " + userIsSinglePlayer + " " + userIsActive);

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("VolleyDelete", error.toString());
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


    private void buttonTextHelper(String ButtonText) {
        if (buttonText.equals("Select")) {
            //TAKE TO SOMEWHERE SUCH AS LOBBY SCREEN
            Intent intent = new Intent(PlayerSelection.this, SinglePlayerGameplay.class);
            startActivity(intent);
        } else if (buttonText.equals("Create")) {
            //TAKE TO SOMEWHERE SUCH AS CHARACTER CUSTOMIZATION
            Intent intent = new Intent(PlayerSelection.this, CharacterCustomization.class);
            startActivity(intent);
        } else if (buttonText.equals("Delete")) {
            if (firstDeleteButtonPressed) {
                deleteUrl += "/" + firstUserId;
                Log.d("THEDELETEURL", deleteUrl);
                firstDeleteButtonPressed = false;
            } else if (secondDeleteButtonPressed) {
                deleteUrl += "/" + secondUserId;
                secondDeleteButtonPressed = false;
            } else if (thirdDeleteButtonPressed) {
                deleteUrl += "/" + thirdUserId;
                thirdDeleteButtonPressed = false;
            }
            //deleteRequest();
            getRequest();
        }
    }

    private void printStringHelper() {
        printString = printString.replace(";", "");
        printString = printString.replace("[", "");
        printString = printString.replace("\"", "");
        printString = printString.replace(",", "");
    }

    private void stringClearer() {
        printString = "";
        textBoxString = "";
    }
}