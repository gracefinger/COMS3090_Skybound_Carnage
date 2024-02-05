package com.example.androidexample;

import static com.example.androidexample.SignupActivity.globalPassword;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable
    private int wrongPasswordCounter = 0;   //Used to make sure user doesn't go above three wrong attempts

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);            // link to Login activity XML

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.login_username_edt);   //link to editable text for username
        passwordEditText = findViewById(R.id.login_password_edt);   //link to editable text for password
        loginButton = findViewById(R.id.login_login_btn);    // link to login button in the Login activity XML
        signupButton = findViewById(R.id.login_signup_btn);  // link to signup button in the Login activity XML

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* grab strings from user inputs */
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();

                /*If else statement that first, makes sure the original password is correct, if
                * not, then it says "Incorrect password!" and gives you another attempt. Once you try
                * three times, it takes you to a screen saying "incorrect password" and then lets you go
                * back to the main screen */
               if (password.equals(globalPassword)) {
                    /* when login button is pressed, use intent to switch to Login Activity */
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    intent.putExtra("USERNAME", username);  // key-value to pass to the MainActivity
                    intent.putExtra("PASSWORD", password);  // key-value to pass to the MainActivity
                    startActivity(intent);  // go to MainActivity with the key-value data
                } else {
                   wrongPasswordCounter++;
                    Toast.makeText(getApplicationContext(), "Incorrect Password!", Toast.LENGTH_LONG).show();
                }
                if (wrongPasswordCounter == 3) {
                    Intent passwordIntent = new Intent(LoginActivity.this, IncorrectPassword.class);
                    startActivity(passwordIntent);  // go to IncorrectPassword
                }
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when signup button is pressed, use intent to switch to Signup Activity */
                Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
                startActivity(intent);  // go to SignupActivity
            }
        });
    }
}