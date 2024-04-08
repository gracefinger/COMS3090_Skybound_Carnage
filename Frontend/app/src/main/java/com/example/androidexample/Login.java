package com.example.androidexample;

import static java.lang.String.format;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class Login extends AppCompatActivity {

    //URL
    private String GET_ACCOUNT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";

    //UI elements
    private EditText usernameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private Button backButton;
    private Button forgotPasswordButton;

    //Data
    private boolean isLoggedIn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);
        usernameEditText = findViewById(R.id.login_username_edt);
        passwordEditText = findViewById(R.id.login_password_edt);
        loginButton = findViewById(R.id.login_login_btn);
        backButton = findViewById(R.id.login_back_btn);
        forgotPasswordButton = findViewById(R.id.forgot_password_btn);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeGETReq();
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, Home.class);
                startActivity(intent);
            }
        });

        forgotPasswordButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, ForgotPassword.class);
                startActivity(intent);
            }
        });
    }

    private void makeGETReq() {
        //define URL based on entered user data
        String usernameEntered = usernameEditText.getText().toString();
        String passwordEntered = passwordEditText.getText().toString();
        String url = GET_ACCOUNT + usernameEntered + "/" + passwordEntered;

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null, //GET request has no request body
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("GET onResponse", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Account with given credentials does not exist.", Toast.LENGTH_LONG).show();
                            }else{
                                isLoggedIn = true;
                                //save user information to global variables
                                User.id = Integer.parseInt(jsonResponse);
                                User.username = usernameEntered;
                                User.password = passwordEntered;
                                //Log.d("User ID", String.valueOf(User.id));
                                //Log.d("User username", User.username);
                                //Log.d("User password", User.password);
                                Intent intent = new Intent(Login.this, Home.class);
                                //adding this Extra to the bundle changes the Home screen to be what a logged in user should see
                                intent.putExtra("IS_LOGGED_IN", isLoggedIn);
                                startActivity(intent);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("GET onError", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("param1", "value1");
                params.put("param2", "value2");
                return params;
            }
        };
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}