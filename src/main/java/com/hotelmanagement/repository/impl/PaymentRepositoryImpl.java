package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.Payment;
import com.hotelmanagement.repository.interfaces.PaymentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class PaymentRepositoryImpl implements PaymentRepository {

    @Override
    public void save(Payment payment) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(payment);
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
    public List<Payment> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                    "FROM Payment",
                    Payment.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    @Override
    public Payment findById(Long paymentId) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.find(Payment.class, paymentId);

        } finally {
            em.close();
        }
    }

    @Override
    public void update(Payment payment) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.merge(payment);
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