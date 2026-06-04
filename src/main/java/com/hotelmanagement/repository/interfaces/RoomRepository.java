package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.Room;

import java.util.List;

public interface RoomRepository {

    void save(Room room);

    List<Room> findAll();

    Room findById(Long id);

    void update(Room room);

    void delete(Long id);

    List<Room> findAvailableRooms();
}