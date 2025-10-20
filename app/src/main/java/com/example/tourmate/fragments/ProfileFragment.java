package com.example.tourmate.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.tourmate.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {
    private FragmentProfileBinding binding;
    private SharedPreferences prefs;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        prefs = requireContext().getSharedPreferences("user_prefs", 0);

        setupProfile();
        setupClickListeners();

        return binding.getRoot();
    }

    private void setupProfile() {
        // Load user data from SharedPreferences or Firebase
        String userName = prefs.getString("user_name", "Jisan Ahmed");
        String userEmail = prefs.getString("user_email", "jisan@tourmate.com");

        binding.userName.setText(userName);
        binding.userEmail.setText(userEmail);
    }

    private void setupClickListeners() {
        binding.editProfileLayout.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Edit Profile clicked", Toast.LENGTH_SHORT).show();
            // Navigate to edit profile activity
        });

        binding.bookingsLayout.setOnClickListener(v -> {
            Toast.makeText(getContext(), "My Bookings clicked", Toast.LENGTH_SHORT).show();
        });

        binding.paymentsLayout.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Payment Methods clicked", Toast.LENGTH_SHORT).show();
        });

        binding.settingsLayout.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Settings clicked", Toast.LENGTH_SHORT).show();
        });

        binding.helpLayout.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Help & Support clicked", Toast.LENGTH_SHORT).show();
        });

        binding.logoutButton.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Logout clicked", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}