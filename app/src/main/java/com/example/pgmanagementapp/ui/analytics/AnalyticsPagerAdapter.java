package com.example.pgmanagementapp.ui.analytics;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class AnalyticsPagerAdapter extends FragmentStateAdapter {

    public AnalyticsPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public AnalyticsPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return AnalyticsTabFragment.newInstance(position);
    }

    @Override
    public int getItemCount() {
        return 3; // Food, Rooms, Occupancy
    }
}

