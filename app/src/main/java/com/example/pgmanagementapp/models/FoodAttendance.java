package com.example.pgmanagementapp.models;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class FoodAttendance {
    private String id;
    private String userId;
    private String userName;
    private String roomNumber;
    private Date date;
    private boolean breakfast;
    private boolean lunch;
    private boolean dinner;
    private String mealType; // "Breakfast", "Lunch", "Dinner"

    public FoodAttendance() {
        // Default constructor for Firestore
    }

    public FoodAttendance(String userId, String userName, String roomNumber, Date date) {
        this.userId = userId;
        this.userName = userName;
        this.roomNumber = roomNumber;
        this.date = date;
        this.breakfast = true;
        this.lunch = true;
        this.dinner = true;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public boolean isBreakfast() { return breakfast; }
    public void setBreakfast(boolean breakfast) { this.breakfast = breakfast; }

    public boolean isLunch() { return lunch; }
    public void setLunch(boolean lunch) { this.lunch = lunch; }

    public boolean isDinner() { return dinner; }
    public void setDinner(boolean dinner) { this.dinner = dinner; }

    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }

    public boolean isPresentForMeal(String meal) {
        switch (meal.toLowerCase()) {
            case "breakfast": return breakfast;
            case "lunch": return lunch;
            case "dinner": return dinner;
            default: return false;
        }
    }
}

