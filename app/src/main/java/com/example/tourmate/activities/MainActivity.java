package com.example.tourmate.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.tourmate.R;
import com.example.tourmate.databinding.ActivityMainBinding;
import com.example.tourmate.fragments.BookmarkFragment;
import com.example.tourmate.fragments.ExploreFragment;
import com.example.tourmate.fragments.HomeFragment;
import com.example.tourmate.fragments.ProfileFragment;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        // Load Home Fragment by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        // Setup ChipNavigationBar listener
        binding.chipNavigationBar.setOnItemSelectedListener(i -> {
            Fragment selectedFragment = null;

            if (i == R.id.home) {
                selectedFragment = new HomeFragment();
            } else if (i == R.id.profile) {
                selectedFragment = new ProfileFragment();
            } else if (i == R.id.explorer){
                selectedFragment = new ExploreFragment();
            } else if (i == R.id.bookmark){
                selectedFragment = new BookmarkFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}