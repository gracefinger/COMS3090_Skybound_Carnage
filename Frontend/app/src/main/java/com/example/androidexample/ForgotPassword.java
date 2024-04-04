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
import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ForgotPassword extends AppCompatActivity{
    //URL declarations
    private String GET = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/Email/";
    private String postmanGET_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/Email/";

    private String PUT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";
    private String postmanPUT_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/";

    //XML Data
    private Button backBtn;
    private Button createNewPasswordBtn;
    private EditText emailEntered;
    private TextView NewPasswordText;
    private EditText passwordEntered;
    private TextView ConfirmPasswordText;
    private EditText confirmEntered;
    private Button setNewPasswordBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.forgot_password);

        backBtn = findViewById(R.id.forgot_back_btn);
        createNewPasswordBtn = findViewById(R.id.create_new_password_btn);
        emailEntered = findViewById(R.id.email_editTxt);
        NewPasswordText = findViewById(R.id.new_password_text);
        passwordEntered = findViewById(R.id.password_editTxt);
        ConfirmPasswordText = findViewById(R.id.confirm_pass_text);
        confirmEntered = findViewById(R.id.confirm_password_editTxt);
        setNewPasswordBtn = findViewById(R.id.set_new_password_btn);

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForgotPassword.this, Login.class);
                startActivity(intent);
            }
        });

        createNewPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //GET request
                    //if account with email exists, make everything else visible, store id returned
                    //else, error message
            }
        });

        setNewPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //PUT request
            }
        });
    }

    private void makeGETReq(String url) {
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
                                Toast.makeText(getApplicationContext(), "", Toast.LENGTH_LONG).show();
                            }else{

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "", Toast.LENGTH_LONG).show();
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
                                Toast.makeText(getApplicationContext(), "", Toast.LENGTH_LONG).show();
                            }else{

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "", Toast.LENGTH_LONG).show();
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
