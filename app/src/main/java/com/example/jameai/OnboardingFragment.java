package com.example.jameai;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.jameai.databinding.FragmentOnboardingBinding;

public class OnboardingFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_DESC = "description";
    private static final String ARG_IMAGE = "imageResId";

    private String title;
    private String description;
    private int imageResId;

    public OnboardingFragment() {
        // Required empty public constructor
    }

    public static OnboardingFragment newInstance(String title, String description, int imageResId) {
        OnboardingFragment fragment = new OnboardingFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESC, description);
        args.putInt(ARG_IMAGE, imageResId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            title = getArguments().getString(ARG_TITLE);
            description = getArguments().getString(ARG_DESC);
            imageResId = getArguments().getInt(ARG_IMAGE);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentOnboardingBinding binding = FragmentOnboardingBinding.inflate(inflater, container, false);

        if (title != null) {
            binding.tvTitle.setText(title);
        }
        if (description != null) {
            binding.tvDescription.setText(description);
        }
        if (imageResId != 0) {
            binding.ivOnboarding.setImageResource(imageResId);
        }

        return binding.getRoot();
    }
}