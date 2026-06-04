package com.hotelmanagement.util;

import com.hotelmanagement.config.JPAUtil;
import jakarta.persistence.EntityManager;

public class TestConnection {

    public static void main(String[] args) {

        EntityManager em =
                JPAUtil
                        .getEntityManagerFactory()
                        .createEntityManager();

        System.out.println("Connected Successfully");

        em.close();

        JPAUtil.shutdown();
    }
}