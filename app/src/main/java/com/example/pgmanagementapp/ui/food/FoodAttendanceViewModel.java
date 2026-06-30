package com.example.pgmanagementapp.ui.food;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.pgmanagementapp.models.FoodAttendance;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FoodAttendanceViewModel extends ViewModel {

    private final MutableLiveData<List<FoodAttendance>> breakfastAttendance;
    private final MutableLiveData<List<FoodAttendance>> lunchAttendance;
    private final MutableLiveData<List<FoodAttendance>> dinnerAttendance;
    private final MutableLiveData<AttendanceStats> attendanceStats;

    public FoodAttendanceViewModel() {
        breakfastAttendance = new MutableLiveData<>();
        lunchAttendance = new MutableLiveData<>();
        dinnerAttendance = new MutableLiveData<>();
        attendanceStats = new MutableLiveData<>();

        // Initialize with empty lists
        breakfastAttendance.setValue(new ArrayList<>());
        lunchAttendance.setValue(new ArrayList<>());
        dinnerAttendance.setValue(new ArrayList<>());
    }

    public LiveData<List<FoodAttendance>> getBreakfastAttendance() {
        return breakfastAttendance;
    }

    public LiveData<List<FoodAttendance>> getLunchAttendance() {
        return lunchAttendance;
    }

    public LiveData<List<FoodAttendance>> getDinnerAttendance() {
        return dinnerAttendance;
    }

    public LiveData<AttendanceStats> getAttendanceStats() {
        return attendanceStats;
    }

    public void loadAttendanceForDate(Date date) {
        // TODO: Load from Firestore
    }

    public static class AttendanceStats {
        private int breakfastPresent;
        private int breakfastAbsent;
        private int lunchPresent;
        private int lunchAbsent;
        private int dinnerPresent;
        private int dinnerAbsent;

        // Getters and setters
        public int getBreakfastPresent() { return breakfastPresent; }
        public void setBreakfastPresent(int breakfastPresent) { this.breakfastPresent = breakfastPresent; }
        public int getBreakfastAbsent() { return breakfastAbsent; }
        public void setBreakfastAbsent(int breakfastAbsent) { this.breakfastAbsent = breakfastAbsent; }
        public int getLunchPresent() { return lunchPresent; }
        public void setLunchPresent(int lunchPresent) { this.lunchPresent = lunchPresent; }
        public int getLunchAbsent() { return lunchAbsent; }
        public void setLunchAbsent(int lunchAbsent) { this.lunchAbsent = lunchAbsent; }
        public int getDinnerPresent() { return dinnerPresent; }
        public void setDinnerPresent(int dinnerPresent) { this.dinnerPresent = dinnerPresent; }
        public int getDinnerAbsent() { return dinnerAbsent; }
        public void setDinnerAbsent(int dinnerAbsent) { this.dinnerAbsent = dinnerAbsent; }
    }
}

