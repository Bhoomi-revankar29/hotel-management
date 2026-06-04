package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.Role;

public interface RoleRepository {

    Role findByRoleName(String roleName);
}