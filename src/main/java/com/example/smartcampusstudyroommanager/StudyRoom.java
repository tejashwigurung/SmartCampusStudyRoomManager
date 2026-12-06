package com.example.smartcampusstudyroommanager;

public class StudyRoom {
    private String roomName;
    private int capacity;
    private boolean reserved;
    private int remainingTime;

    //Constructor
    public StudyRoom(String roomName, int capacity) {
        this.roomName = roomName;
        this.capacity = capacity;
        this.reserved = false;
        this.remainingTime = 0;
    }

    //Getter methods
    public String getRoomName() {
        return roomName;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isReserved() {
        return reserved;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    // Reserve the study room
    public void reserveRoom(int minutes) {
        if (!reserved && minutes > 0) {
            reserved = true;
            remainingTime = minutes * 60;
        }
    }

    // Release the study room
    public void releaseRoom() {
        reserved = false;
        remainingTime = 0;
    }
    // Update the remaining time
    public void updateTimer() {
        if (reserved && remainingTime > 0) {
            remainingTime--;

            if (remainingTime == 0) {
                releaseRoom();
            }
        }
    }
}
