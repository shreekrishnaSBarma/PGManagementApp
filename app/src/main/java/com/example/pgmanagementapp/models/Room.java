package com.example.pgmanagementapp.models;

public class Room {
    private String id;
    private String roomNumber;
    private String floor;
    private int totalCapacity;
    private int currentOccupancy;
    private int sharing; // 1, 2, 3, 4
    private String status; // "Available", "Full", "Partial"
    private double rent;

    public Room() {
        // Default constructor for Firestore
    }

    public Room(String id, String roomNumber, String floor, int totalCapacity, int sharing) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.floor = floor;
        this.totalCapacity = totalCapacity;
        this.sharing = sharing;
        this.currentOccupancy = 0;
        this.status = "Available";
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }

    public int getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(int totalCapacity) { this.totalCapacity = totalCapacity; }

    public int getCurrentOccupancy() { return currentOccupancy; }
    public void setCurrentOccupancy(int currentOccupancy) {
        this.currentOccupancy = currentOccupancy;
        updateStatus();
    }

    public int getSharing() { return sharing; }
    public void setSharing(int sharing) { this.sharing = sharing; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getRent() { return rent; }
    public void setRent(double rent) { this.rent = rent; }

    private void updateStatus() {
        if (currentOccupancy == 0) {
            status = "Available";
        } else if (currentOccupancy >= totalCapacity) {
            status = "Full";
        } else {
            status = "Partial";
        }
    }

    public int getAvailableSlots() {
        return totalCapacity - currentOccupancy;
    }
}

