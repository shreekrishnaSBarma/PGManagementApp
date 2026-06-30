package com.example.pgmanagementapp.ui.profile;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private ProfileViewModel viewModel;
    private SharedPreferences sharedPreferences;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);

        binding = FragmentProfileBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        sharedPreferences = requireContext().getSharedPreferences("PGAppPrefs", 0);

        setupUserInfo();
        setupButtons();
        setupSwitches();

        return root;
    }

    private void setupUserInfo() {
        // TODO: Load user info from ViewModel/SharedPreferences
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                binding.textUserName.setText(user.getName());
                binding.textUserRole.setText(user.getRole() + (user.getRoomNumber() != null ? " • Room " + user.getRoomNumber() : ""));
                binding.textMobile.setText(user.getPhone());
                binding.textEmail.setText(user.getEmail());
            }
        });
    }

    private void setupButtons() {
        binding.btnEditProfile.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Edit Profile", Toast.LENGTH_SHORT).show();
            // TODO: Navigate to edit profile screen
        });

        binding.btnChangePassword.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Change Password", Toast.LENGTH_SHORT).show();
            // TODO: Show change password dialog
        });

        binding.btnLogout.setOnClickListener(v -> {
            // TODO: Logout and navigate to login screen
            Toast.makeText(getContext(), "Logout", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupSwitches() {
        // Notifications switch
        boolean notificationsEnabled = sharedPreferences.getBoolean("notifications_enabled", true);
        binding.switchNotifications.setChecked(notificationsEnabled);
        binding.switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sharedPreferences.edit().putBoolean("notifications_enabled", isChecked).apply();
        });

        // Dark mode switch
        int nightMode = AppCompatDelegate.getDefaultNightMode();
        boolean darkModeEnabled = nightMode == AppCompatDelegate.MODE_NIGHT_YES;
        binding.switchDarkMode.setChecked(darkModeEnabled);
        binding.switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
            sharedPreferences.edit().putBoolean("dark_mode", isChecked).apply();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

