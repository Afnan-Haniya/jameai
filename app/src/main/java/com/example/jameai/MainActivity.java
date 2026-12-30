package com.example.jameai;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.jameai.databinding.ActivityMainBinding;
import com.example.jameai.databinding.NavHeaderBinding;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private JameaiViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(JameaiViewModel.class);

        setupBottomNavigation();
        setupDrawer();
        setupBackButton();

        if (savedInstanceState == null) {
            showScreen(R.id.nav_home);
        }
    }

    @Override
    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        // Also runs after rotation, when the selected tab is restored
        updateTitle(binding.bottomNavigation.getSelectedItemId());
    }

    /** Opens a bottom tab from code, for example after publishing a tool. */
    public void openTab(int itemId) {
        binding.bottomNavigation.setSelectedItemId(itemId);
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                showScreen(item.getItemId());
                return true;
            }
        });
        // Pressing the open tab again must not clear what the student typed
        binding.bottomNavigation.setOnItemReselectedListener(new NavigationBarView.OnItemReselectedListener() {
            @Override
            public void onNavigationItemReselected(@NonNull MenuItem item) {
            }
        });
    }

    private void setupDrawer() {
        binding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        binding.navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                binding.drawerLayout.closeDrawer(GravityCompat.START);
                if (item.getItemId() == R.id.drawer_logout) {
                    logout();
                } else {
                    openTab(item.getItemId());
                }
                return false;
            }
        });

        final NavHeaderBinding header = NavHeaderBinding.bind(binding.navigationView.getHeaderView(0));
        viewModel.getCurrentUser().observe(this, new Observer<User>() {
            @Override
            public void onChanged(User user) {
                if (user != null) {
                    header.tvHeaderName.setText(user.getFullName());
                    header.tvHeaderUniversity.setText(user.getUniversityName());
                }
            }
        });
    }

    private void setupBackButton() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                } else if (binding.bottomNavigation.getSelectedItemId() != R.id.nav_home) {
                    openTab(R.id.nav_home);
                } else {
                    finish();
                }
            }
        });
    }

    private void showScreen(int itemId) {
        updateTitle(itemId);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.mainContainer, createScreen(itemId))
                .commit();
    }

    private Fragment createScreen(int itemId) {
        if (itemId == R.id.nav_profile) {
            return new ProfileFragment();
        } else if (itemId == R.id.nav_meetups) {
            return ComingSoonFragment.newInstance("Safe meetup points are planned for Sprint 4.");
        } else if (itemId == R.id.nav_rentals) {
            return ComingSoonFragment.newInstance("My rentals is the next step of US03.");
        } else if (itemId == R.id.nav_add_tool) {
            return ComingSoonFragment.newInstance("Adding tools comes with US04.");
        } else {
            return ComingSoonFragment.newInstance("The tools list is the next step of US03.");
        }
    }

    private void updateTitle(int itemId) {
        if (itemId == R.id.nav_add_tool) {
            binding.toolbar.setTitle("Add a tool");
        } else if (itemId == R.id.nav_rentals) {
            binding.toolbar.setTitle("My rentals");
        } else if (itemId == R.id.nav_meetups) {
            binding.toolbar.setTitle("Safe meetups");
        } else if (itemId == R.id.nav_profile) {
            binding.toolbar.setTitle("Profile");
        } else {
            binding.toolbar.setTitle("Jame3i");
        }
    }

    public void logout() {
        viewModel.logoutUser();
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}