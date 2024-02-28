package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;


import java.util.HashMap;
import java.util.Map;

public class Home extends AppCompatActivity {

    //private TextView messageText;   // define message textview variable
    //private TextView usernameText;  // define username textview variable
    private String url = "https://jsonplaceholder.typicode.com/users/1";
    private Button sendButton;
    private TextView tvResponse;
    private Button loginButton;     // define login button variable
    private Button signupButton;    // define signup button variable
   // private Button settingsButton;  //define settings button variable
//    private Button leaderboardButton;//define leaderboard button variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);             // link to Home XML

        /* initialize UI elements */
        loginButton = findViewById(R.id.main_login_btn);    // link to login button in the Home XML
        signupButton = findViewById(R.id.main_signup_btn);  // link to signup button in the Home XML
        //settingsButton = findViewById(R.id.main_settings_btn);      // link to settings button in the Home XML
       // leaderboardButton = findViewById(R.id.main_leaderboard_btn);// link to leaderboard button in the Home XML

        /*
        sendButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                url = etUrl.getText().toString();
                requestBody = etRequest.getText().toString();
                if (method.equals("GET")) getRequest();
                else postRequest();
            }
        });
         */

        private void getRequest() {

            // Request a string response from the provided URL.
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            // Display the first 500 characters of the response string.
                            // String response can be converted to JSONObject via
                            // JSONObject object = new JSONObject(response);
                            tvResponse.setText("Response is: "+ response);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            tvResponse.setText("That didn't work!" + error.toString());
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

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when login button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(Home.this, Login.class);
                startActivity(intent);
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when signup button is pressed, use intent to switch to Signup Activity */
                Intent intent = new Intent(Home.this, Signup.class);
                startActivity(intent);
            }
        });

       // settingsButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                /* when settings button is pressed, use intent to switch to settings Activity */
//                Intent intent = new Intent(Home.this, Settings.class);
//                startActivity(intent);
//            }
      //  });

     //   leaderboardButton.setOnClickListener(new View.OnClickListener() {
           // @Override
//            public void onClick(View v) {
//                /* when leaderboard button is pressed, use intent to switch to leaderboard Activity */
//                Intent intent = new Intent(Home.this, Leaderboard.class);
//                startActivity(intent);
//            }
       // });
    }
}