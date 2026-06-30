package com.example.pgmanagementapp.ui.community;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.FragmentCommunityBinding;

public class CommunityFragment extends Fragment {

    private FragmentCommunityBinding binding;
    private CommunityViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(CommunityViewModel.class);

        binding = FragmentCommunityBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupRecyclerView();
        setupFAB();

        return root;
    }

    private void setupRecyclerView() {
        binding.recyclerViewCommunity.setLayoutManager(new LinearLayoutManager(getContext()));
        CommunityPostAdapter adapter = new CommunityPostAdapter();
        binding.recyclerViewCommunity.setAdapter(adapter);

        viewModel.getPosts().observe(getViewLifecycleOwner(), adapter::submitList);
    }

    private void setupFAB() {
        binding.fabNewPost.setOnClickListener(v -> {
            // TODO: Show dialog to create new post
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

