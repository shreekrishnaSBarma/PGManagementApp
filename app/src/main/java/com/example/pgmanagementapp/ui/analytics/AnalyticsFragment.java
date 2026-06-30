package com.example.pgmanagementapp.ui.analytics;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.FragmentAnalyticsBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class AnalyticsFragment extends Fragment {

    private FragmentAnalyticsBinding binding;
    private AnalyticsViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(AnalyticsViewModel.class);

        binding = FragmentAnalyticsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupViewPager();
        setupFAB();

        return root;
    }

    private void setupViewPager() {
        AnalyticsPagerAdapter adapter = new AnalyticsPagerAdapter(this);
        binding.viewPager.setAdapter(adapter);

        new TabLayoutMediator(binding.tabLayout, binding.viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Food");
                            break;
                        case 1:
                            tab.setText("Rooms");
                            break;
                        case 2:
                            tab.setText("Occupancy");
                            break;
                    }
                }).attach();
    }

    private void setupFAB() {
        binding.fabExport.setOnClickListener(v -> {
            // TODO: Export analytics data to PDF/Excel
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

