package com.example.jameai;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

import com.example.jameai.databinding.ActivityOnBoardingBinding;

public class onBoarding extends AppCompatActivity {
    ActivityOnBoardingBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnBoardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ArrayList<Fragment> fragments = new ArrayList<>();
        fragments.add(OnboardingFragment.newInstance(
                "Rent Campus Tools Easily",
                "Browse textbooks, calculators, and lab gear available at your university at affordable daily or semester rates.",
                R.drawable.jame3i_logo
        ));
        fragments.add(OnboardingFragment.newInstance(
                "Share Your Gear & Earn Extra",
                "List your unused books and tools with barcode scanning for instant smart pricing and rent them to fellow students.",
                R.drawable.jame3i_logo
        ));
        fragments.add(OnboardingFragment.newInstance(
                "Safe Meetups & Offline Contracts",
                "Book with a refundable deposit, meet at trusted campus bookstores, and access your rentals anytime—even offline.",
                R.drawable.jame3i_logo
        ));

        binding.onboardingVp.setAdapter(new OnboardingAdapter(this, fragments));

        new TabLayoutMediator(binding.onboardingTl, binding.onboardingVp, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                // Left empty because TabLayout acts as dot indicators via tab_selector
            }
        }).attach();

        binding.onboardingVp.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (position == fragments.size() - 1) {
                    binding.btnNext.setText("Get Started");
                } else {
                    binding.btnNext.setText("Next");
                }
            }
        });

        binding.btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int current = binding.onboardingVp.getCurrentItem();
                if (current + 1 < fragments.size()) {
                    binding.onboardingVp.setCurrentItem(current + 1);
                } else {
                    finishOnboarding();
                }
            }
        });

        binding.tvSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishOnboarding();
            }
        });
    }

    private void finishOnboarding() {
        SharedPreferences prefs = getSharedPreferences("JameaiPrefs", MODE_PRIVATE);
        prefs.edit().putBoolean("onboarding_done", true).apply();

        // We will update this to LoginActivity once it is built
        Intent intent = new Intent(onBoarding.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}