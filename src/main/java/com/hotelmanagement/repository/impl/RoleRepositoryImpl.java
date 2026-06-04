package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.Role;
import com.hotelmanagement.repository.interfaces.RoleRepository;
import jakarta.persistence.EntityManager;

public class RoleRepositoryImpl
        implements RoleRepository {

    @Override
    public Role findByRoleName(String roleName) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT r FROM Role r WHERE r.roleName=:name",
                            Role.class)
                    .setParameter("name", roleName)
                    .getSingleResult();

        } finally {

            em.close();
        }
    }
}