package com.example.pgmanagementapp.ui.directory;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.pgmanagementapp.models.User;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DirectoryViewModel extends ViewModel {

    private final MutableLiveData<List<User>> users;
    private final MutableLiveData<List<User>> filteredUsers;
    private List<User> allUsers;
    private String currentFilter = "All";
    private String currentSearchQuery = "";

    public DirectoryViewModel() {
        users = new MutableLiveData<>();
        filteredUsers = new MutableLiveData<>();
        allUsers = new ArrayList<>();
        users.setValue(new ArrayList<>());
        filteredUsers.setValue(new ArrayList<>());
        // TODO: Load from Firestore
    }

    public LiveData<List<User>> getUsers() {
        return filteredUsers;
    }

    public void setFilter(String filter) {
        currentFilter = filter;
        applyFilters();
    }

    public void filterUsers(String query) {
        currentSearchQuery = query;
        applyFilters();
    }

    private void applyFilters() {
        List<User> filtered = allUsers;

        // Apply role filter
        if (!currentFilter.equals("All")) {
            filtered = filtered.stream()
                    .filter(user -> user.getRole().equals(currentFilter))
                    .collect(Collectors.toList());
        }

        // Apply search query
        if (!currentSearchQuery.isEmpty()) {
            filtered = filtered.stream()
                    .filter(user -> user.getName().toLowerCase().contains(currentSearchQuery.toLowerCase()) ||
                            (user.getRoomNumber() != null && user.getRoomNumber().toLowerCase().contains(currentSearchQuery.toLowerCase())))
                    .collect(Collectors.toList());
        }

        filteredUsers.setValue(filtered);
    }
}

