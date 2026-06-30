package com.example.pgmanagementapp.ui.food;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.ItemAttendanceBinding;
import com.example.pgmanagementapp.models.FoodAttendance;
import com.google.android.material.chip.Chip;

public class AttendanceAdapter extends ListAdapter<FoodAttendance, AttendanceAdapter.ViewHolder> {

    private final String mealType;

    public AttendanceAdapter(String mealType) {
        super(new DiffUtil.ItemCallback<FoodAttendance>() {
            @Override
            public boolean areItemsTheSame(@NonNull FoodAttendance oldItem, @NonNull FoodAttendance newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull FoodAttendance oldItem, @NonNull FoodAttendance newItem) {
                return oldItem.equals(newItem);
            }
        });
        this.mealType = mealType;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAttendanceBinding binding = ItemAttendanceBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FoodAttendance attendance = getItem(position);
        holder.bind(attendance, mealType);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemAttendanceBinding binding;

        ViewHolder(ItemAttendanceBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(FoodAttendance attendance, String mealType) {
            binding.textUserName.setText(attendance.getUserName());
            binding.textRoomNumber.setText(attendance.getRoomNumber());

            boolean isPresent = attendance.isPresentForMeal(mealType);
            Chip chipStatus = binding.chipStatus;
            chipStatus.setText(isPresent ? "Present" : "Absent");
            chipStatus.setChipBackgroundColorResource(
                    isPresent ? R.color.secondary : R.color.error);
        }
    }
}

