package com.example.pgmanagementapp.ui.rooms;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.pgmanagementapp.models.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RoomsViewModel extends ViewModel {

    private final MutableLiveData<List<Room>> rooms;
    private final MutableLiveData<List<Room>> filteredRooms;
    private List<Room> allRooms;

    public RoomsViewModel() {
        rooms = new MutableLiveData<>();
        filteredRooms = new MutableLiveData<>();
        allRooms = new ArrayList<>();
        rooms.setValue(new ArrayList<>());
        filteredRooms.setValue(new ArrayList<>());
        // TODO: Load from Firestore
    }

    public LiveData<List<Room>> getRooms() {
        return filteredRooms;
    }

    public void filterRooms(String query) {
        if (query == null || query.isEmpty()) {
            filteredRooms.setValue(allRooms);
        } else {
            List<Room> filtered = allRooms.stream()
                    .filter(room -> room.getRoomNumber().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
            filteredRooms.setValue(filtered);
        }
    }
}

