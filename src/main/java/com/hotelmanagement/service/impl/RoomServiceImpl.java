package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.Room;
import com.hotelmanagement.repository.impl.RoomRepositoryImpl;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.RoomService;

import java.util.List;

public class RoomServiceImpl
        implements RoomService {

    private final RoomRepository roomRepository =
            new RoomRepositoryImpl();

    @Override
    public void createRoom(Room room) {

        roomRepository.save(room);
    }

    @Override
    public List<Room> getAllRooms() {

        return roomRepository.findAll();
    }

    @Override
    public Room getRoom(Long id) {

        return roomRepository.findById(id);
    }

    @Override
    public void updateRoom(Room room) {

        roomRepository.update(room);
    }

    @Override
    public void deleteRoom(Long id) {

        roomRepository.delete(id);
    }

    @Override
    public List<Room> getAvailableRooms() {

        return roomRepository.findAvailableRooms();
    }
}