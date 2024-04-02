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

public class ForgotPassword extends AppCompatActivity{
    private String GET_ACCOUNT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/Email/";
    private String postmanURL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/Email";
}
