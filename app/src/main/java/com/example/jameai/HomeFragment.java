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

import com.example.jameai.databinding.FragmentHomeBinding;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private JameaiViewModel viewModel;
    private ToolAdapter adapter;
    private LiveData<List<Tool>> tools;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(JameaiViewModel.class);

        adapter = new ToolAdapter();
        binding.rvTools.setAdapter(adapter);

        setupFacultyTabs();
        binding.btnViewAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.setOnlyAvailable(!viewModel.isOnlyAvailable());
                showListTitle();
                loadTools();
            }
        });

        showListTitle();
        loadTools();
    }

    private void setupFacultyTabs() {
        // Select the last chosen faculty again, for example after rotation
        for (int i = 0; i < binding.facultyTabs.getTabCount(); i++) {
            TabLayout.Tab tab = binding.facultyTabs.getTabAt(i);
            if (viewModel.getSelectedFaculty().equals(tab.getText().toString())) {
                tab.select();
            }
        }

        binding.facultyTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewModel.setSelectedFaculty(tab.getText().toString());
                loadTools();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    private void loadTools() {
        if (tools != null) {
            // Stop watching the old filter
            tools.removeObservers(getViewLifecycleOwner());
        }
        tools = viewModel.getTools();
        tools.observe(getViewLifecycleOwner(), new Observer<List<Tool>>() {
            @Override
            public void onChanged(List<Tool> list) {
                adapter.submitList(list);
                binding.tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
            }
        });
    }

    private void showListTitle() {
        if (viewModel.isOnlyAvailable()) {
            binding.tvListTitle.setText("Available around campus");
            binding.btnViewAll.setText("View all");
        } else {
            binding.tvListTitle.setText("All tools");
            binding.btnViewAll.setText("Available only");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}