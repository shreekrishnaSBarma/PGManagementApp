package com.example.pgmanagementapp.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.pgmanagementapp.models.CommunityPost;

import java.util.ArrayList;
import java.util.List;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<HomeFragment.AttendanceData> attendanceData;
    private final MutableLiveData<HomeFragment.AttendanceSummary> lunchAttendance;
    private final MutableLiveData<List<CommunityPost>> communityPosts;

    public HomeViewModel() {
        attendanceData = new MutableLiveData<>();
        lunchAttendance = new MutableLiveData<>();
        communityPosts = new MutableLiveData<>();
        
        // Initialize with sample data
        attendanceData.setValue(new HomeFragment.AttendanceData(18, 6));
        lunchAttendance.setValue(new HomeFragment.AttendanceSummary(18, 24));
        communityPosts.setValue(new ArrayList<>());
        
        // TODO: Load data from Firebase Firestore
        loadAttendanceData();
        loadCommunityPosts();
    }

    public LiveData<HomeFragment.AttendanceData> getAttendanceData() {
        return attendanceData;
    }

    public LiveData<HomeFragment.AttendanceSummary> getLunchAttendance() {
        return lunchAttendance;
    }

    public LiveData<List<CommunityPost>> getCommunityPosts() {
        return communityPosts;
    }

    private void loadAttendanceData() {
        // TODO: Load from Firestore with real-time listener
    }

    private void loadCommunityPosts() {
        // TODO: Load from Firestore with real-time listener
    }

    public void refreshData() {
        loadAttendanceData();
        loadCommunityPosts();
    }
}