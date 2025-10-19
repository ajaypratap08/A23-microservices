package org.example;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- Create Laptops ---
        // 1. Create the first Laptop object
//        Laptop l1 = new Laptop();
//        l1.setLid(1);
//        l1.setBrand("ASUS");
//        l1.setModal("Strix");
//        l1.setRam("32GB");

//        Laptop l2 = new Laptop();
//        l2.setLid(2); l2.setBrand("HP"); l2.setModal("Pavilion"); l2.setRam("7GB");
//
//        Laptop l3 = new Laptop();
//        l3.setLid(3); l3.setBrand("Apple"); l3.setModal("MacBook Air"); l3.setRam("8GB");
//
//        // --- Create Aliens ---
//        Alien a1 = new Alien();
//        a1.setAid(101); a1.setAname("Ajay"); a1.setTech("Java");
//
//        Alien a2 = new Alien();
//        a2.setAid(102); a2.setAname("Harsh"); a2.setTech("Python");
//
//        // --- Assign laptops ---
//        a1.setLaptops(Arrays.asList(l1, l2)); // Ajay -> Dell, HP
//        a2.setLaptops(Arrays.asList(l3));     // Harsh -> Apple

        // --- Hibernate setup ---
        SessionFactory sf = new Configuration()
                .configure("hibernate.cfg.xml")
//                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .buildSessionFactory();

        Session session = sf.openSession();
//        Transaction tx = session.beginTransaction();

//        // --- Persist data ---
//        session.persist(a1);
//        session.persist(a2);
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(l2);
//        session.persist(l3);
        String brand = "ASUS";
        Query query = session.createQuery("select brand from Laptop where brand like ?1");
        query.setParameter(1,brand);
        List<String> laptops = query.getResultList();
        Laptop l2 = session.getReference(Laptop.class,2);
        /* Laptop l1 = session.find(Laptop.class, 1); */
//        System.out.println(l2);

//        tx.commit();
        session.close();

        // --- Fetch from new session to see Lazy fetch ---
//        Session session2 = sf.openSession();
//        Alien fetchedAlien = session2.get(Alien.class, 101); // Ajay
//        System.out.println("Fetched Alien: " + fetchedAlien);
//
//        // Lazy fetch: laptops loaded now only when accessed
//        System.out.println("Laptops of Ajay: " + fetchedAlien.getLaptops());
//
//        session2.close();
        sf.close();
    }
}
