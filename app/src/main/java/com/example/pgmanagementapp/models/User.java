package com.example.pgmanagementapp.models;

public class User {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String role; // "Owner", "Tenant", "Staff"
    private String roomNumber;
    private String floor;
    private String language;
    private String nativePlace;
    private String profileImageUrl;
    private String pgName;

    public User() {
        // Default constructor for Firestore
    }

    public User(String id, String name, String email, String phone, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getNativePlace() { return nativePlace; }
    public void setNativePlace(String nativePlace) { this.nativePlace = nativePlace; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public String getPgName() { return pgName; }
    public void setPgName(String pgName) { this.pgName = pgName; }
}

