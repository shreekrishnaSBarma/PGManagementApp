package com.example.pgmanagementapp.ui.directory;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.FragmentDirectoryBinding;
import com.google.android.material.chip.Chip;

public class DirectoryFragment extends Fragment {

    private FragmentDirectoryBinding binding;
    private DirectoryViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(DirectoryViewModel.class);

        binding = FragmentDirectoryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupRecyclerView();
        setupSearch();
        setupFilters();

        return root;
    }

    private void setupRecyclerView() {
        binding.recyclerViewDirectory.setLayoutManager(new LinearLayoutManager(getContext()));
        DirectoryAdapter adapter = new DirectoryAdapter();
        binding.recyclerViewDirectory.setAdapter(adapter);

        viewModel.getUsers().observe(getViewLifecycleOwner(), adapter::submitList);
    }

    private void setupSearch() {
        binding.editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.filterUsers(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupFilters() {
        binding.chipAll.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) viewModel.setFilter("All");
        });
        binding.chipTenants.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) viewModel.setFilter("Tenant");
        });
        binding.chipStaff.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) viewModel.setFilter("Staff");
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

