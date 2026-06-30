package com.example.pgmanagementapp.ui.community;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.pgmanagementapp.models.CommunityPost;

import java.util.ArrayList;
import java.util.List;

public class CommunityViewModel extends ViewModel {

    private final MutableLiveData<List<CommunityPost>> posts;

    public CommunityViewModel() {
        posts = new MutableLiveData<>();
        posts.setValue(new ArrayList<>());
        // TODO: Load from Firestore
    }

    public LiveData<List<CommunityPost>> getPosts() {
        return posts;
    }

    public void refreshPosts() {
        // TODO: Refresh from Firestore
    }
}

