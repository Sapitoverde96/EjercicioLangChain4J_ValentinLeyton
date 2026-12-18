package com.cesur.valentin;

import lombok.Getter;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionFactoryProvider {
    @Getter
    private final static SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
    private SessionFactoryProvider() {}
}