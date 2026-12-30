package com.example.jameai;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.jameai.databinding.FragmentRentalsBinding;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

public class RentalsFragment extends Fragment {

    private static final int TAB_RENTED_BY_ME = 0;

    private FragmentRentalsBinding binding;
    private JameaiViewModel viewModel;
    private RentalAdapter adapter;
    private LiveData<List<Rental>> rentals;
    private int userId;

    public RentalsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentRentalsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(JameaiViewModel.class);

        adapter = new RentalAdapter();
        binding.rvRentals.setAdapter(adapter);

        binding.rentalTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                loadRentals();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        // The lists need the id of the signed-in student
        viewModel.getCurrentUser().observe(getViewLifecycleOwner(), new Observer<User>() {
            @Override
            public void onChanged(User user) {
                if (user != null) {
                    userId = user.getId();
                    loadRentals();
                }
            }
        });
    }

    private void loadRentals() {
        if (rentals != null) {
            // Stop watching the old tab
            rentals.removeObservers(getViewLifecycleOwner());
        }
        if (binding.rentalTabs.getSelectedTabPosition() == TAB_RENTED_BY_ME) {
            binding.tvEmpty.setText("You have not rented any tools yet.");
            rentals = viewModel.getRentalsByRenter(userId);
        } else {
            binding.tvEmpty.setText("No requests yet. When a student asks for your tool, it shows here.");
            rentals = viewModel.getIncomingRequests(userId);
        }
        rentals.observe(getViewLifecycleOwner(), new Observer<List<Rental>>() {
            @Override
            public void onChanged(List<Rental> list) {
                adapter.submitList(list);
                binding.tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}