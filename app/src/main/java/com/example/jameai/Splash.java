package com.example.jameai;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.example.jameai.databinding.ActivitySplashBinding;

public class Splash extends AppCompatActivity {

    private ActivitySplashBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences prefs = getSharedPreferences("JameaiPrefs", MODE_PRIVATE);
                boolean isOnboardingDone = prefs.getBoolean("onboarding_done", false);

                Intent intent;
                if (isOnboardingDone) {
                    // We will update this to LoginActivity once it is built
                    intent = new Intent(Splash.this, MainActivity.class);
                } else {
                    intent = new Intent(Splash.this, onBoarding.class);
                }

                startActivity(intent);
                finish();
            }
        }, 2000);


    }
}
