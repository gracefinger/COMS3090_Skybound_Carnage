package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.ToggleButton;

public class SettingsActivity extends AppCompatActivity {

    private TextView settings; //variable holding text in Settings header
    private TextView masterEnable; //variable holding master enable text
    private TextView musicEnable; //variable holding music enable text
    private TextView soundEffectEnable; //variable holding sound effect enable text
    private TextView masterVolume; //variable master volume text
    private TextView musicVolume; //variable holding music volume text
    private TextView soundEffectVolume; //variable holding sound effect volume text
    private ToggleButton masterSwitch; //variable holding master switch data?
    private ToggleButton musicSwitch; //variable holding music switch data?
    private ToggleButton soundEffectSwitch; //variable holding sound effect switch data?
    private EditText userMasterVolume; //Variable holding user num input for master volume
    private EditText userMusicVolume; //Variable holding user num input for music volume
    private EditText userSoundEffectVolume; //Variable holding user num input for sound effect volume

    private Button backBtn; //Takes user back to main screen
    private Button applyBtn; //sends a put request to server to save user's settings

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);


        //Initializing textview objects
        settings = findViewById(R.id.Settings);
        masterEnable = findViewById(R.id.Enable_Master_Volume);
        musicEnable = findViewById(R.id.Enable_Music_Volume);
        soundEffectEnable = findViewById(R.id.Enable_Sound_Effects);
        masterVolume = findViewById(R.id.Master_Volume);
        musicVolume = findViewById(R.id.Music_Volume);
        soundEffectVolume = findViewById(R.id.Sound_Effects_Volume);

        //Initializing toggle buttons
        masterSwitch = findViewById(R.id.MasterSwitch);
        musicSwitch = findViewById(R.id.MusicSwitch);
        soundEffectSwitch = findViewById(R.id.EffectSwitch);

        //Initizalizing user text boxes
        userMasterVolume = findViewById(R.id.editMasterVolume);
        userMusicVolume = findViewById(R.id.editMusicVolume);
        userSoundEffectVolume = findViewById(R.id.editEffectsVolume);


        //Button that takes user back to main screen
        backBtn = findViewById(R.id.backBtn);
        //button that applies settings; sending a PUT request to server
        applyBtn = findViewById(R.id.ApplyBtn);


        //Temp method for how I think I will keep user input volume >0 and <100
        userMasterVolume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String stringValue = userMasterVolume.getText().toString();

                try {
                    double numValue = Double.parseDouble(stringValue);
                    if (numValue > 100) {
                        numValue = 100;
                    } else if (numValue < 0) {
                        numValue = 0;
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        });

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //when back button is pressed, use intent to switch to Home screen
                Intent intent = new Intent(SettingsActivity.this, Home.class);
                startActivity(intent);  // go to SignupActivity
            }
        });

        applyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //send PUT request to server
            }
        });
    }
}