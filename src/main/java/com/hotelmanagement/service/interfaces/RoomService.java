package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.Room;

import java.util.List;

public interface RoomService {

    void createRoom(Room room);

    List<Room> getAllRooms();

    Room getRoom(Long id);

    void updateRoom(Room room);

    void deleteRoom(Long id);

    List<Room> getAvailableRooms();
}