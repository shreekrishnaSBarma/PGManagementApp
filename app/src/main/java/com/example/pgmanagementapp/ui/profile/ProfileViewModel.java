package com.example.pgmanagementapp.ui.profile;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.pgmanagementapp.models.User;

public class ProfileViewModel extends ViewModel {

    private final MutableLiveData<User> user;

    public ProfileViewModel() {
        user = new MutableLiveData<>();
        // TODO: Load user from SharedPreferences/Firestore
    }

    public LiveData<User> getUser() {
        return user;
    }
}

