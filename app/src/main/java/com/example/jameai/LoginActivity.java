package com.example.jameai;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.jameai.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.authContainer, new RegisterFragment())
                    .commit();
        }
    }
}
