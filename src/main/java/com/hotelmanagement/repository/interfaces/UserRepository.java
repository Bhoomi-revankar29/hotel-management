package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.User;

import java.util.List;

public interface UserRepository {

    void save(User user);

    User findByEmail(String email);

    List<User> findAll();
}