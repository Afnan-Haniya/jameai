package com.example.jameai;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.jameai.databinding.ActivityLoginBinding;
import com.google.android.material.tabs.TabLayout;

public class LoginActivity extends AppCompatActivity {

    private static final String KEY_TAB = "selected_tab";
    private static final int TAB_LOGIN = 0;
    private static final int TAB_REGISTER = 1;

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            showTab(TAB_LOGIN);
        } else {
            // After rotation the fragment comes back by itself: only select its tab
            binding.authTabs.selectTab(binding.authTabs.getTabAt(savedInstanceState.getInt(KEY_TAB)));
        }

        binding.authTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                showTab(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    private void showTab(int position) {
        Fragment fragment;
        if (position == TAB_REGISTER) {
            fragment = new RegisterFragment();
        } else {
            fragment = new LoginFragment();
        }
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.authContainer, fragment)
                .commit();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_TAB, binding.authTabs.getSelectedTabPosition());
    }
}
