package com.example.androidexample;

import static com.example.androidexample.api.ApiClientFactory.GetPostApi;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.androidexample.api.SlimCallback;
import com.example.androidexample.model.Post;
import com.example.androidexample.api.SlimCallback;
import com.example.androidexample.model.Post;
import com.google.gson.annotations.SerializedName;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;

public class Leaderboards extends AppCompatActivity implements View.OnClickListener {

    private Button globalBtn, localBtn;

    private TextView rank, name, level, time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboards);

        globalBtn = findViewById(R.id.globalBtn);
        localBtn = findViewById(R.id.localBtn);
        rank = findViewById(R.id.rank);
        name = findViewById(R.id.name);
        level = findViewById(R.id.level);
        time = findViewById(R.id.time);
        //TextView apiText1 = findViewById(R.id.activity_main_textView1);

        /* button click listeners */
        globalBtn.setOnClickListener(this);
        localBtn.setOnClickListener(this);

        /*
        GetPostApi().getFirstPost().enqueue(new SlimCallback<Post>(response -> {
            String result = "ID:  " + response.getId()
                    + "\n Title:  " + response.getTitle()
                    + "\n Body   " + response.getBigText();
            apiText1.setText(result);

        }, "CustomTagForFirstApi"));
            /**
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                apiText1.setText(response.body().getBigText());
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                //Use to log failures by logging t
            }
            **/

    }

    @Override
    public void onClick(View v) {



        /*
        int id = v.getId();
        if (id == R.id.btnStringRequest) {
            startActivity(new Intent(MainActivity.this, StringReqActivity.class));
        } else if (id == R.id.btnJsonObjRequest) {
            startActivity(new Intent(MainActivity.this, JsonObjReqActivity.class));
        } else if (id == R.id.btnJsonArrRequest) {
            startActivity(new Intent(MainActivity.this, JsonArrReqActivity.class));
        } else if (id == R.id.btnImageRequest) {
            startActivity(new Intent(MainActivity.this, ImageReqActivity.class));
        }
        */
    }
}