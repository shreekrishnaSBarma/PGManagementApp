package com.example.pgmanagementapp.ui.analytics;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.FragmentAnalyticsTabBinding;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;

public class AnalyticsTabFragment extends Fragment {

    private static final String ARG_TAB_POSITION = "tab_position";
    private FragmentAnalyticsTabBinding binding;
    private int tabPosition;

    public static AnalyticsTabFragment newInstance(int position) {
        AnalyticsTabFragment fragment = new AnalyticsTabFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_TAB_POSITION, position);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            tabPosition = getArguments().getInt(ARG_TAB_POSITION);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAnalyticsTabBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupChart();

        return root;
    }

    private void setupChart() {
        View chartContainer = binding.chartContainer;
        
        switch (tabPosition) {
            case 0: // Food
                binding.textChartTitle.setText("Meal Attendance");
                PieChart pieChart = new PieChart(getContext());
                chartContainer = pieChart;
                // TODO: Setup pie chart data
                break;
            case 1: // Rooms
                binding.textChartTitle.setText("Room Occupancy by Floor");
                BarChart barChart = new BarChart(getContext());
                chartContainer = barChart;
                // TODO: Setup bar chart data
                break;
            case 2: // Occupancy
                binding.textChartTitle.setText("Monthly Attendance Trend");
                LineChart lineChart = new LineChart(getContext());
                chartContainer = lineChart;
                // TODO: Setup line chart data
                break;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

