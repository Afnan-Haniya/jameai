package com.example.jameai;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.jameai.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        JameaiViewModel viewModel = new ViewModelProvider(requireActivity()).get(JameaiViewModel.class);

        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), new Observer<User>() {
            @Override
            public void onChanged(User user) {
                if (user != null) {
                    showUser(user);
                }
            }
        });

        binding.btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((MainActivity) requireActivity()).logout();
            }
        });
    }

    private void showUser(User user) {
        binding.tvName.setText(user.getFullName());
        binding.tvUniversity.setText(user.getUniversityName());
        binding.tvUniversityId.setText("University ID: " + user.getUniversityIdNumber());
        if (user.isVerified()) {
            binding.tvVerified.setText("✓ Verified Student");
            binding.tvVerified.setBackgroundResource(R.drawable.bg_badge_teal);
        } else {
            binding.tvVerified.setText("Not verified yet");
            binding.tvVerified.setBackgroundResource(R.drawable.bg_badge_amber);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}