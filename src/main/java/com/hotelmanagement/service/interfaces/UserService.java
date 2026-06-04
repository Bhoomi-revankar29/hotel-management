package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.dto.LoginDTO;
import com.hotelmanagement.dto.RegisterUserDTO;
import com.hotelmanagement.model.User;

import java.util.List;

public interface UserService {

    User login(LoginDTO dto);

    void register(RegisterUserDTO dto);

    List<User> getAllUsers();
}