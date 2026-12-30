package com.example.jameai;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.jameai.databinding.FragmentComingSoonBinding;

/** Temporary screen for tabs that belong to a later story. */
public class ComingSoonFragment extends Fragment {

    private static final String ARG_MESSAGE = "message";

    public ComingSoonFragment() {
        // Required empty public constructor
    }

    public static ComingSoonFragment newInstance(String message) {
        ComingSoonFragment fragment = new ComingSoonFragment();
        Bundle args = new Bundle();
        args.putString(ARG_MESSAGE, message);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentComingSoonBinding binding = FragmentComingSoonBinding.inflate(inflater, container, false);
        if (getArguments() != null) {
            binding.tvMessage.setText(getArguments().getString(ARG_MESSAGE));
        }
        return binding.getRoot();
    }
}