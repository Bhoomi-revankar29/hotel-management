package com.hotelmanagement.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.persistence.EntityManagerFactory;

@WebListener
public class ApplicationContextListener
        implements ServletContextListener {

    @Override
    public void contextInitialized(
            ServletContextEvent sce) {

        EntityManagerFactory emf =
                JPAUtil.getEntityManagerFactory();

        ServletContext context =
                sce.getServletContext();

        context.setAttribute(
                "emf",
                emf);

        System.out.println(
                "Application Started");
    }

    @Override
    public void contextDestroyed(
            ServletContextEvent sce) {

        JPAUtil.shutdown();

        System.out.println(
                "Application Stopped");
    }
}