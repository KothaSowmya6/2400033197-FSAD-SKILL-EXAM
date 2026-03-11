package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Delivery d1 = new Delivery("Order1", "Delivered");
        Delivery d2 = new Delivery("Order2", "Pending");

        session.save(d1);
        session.save(d2);

        tx.commit();
        session.close();

        System.out.println("Delivery Data Inserted Successfully");
    }
}