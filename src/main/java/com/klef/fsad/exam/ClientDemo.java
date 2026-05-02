package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
    	 
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // 🔹 INSERT
        session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Gaming Laptop");
        p.setDate(new Date());
        p.setStatus("Available");

        session.save(p);

        session.getTransaction().commit();
        System.out.println("Product Inserted");

        // 🔹 UPDATE
        session.beginTransaction();

        int pid = 1; // change ID if needed
        Product prod = session.get(Product.class, pid);

        if (prod != null) {
            prod.setName("Updated Laptop");
            prod.setStatus("Out of Stock");
            session.update(prod);
            System.out.println("Product Updated");
        } else {
            System.out.println("Product Not Found");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}