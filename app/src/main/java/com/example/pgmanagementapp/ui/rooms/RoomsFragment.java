package com.example.pgmanagementapp.ui.rooms;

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
import com.example.pgmanagementapp.databinding.FragmentRoomsBinding;

public class RoomsFragment extends Fragment {

    private FragmentRoomsBinding binding;
    private RoomsViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(RoomsViewModel.class);

        binding = FragmentRoomsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupRecyclerView();
        setupSearch();

        return root;
    }

    private void setupRecyclerView() {
        binding.recyclerViewRooms.setLayoutManager(new LinearLayoutManager(getContext()));
        RoomsAdapter adapter = new RoomsAdapter();
        binding.recyclerViewRooms.setAdapter(adapter);

        viewModel.getRooms().observe(getViewLifecycleOwner(), adapter::submitList);
    }

    private void setupSearch() {
        binding.editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.filterRooms(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

