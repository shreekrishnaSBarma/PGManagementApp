package com.example.pgmanagementapp.ui.food;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.FragmentFoodAttendanceBinding;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FoodAttendanceFragment extends Fragment {

    private FragmentFoodAttendanceBinding binding;
    private FoodAttendanceViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(FoodAttendanceViewModel.class);

        binding = FragmentFoodAttendanceBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupDatePicker();
        setupRecyclerViews();
        setupCharts();
        setupFAB();

        return root;
    }

    private void setupDatePicker() {
        MaterialAutoCompleteTextView datePicker = binding.datePicker;
        datePicker.setOnClickListener(v -> {
            MaterialDatePicker<Long> datePickerDialog = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select Date")
                    .setSelection(System.currentTimeMillis())
                    .build();

            datePickerDialog.addOnPositiveButtonClickListener(selection -> {
                SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                datePicker.setText(sdf.format(new Date(selection)));
                // TODO: Load attendance data for selected date
                viewModel.loadAttendanceForDate(new Date(selection));
            });

            datePickerDialog.show(getParentFragmentManager(), "DATE_PICKER");
        });
    }

    private void setupRecyclerViews() {
        // Breakfast RecyclerView
        binding.recyclerViewBreakfast.setLayoutManager(new LinearLayoutManager(getContext()));
        AttendanceAdapter breakfastAdapter = new AttendanceAdapter("Breakfast");
        binding.recyclerViewBreakfast.setAdapter(breakfastAdapter);

        // Lunch RecyclerView
        binding.recyclerViewLunch.setLayoutManager(new LinearLayoutManager(getContext()));
        AttendanceAdapter lunchAdapter = new AttendanceAdapter("Lunch");
        binding.recyclerViewLunch.setAdapter(lunchAdapter);

        // Dinner RecyclerView
        binding.recyclerViewDinner.setLayoutManager(new LinearLayoutManager(getContext()));
        AttendanceAdapter dinnerAdapter = new AttendanceAdapter("Dinner");
        binding.recyclerViewDinner.setAdapter(dinnerAdapter);

        // Observe data
        viewModel.getBreakfastAttendance().observe(getViewLifecycleOwner(), breakfastAdapter::submitList);
        viewModel.getLunchAttendance().observe(getViewLifecycleOwner(), lunchAdapter::submitList);
        viewModel.getDinnerAttendance().observe(getViewLifecycleOwner(), dinnerAdapter::submitList);
    }

    private void setupCharts() {
        // TODO: Setup bar chart with MPAndroidChart
        viewModel.getAttendanceStats().observe(getViewLifecycleOwner(), stats -> {
            if (stats != null) {
                // Update bar chart
            }
        });
    }

    private void setupFAB() {
        binding.fabAddAttendance.setOnClickListener(v -> {
            // TODO: Show dialog to add manual attendance entry
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

