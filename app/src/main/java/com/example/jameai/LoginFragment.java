package com.example.jameai;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.jameai.databinding.FragmentLoginBinding;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private JameaiViewModel viewModel;

    public LoginFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(JameaiViewModel.class);

        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });

        viewModel.getAuthState().observe(getViewLifecycleOwner(), new Observer<UiState>() {
            @Override
            public void onChanged(UiState state) {
                showState(state);
            }
        });
    }

    private void login() {
        String universityId = binding.etUniversityId.getText().toString().trim();
        String password = binding.etPassword.getText().toString();

        String idError = AuthValidator.universityIdError(universityId);
        String passwordError = AuthValidator.loginPasswordError(password);
        binding.tilUniversityId.setError(idError);
        binding.tilPassword.setError(passwordError);

        if (idError == null && passwordError == null) {
            viewModel.loginUser(universityId, password);
        }
    }

    private void showState(UiState state) {
        boolean loading = state.getStatus() == UiState.LOADING;
        boolean error = state.getStatus() == UiState.ERROR;
        binding.progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!loading);
        binding.tvError.setVisibility(error ? View.VISIBLE : View.GONE);
        binding.tvError.setText(state.getMessage());

        if (state.getStatus() == UiState.SUCCESS) {
            startActivity(new Intent(requireContext(), MainActivity.class));
            requireActivity().finish();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}