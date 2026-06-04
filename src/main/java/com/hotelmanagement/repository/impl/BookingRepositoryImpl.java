package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.Booking;
import com.hotelmanagement.repository.interfaces.BookingRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class BookingRepositoryImpl implements BookingRepository {

    @Override
    public void save(Booking booking) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(booking);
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
    public List<Booking> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                    "FROM Booking",
                    Booking.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    @Override
    public List<Booking> findByUserId(Long userId) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                            "SELECT b FROM Booking b WHERE b.user.userId = :userId",
                            Booking.class)
                    .setParameter("userId", userId)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    @Override
    public Booking findById(Long bookingId) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.find(Booking.class, bookingId);

        } finally {
            em.close();
        }
    }

    @Override
    public void update(Booking booking) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.merge(booking);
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
}