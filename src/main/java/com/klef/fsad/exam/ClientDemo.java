package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Supplier.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction t1 = session.beginTransaction();

        Supplier s = new Supplier();
        s.setName("ABC");
        s.setDescription("Test Supplier");
        s.setDate(new Date());
        s.setStatus("Active");

        session.persist(s);
        t1.commit();

        System.out.println("Inserted");
        Transaction t2 = session.beginTransaction();

        Supplier sup = session.get(Supplier.class, s.getId());
        if (sup != null) {
            sup.setName("Updated Name");
            sup.setStatus("Inactive");
        }

        t2.commit();

        System.out.println("Updated");

        session.close();
        factory.close();
    }
}