package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Settings extends AppCompatActivity {

    //USED FOR LINCOLN TESTING
    User testUser= new User(55555, "test", "linkpassword");
    private TextView settings; //variable holding text in Settings header
    private TextView masterEnable; //variable holding master enable text
    private TextView musicEnable; //variable holding music enable text
    private TextView soundEffectEnable; //variable holding sound effect enable text
    private TextView textviewMasterVolume; //variable master volume text
    private TextView textviewMusicVolume; //variable holding music volume text
    private TextView textviewSoundEffectVolume; //variable holding sound effect volume text
    private ToggleButton masterSwitch; //variable holding master switch data?
    private ToggleButton musicSwitch; //variable holding music switch data?
    private ToggleButton soundEffectSwitch; //variable holding sound effect switch data?
    private EditText editMasterVolume; //Variable holding user num input for master volume
    private EditText editMusicVolume; //Variable holding user num input for music volume
    private EditText editSoundEffectVolume; //Variable holding user num input for sound effect volume

    public static double testingMasterVolume = 0.0;

    private Button backBtn; //Takes user back to main screen, keeping them logged in
    private Button applyBtn; //sends a put request to server to save user's settings

    private Button logoutBtn; //takes user back to main screen and logs them out


    private String url = "http://coms-309-020.class.las.iastate.edu:8080/Settings/" + User.id;
    //"https://5351d551-1e3e-4908-ae9b-4c15882c75a0.mock.pstmn.io/Settings"
    //"http://coms-309-020.class.las.iastate.edu:8080/Settings/5"
    private Button sendButton;
    //private TextView tvResponse;
    private Spinner spMethod;
    // private EditText etUrl;
    private EditText etRequest; //REquest body
    private Button btnSend;
    private String requestBody; //Request body is JSON file I am sending brad
    private String responseBody;


    //Variables for holding data to be sent to backend
    private boolean isMasterEnabled = false;
    private boolean isMusicEnabled = false;
    private boolean isEffectsEnabled = false;
    private double masterVolumeDouble = 0;
    private double musicVolumeDouble = 0;
    private double effectVolumeDouble = 0;
    public String masterVolume;
    public String musicVolume;
    public String effectsVolume;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);


        //Initializing textview objects
        settings = findViewById(R.id.Settings);
        masterEnable = findViewById(R.id.Enable_Master_Volume);
        musicEnable = findViewById(R.id.Enable_Music_Volume);
        soundEffectEnable = findViewById(R.id.Enable_Sound_Effects);
        textviewMasterVolume = findViewById(R.id.Master_Volume);
        textviewMusicVolume = findViewById(R.id.Music_Volume);
        textviewSoundEffectVolume = findViewById(R.id.Sound_Effects_Volume);

        //Initializing toggle buttons
        masterSwitch = findViewById(R.id.MasterSwitch);
        musicSwitch = findViewById(R.id.MusicSwitch);
        soundEffectSwitch = findViewById(R.id.EffectSwitch);


        //Initizalizing user text boxes and setting starting value based on user's current volume
        editMasterVolume = findViewById(R.id.editMasterVolume);
        editMusicVolume = findViewById(R.id.editMusicVolume);
        editSoundEffectVolume = findViewById(R.id.editEffectsVolume);


        //Button that takes user back to main screen
        backBtn = findViewById(R.id.backBtn);
        //button that applies settings; sending a PUT request to server
        applyBtn = findViewById(R.id.ApplyBtn);
        //logout button
        logoutBtn = findViewById(R.id.LogoutBtn);

        //url += User.id;

        //GET REQUEST USED TO GET INFORMATION FROM BACKEND TO PUT ONTO SCREEN
        getRequest();


        //Temp method for how I think I will keep user input volume >0 and <100
        editMasterVolume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String stringValue = editMasterVolume.getText().toString();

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
                Intent intent = new Intent(Settings.this, Home.class);
                intent.putExtra("IS_LOGGED_IN", true);
                startActivity(intent);  // go to SignupActivity
            }
        });
        applyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //send PUT request to server
                putRequest();
                Toast.makeText(getApplicationContext(), "success", Toast.LENGTH_LONG).show();

            }
        });
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                User.id = -1;
                User.username = null;
                User.password = null;
                Intent intent = new Intent(Settings.this, Home.class);
                intent.putExtra("IS_LOGGED_IN", false);
                startActivity(intent);
            }
        });
    }

        private void getRequest () {

            // Request a string response from the provided URL.
            JsonObjectRequest response = new JsonObjectRequest(Request.Method.GET, url, null,

                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            try {
                                //In the six following lines of code, I am getting the volumes to be put
                                //in the text boxes of the xml file so the user knows what their current volume is at.
                                masterVolume = response.getString("masterVolume");
                                musicVolume = response.getString("musicVolume");
                                effectsVolume = response.getString("sfxVolume");





                                editMasterVolume.setText(masterVolume);
                                editMusicVolume.setText(musicVolume);
                                editSoundEffectVolume.setText(effectsVolume);



                                //Following six lines should check JSON object for boolean variables
                                //and set switches in correct order when user opens up screen
                                isMasterEnabled = response.getBoolean("masterSound");
                                isMusicEnabled = response.getBoolean("musicSound");
                                isEffectsEnabled = response.getBoolean("sfxSound");



                                masterSwitch.setChecked(isMasterEnabled);
                                musicSwitch.setChecked(isMusicEnabled);
                                soundEffectSwitch.setChecked(isEffectsEnabled);



                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                           Log.e("Volley Error", error.toString());
                        }
                    }) {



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


        private void putRequest() {

            // Convert input to JSONObject
            JSONObject putBody = new JSONObject();
            try {
                // etRequest should contain a JSON object string as your POST body
                // similar to what you would have in POSTMAN-body field
                // and the fields should match with the object structure of @RequestBody on sb

               // putBody = new JSONObject(url.toString());

                String jsonEditMaster = editMasterVolume.getText().toString();
                String jsonEditMusic = editMusicVolume.getText().toString();
                String jsonEditEffects = editSoundEffectVolume.getText().toString();

                masterVolumeDouble = Double.parseDouble(jsonEditMaster);
                musicVolumeDouble = Double.parseDouble(jsonEditMusic);
                effectVolumeDouble = Double.parseDouble(jsonEditEffects);

                testingMasterVolume = masterVolumeDouble;


                if(masterVolumeDouble > 100) {
                    masterVolumeDouble = 100;
                } else if (masterVolumeDouble < 0){
                    masterVolumeDouble = 0;
                }

                if(musicVolumeDouble > 100) {
                    musicVolumeDouble = 100;
                } else if (musicVolumeDouble < 0){
                    musicVolumeDouble = 0;
                }

                if(effectVolumeDouble > 100) {
                    effectVolumeDouble = 100;
                } else if (effectVolumeDouble < 0){
                    effectVolumeDouble = 0;
                }


                if (masterSwitch.getText().toString().equals("ON")) {
                    isMasterEnabled = true;
                } else {
                    isMasterEnabled = false;
                }

                if (musicSwitch.getText().toString().equals("ON")) {
                    isMusicEnabled = true;
                } else {
                    isMusicEnabled = false;
                }

                if (soundEffectSwitch.getText().toString().equals("ON")) {
                    isEffectsEnabled = true;
                } else {
                    isEffectsEnabled = false;
                }

                //putBody.put("id", User.id);
                putBody.put("masterVolume", masterVolumeDouble);
                putBody.put("musicVolume", musicVolumeDouble);
                putBody.put("sfxVolume", effectVolumeDouble);
                putBody.put("masterSound", isMasterEnabled);
                putBody.put("musicSound", isMusicEnabled);
                putBody.put("sfxSound", isEffectsEnabled);

                Log.d("Json body", putBody.toString());

                /*
                "{\"masterVolume\":\"" + masterVolume + "\",   " +
                        "\"musicVolume\":\"" + musicVolume + "\",    " +
                        "\"sfxVolume\":\"" + effectsVolume + "\",    " +
                        "\"masterSound\":\"" + isMasterEnabled + "\",  " +
                        "\"musicSound\":\"" + isMusicEnabled + "\",    " +
                        "\"sfxSound\":\"" + isEffectsEnabled + "\"}"
                 */

            } catch (Exception e) {
                e.printStackTrace();
            }

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.PUT,
                    url,
                    putBody,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Log.d("Put Response", response.toString());
                            //masterVolume, masterSound, musicVolume, musicSound, sfxVolume, sfxSound, volume is double and sound is boolean
                            /*JSONObject jsonBody = new JSONObject();
                            try {
                                String jsonMasterVolume = response.getString("masterVolume");
                                String jsonMusicVolume = response.getString("musicVolume");
                                String jsonSfxVolume = response.getString("sfxVolume");
                                masterVolumeDouble = Double.parseDouble(jsonMasterVolume);
                                musicVolumeDouble = Double.parseDouble(jsonMusicVolume);
                                effectVolumeDouble = Double.parseDouble(jsonSfxVolume);

                                Boolean jsonMasterSound = response.getBoolean("true");
                                Boolean jsonMusicSound = response.getBoolean("true");
                                Boolean jsonSfxSound = response.getBoolean("true");





                                jsonBody.put("masterSound", isMasterEnabled);
                                jsonBody.put("musicSound", isMusicEnabled);
                                jsonBody.put("sfxSound", isEffectsEnabled);
                                jsonBody.put("masterVolume", masterVolumeDouble);
                                jsonBody.put("musicVolume", musicVolumeDouble);
                                jsonBody.put("sfxVolume", effectVolumeDouble);




                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            } */
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            //tvResponse.setText(error.getMessage());
                        }
                    }
            ) {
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
}