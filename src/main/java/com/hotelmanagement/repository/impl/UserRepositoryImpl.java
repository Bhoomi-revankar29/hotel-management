package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.User;
import com.hotelmanagement.repository.interfaces.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class UserRepositoryImpl
        implements UserRepository {

    @Override
    public void save(User user) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            em.persist(user);

            tx.commit();

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;

        } finally {

            em.close();
        }
    }
    @Override
    public List<User> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "FROM User",
                            User.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }
    @Override
    public User findByEmail(String email) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            TypedQuery<User> query =
                    em.createQuery(
                            "SELECT u FROM User u WHERE u.email=:email",
                            User.class);

            query.setParameter("email", email);

            return query
                    .getResultStream()
                    .findFirst()
                    .orElse(null);

        } finally {

            em.close();
        }
    }
}