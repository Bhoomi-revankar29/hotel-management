package com.hotelmanagement.service.impl;

import com.hotelmanagement.dto.RegisterUserDTO;
import com.hotelmanagement.model.Role;
import com.hotelmanagement.model.User;
import com.hotelmanagement.repository.impl.RoleRepositoryImpl;
import com.hotelmanagement.repository.impl.UserRepositoryImpl;
import com.hotelmanagement.repository.interfaces.RoleRepository;
import com.hotelmanagement.repository.interfaces.UserRepository;
import com.hotelmanagement.service.interfaces.UserService;
import com.hotelmanagement.dto.LoginDTO;
import java.util.List;
public class UserServiceImpl
        implements UserService {

    private final UserRepository userRepository =
            new UserRepositoryImpl();

    private final RoleRepository roleRepository =
            new RoleRepositoryImpl();

    @Override
    public User login(LoginDTO dto) {

        User user =
                userRepository.findByEmail(
                        dto.getEmail());

        if (user == null) {

            throw new RuntimeException(
                    "Invalid Email");
        }

        if (!user.getPassword()
                .equals(dto.getPassword())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        return user;
    }

    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }
    @Override
    public void register(RegisterUserDTO dto) {

        User existingUser =
                userRepository.findByEmail(
                        dto.getEmail());

        if (existingUser != null) {

            throw new RuntimeException(
                    "Email already registered");
        }

        Role customerRole =
                roleRepository.findByRoleName(
                        "CUSTOMER");

        User user = new User();

        user.setFullName(
                dto.getFullName());

        user.setEmail(
                dto.getEmail());

        user.setPassword(
                dto.getPassword());

        user.setPhone(
                dto.getPhone());

        user.setRole(
                customerRole);

        userRepository.save(user);
    }
}