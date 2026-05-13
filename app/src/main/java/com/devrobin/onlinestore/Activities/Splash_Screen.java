package com.devrobin.onlinestore.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.devrobin.onlinestore.databinding.ActivitySplashScreenBinding;

public class Splash_Screen extends AppCompatActivity {

    ActivitySplashScreenBinding splashScreenBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        splashScreenBinding = ActivitySplashScreenBinding.inflate(LayoutInflater.from(getApplicationContext()));
        setContentView(splashScreenBinding.getRoot());


        splashScreenBinding.getStartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });

    }
}