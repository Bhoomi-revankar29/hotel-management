package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.Room;
import com.hotelmanagement.repository.interfaces.RoomRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class RoomRepositoryImpl
        implements RoomRepository {

    @Override
    public void save(Room room) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            em.persist(room);

            tx.commit();

        } catch (Exception e) {

            tx.rollback();

            throw e;

        } finally {

            em.close();
        }
    }

    @Override
    public List<Room> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "FROM Room",
                            Room.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }

    @Override
    public Room findById(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.find(Room.class, id);

        } finally {

            em.close();
        }
    }

    @Override
    public void update(Room room) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            em.merge(room);

            tx.commit();

        } catch (Exception e) {

            tx.rollback();

            throw e;

        } finally {

            em.close();
        }
    }

    @Override
    public void delete(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            Room room =
                    em.find(Room.class, id);

            if (room != null) {

                em.remove(room);
            }

            tx.commit();

        } catch (Exception e) {

            tx.rollback();

            throw e;

        } finally {

            em.close();
        }
    }

    @Override
    public List<Room> findAvailableRooms() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "FROM Room WHERE status='AVAILABLE'",
                            Room.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }
}