package com.example.smartcampusstudyroommanager;

import java.util.ArrayList;

public class StudyRoomManager {

    private ArrayList<StudyRoom> rooms;

    // Constructor
    public StudyRoomManager() {
        rooms = new ArrayList<>();

        rooms.add(new StudyRoom("Room 101", 5));
        rooms.add(new StudyRoom("Room 102", 5));
        rooms.add(new StudyRoom("Room 103", 10));
        rooms.add(new StudyRoom("Room 104", 10));
    }

    // Getter method
    public ArrayList<StudyRoom> getRooms() {
        return rooms;
    }

    // Recommend an available room based on group size
    public StudyRoom recommendRoom(int groupSize) {
        for (int i = 0; i < rooms.size(); i++) {
            StudyRoom room = rooms.get(i);

            if (!room.isReserved() && room.getCapacity() >= groupSize) {
                return room;
            }
        }

        return null;
    }

    // Recursively update the countdown of each study room
    public void updateAllRooms(int index) {
        if (index == rooms.size()) {
            return;
        }

        rooms.get(index).updateTimer();

        updateAllRooms(index + 1);
    }
}