package com.example.jameai;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.jameai.databinding.FragmentRegisterBinding;
public class RegisterFragment extends Fragment {
    private FragmentRegisterBinding binding;
    private JameaiViewModel viewModel;

    private final ActivityResultLauncher<String> photoPicker = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            new ActivityResultCallback<Uri>() {
                @Override
                public void onActivityResult(Uri uri) {
                    if (uri != null) {
                        viewModel.loadIdCardPhoto(uri);
                    }
                }
            });

    public RegisterFragment() {
        // Required empty public constructor
    }
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(JameaiViewModel.class);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnUploadId.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                photoPicker.launch("image/*");
            }
        });

        binding.btnCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                register();
            }
        });

        viewModel.getIdCardPhoto().observe(getViewLifecycleOwner(), new Observer<Bitmap>() {
            @Override
            public void onChanged(Bitmap photo) {
                if (photo == null) {
                    showError("Could not open this photo. Please choose another one.");
                    return;
                }
                binding.ivIdCard.setImageBitmap(photo);
                binding.ivIdCard.setVisibility(View.VISIBLE);
                binding.btnUploadId.setText("Change student ID card photo");
                binding.tvError.setVisibility(View.GONE);
            }
        });

        viewModel.getAuthState().observe(getViewLifecycleOwner(), new Observer<UiState>() {
            @Override
            public void onChanged(UiState state) {
                showState(state);
            }
        });
    }

    private void register() {
        String fullName = binding.etFullName.getText().toString().trim();
        String universityId = binding.etUniversityId.getText().toString().trim();
        String password = binding.etPassword.getText().toString();
        String university = binding.actvUniversity.getText().toString();
        Bitmap idCard = viewModel.getIdCardPhoto().getValue();

        String nameError = AuthValidator.fullNameError(fullName);
        String idError = AuthValidator.universityIdError(universityId);
        String passwordError = AuthValidator.passwordError(password);
        String universityError = AuthValidator.universityError(university);

        binding.tilFullName.setError(nameError);
        binding.tilUniversityId.setError(idError);
        binding.tilPassword.setError(passwordError);
        binding.tilUniversity.setError(universityError);

        if (nameError != null || idError != null || passwordError != null || universityError != null) {
            return;
        }
        if (idCard == null) {
            showError("Please upload your student ID card photo");
            return;
        }

        User user = new User(fullName, universityId, university, "", idCard,
                false, 0, 0, 0, 0);
        viewModel.registerUser(user, password);
    }

    private void showState(UiState state) {
        boolean loading = state.getStatus() == UiState.LOADING;
        binding.progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        binding.btnCreateAccount.setEnabled(!loading);
        binding.tvError.setVisibility(View.GONE);

        if (state.getStatus() == UiState.ERROR) {
            showError(state.getMessage());
        } else if (state.getStatus() == UiState.SUCCESS) {
            startActivity(new Intent(requireContext(), MainActivity.class));
            requireActivity().finish();
        }
    }

    private void showError(String message) {
        binding.tvError.setText(message);
        binding.tvError.setVisibility(View.VISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
