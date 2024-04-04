package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import com.example.androidexample.User;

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

public class Login extends AppCompatActivity {

    private String GET_ACCOUNT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";
    private String postmanURL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/";

//    private String GET_EMAIL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/Email/";
//    private String postmanURL_EMAIL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/Email";

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private Button loginButton;         // define login button variable
    private Button backButton;          //define back button variable
    private Button forgotPasswordButton;
    private int USER_ID;
    private User user;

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
                String usernameEntered = usernameEditText.getText().toString();
                String passwordEntered = passwordEditText.getText().toString();
                //String url = GET_ACCOUNT + usernameEntered + "/" + passwordEntered;
                String url = postmanURL + usernameEntered + "/" + passwordEntered;
                makeGETJsonObjReq(url);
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

    private JSONObject makePUTJSONObject(String string){
        JSONObject obj;
            try {
                obj = new JSONObject(string);
                return obj;
            } catch (JSONException err) {
                Log.d("Failure to make JSON obj", err.toString());
                return null;
            }
    }

    private void makeGETJsonObjReq(String url) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Account does not exist.", Toast.LENGTH_LONG).show();
                            }else{
                                //make PUT request to set user as active
                                String jsonPUTString = "{\"ifActive\":\"true\"}";
                                JSONObject object = makePUTJSONObject(jsonPUTString);
                                String url = postmanURL + jsonResponse;
                                makePUTJsonObjReq(url, object);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "Something went wrong.", Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Volley Error", Toast.LENGTH_LONG).show();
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

    private void makePUTJsonObjReq(String url, JSONObject body) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                body,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Could not set user active.", Toast.LENGTH_LONG).show();
                            }else{
                                //USER_ID = Integer.parseInt(jsonResponse);
                                //user = new User(USER_ID, usernameEditText.getText().toString(), passwordEditText.getText().toString());
                                Intent intent = new Intent(Login.this, CharacterCustomization.class);
                                //intent.putExtra("USER", user);
                                startActivity(intent);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "Something went wrong.", Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Volley Error", Toast.LENGTH_LONG).show();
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