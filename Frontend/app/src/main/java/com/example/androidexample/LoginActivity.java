package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable
    private Button backButton;          //define back button variable
    private String username_data;   //variable to hold the username entered in signup
    private String password_data;   //variable to hold the password entered in signup
    private TextView TopMessage; //variable for the message at the top

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);            // link to Login activity XML

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.login_username_edt);
        passwordEditText = findViewById(R.id.login_password_edt);
        loginButton = findViewById(R.id.login_login_btn);    // link to login button in the Login activity XML
        signupButton = findViewById(R.id.login_signup_btn);  // link to signup button in the Login activity XML
        backButton = findViewById(R.id.login_back_btn);
        TopMessage = findViewById(R.id.login_top_message); //link to top message in XML

        //I added the following block in to ensure that you can only login if you have previously signed up
        /* extract data passed into this activity from another activity */
        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            username_data = extras.getString("USERNAME"); //username comes from SignupActivity
            password_data = extras.getString("PASSWORD"); //password comes from SignupActivity
        }

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* grab strings from user inputs */
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();

                //check to see if entered user and pass match the extras Bundle data user and pass
                if(username.equals(username_data) && password.equals(password_data)){
                    /* when login button is pressed, use intent to switch to Character Customization */
                    //FIXME create Character Customization Screen to switch to
                    Intent intent = new Intent(LoginActivity.this, HomeScreen.class);
                    intent.putExtra("USERNAME", username);  // key-value to send to Database
                    intent.putExtra("PASSWORD", password);  // key-value to send to Database
                    startActivity(intent);  // go to CharacterCustomization with key value data to refer to player
                }else{
                    //if data does not match, user cannot login, so they stay on the login page
                    TopMessage.setText("Incorrect. Please try again.");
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

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when back button is pressed, use intent to switch back to Home*/
                Intent intent = new Intent(LoginActivity.this, HomeScreen.class);
                startActivity(intent);  // go to LoginActivity
            }
        });
    }
}