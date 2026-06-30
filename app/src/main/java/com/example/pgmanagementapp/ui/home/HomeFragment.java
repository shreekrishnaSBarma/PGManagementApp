package com.example.pgmanagementapp.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.models.CommunityPost;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private HomeViewModel homeViewModel;
    private View rootView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        // Inflate dashboard layout directly
        rootView = inflater.inflate(R.layout.fragment_dashboard, container, false);

        setupGreeting(rootView);
        setupFoodAttendance(rootView);
        setupPieChart(rootView);
        setupCommunityHighlights(rootView);
        setupQuickActions(rootView);

        return rootView;
    }

    private void setupGreeting(View root) {
        // TODO: Get user name from SharedPreferences or ViewModel
        String userName = "User";
        String pgName = "PG Name";
        android.widget.TextView textGreeting = root.findViewById(R.id.textGreeting);
        android.widget.TextView textPgName = root.findViewById(R.id.textPgName);
        if (textGreeting != null) textGreeting.setText("Good Morning, " + userName + " 👋");
        if (textPgName != null) textPgName.setText("Here's what's happening today at " + pgName);
    }

    private void setupFoodAttendance(View root) {
        MaterialCheckBox checkboxBreakfast = root.findViewById(R.id.checkboxBreakfast);
        MaterialCheckBox checkboxLunch = root.findViewById(R.id.checkboxLunch);
        MaterialCheckBox checkboxDinner = root.findViewById(R.id.checkboxDinner);
        Chip chipAttendanceBadge = root.findViewById(R.id.chipAttendanceBadge);

        if (checkboxBreakfast != null) {
            checkboxBreakfast.setOnCheckedChangeListener((buttonView, isChecked) -> {
                // TODO: Update attendance in Firebase
                updateAttendanceBadge(root);
            });
        }

        if (checkboxLunch != null) {
            checkboxLunch.setOnCheckedChangeListener((buttonView, isChecked) -> {
                // TODO: Update attendance in Firebase
                updateAttendanceBadge(root);
            });
        }

        if (checkboxDinner != null) {
            checkboxDinner.setOnCheckedChangeListener((buttonView, isChecked) -> {
                // TODO: Update attendance in Firebase
                updateAttendanceBadge(root);
            });
        }

        // Observe attendance data
        homeViewModel.getLunchAttendance().observe(getViewLifecycleOwner(), attendance -> {
            if (attendance != null && chipAttendanceBadge != null) {
                chipAttendanceBadge.setText(attendance.getPresent() + "/" + attendance.getTotal() + " present for lunch");
            }
        });
    }

    private void updateAttendanceBadge(View root) {
        // TODO: Calculate and update badge
    }

    private void setupPieChart(View root) {
        PieChart pieChart = root.findViewById(R.id.pieChartAttendance);
        if (pieChart == null) return;

        pieChart.getDescription().setEnabled(false);
        pieChart.setRotationEnabled(true);
        pieChart.setHoleRadius(0f);
        pieChart.setTransparentCircleRadius(0f);

        // Sample data
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(18f, "Present"));
        entries.add(new PieEntry(6f, "Absent"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(new int[]{getResources().getColor(R.color.secondary, null), getResources().getColor(R.color.error, null)});
        dataSet.setValueTextSize(12f);

        PieData pieData = new PieData(dataSet);
        pieChart.setData(pieData);
        pieChart.invalidate();

        // Observe real-time data
        homeViewModel.getAttendanceData().observe(getViewLifecycleOwner(), data -> {
            if (data != null) {
                // Update chart with new data
                List<PieEntry> newEntries = new ArrayList<>();
                newEntries.add(new PieEntry(data.getPresent(), "Present"));
                newEntries.add(new PieEntry(data.getAbsent(), "Absent"));
                dataSet.setValues(newEntries);
                pieChart.notifyDataSetChanged();
                pieChart.invalidate();
            }
        });
    }

    private void setupCommunityHighlights(View root) {
        androidx.recyclerview.widget.RecyclerView recyclerView = root.findViewById(R.id.recyclerViewCommunity);
        MaterialButton btnViewAll = root.findViewById(R.id.btnViewAllCommunity);

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            CommunityHighlightAdapter adapter = new CommunityHighlightAdapter();
            recyclerView.setAdapter(adapter);

            // Observe community posts
            homeViewModel.getCommunityPosts().observe(getViewLifecycleOwner(), posts -> {
                if (posts != null && !posts.isEmpty()) {
                    adapter.submitList(posts.subList(0, Math.min(3, posts.size())));
                }
            });
        }

        if (btnViewAll != null) {
            btnViewAll.setOnClickListener(v -> {
                // TODO: Navigate to community board
                Toast.makeText(getContext(), "Navigate to Community Board", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void setupQuickActions(View root) {
        MaterialCardView cardQuickActions = root.findViewById(R.id.cardQuickActions);
        MaterialButton btnAddRoom = root.findViewById(R.id.btnAddRoom);
        MaterialButton btnAddTenant = root.findViewById(R.id.btnAddTenant);
        MaterialButton btnManageStaff = root.findViewById(R.id.btnManageStaff);

        // Show quick actions only for Owner
        // TODO: Check user role from SharedPreferences
        boolean isOwner = false; // Replace with actual check
        if (isOwner && cardQuickActions != null) {
            cardQuickActions.setVisibility(View.VISIBLE);
            if (btnAddRoom != null) {
                btnAddRoom.setOnClickListener(v -> {
                    Toast.makeText(getContext(), "Add Room", Toast.LENGTH_SHORT).show();
                });
            }
            if (btnAddTenant != null) {
                btnAddTenant.setOnClickListener(v -> {
                    Toast.makeText(getContext(), "Add Tenant", Toast.LENGTH_SHORT).show();
                });
            }
            if (btnManageStaff != null) {
                btnManageStaff.setOnClickListener(v -> {
                    Toast.makeText(getContext(), "Manage Staff", Toast.LENGTH_SHORT).show();
                });
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        rootView = null;
    }

    // Inner class for attendance data
    public static class AttendanceData {
        private int present;
        private int absent;

        public AttendanceData(int present, int absent) {
            this.present = present;
            this.absent = absent;
        }

        public int getPresent() { return present; }
        public int getAbsent() { return absent; }
    }

    // Inner class for attendance summary
    public static class AttendanceSummary {
        private int present;
        private int total;

        public AttendanceSummary(int present, int total) {
            this.present = present;
            this.total = total;
        }

        public int getPresent() { return present; }
        public int getTotal() { return total; }
    }
}