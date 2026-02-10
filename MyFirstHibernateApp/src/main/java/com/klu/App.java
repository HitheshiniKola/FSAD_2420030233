package com.klu;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        // ================= STUDENT INSERT =================
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        student s1 = new student(101, "Ram", "CSE");
        student s2 = new student(102, "Sita", "ECE");

        session.save(s1);
        session.save(s2);

        tx.commit();
        session.close();
        System.out.println("Students Inserted");

        // ================= STUDENT READ =================
        session = HibernateUtil.getSessionFactory().openSession();
        student s = session.get(student.class, 101);

        if (s != null) {
            System.out.println(s.getName() + " " + s.getDept());
        } else {
            System.out.println("Student not found");
        }

        session.close();


        // ================= PRODUCT INSERT =================
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        Product p1 = new Product(1, "Flipcart", "2000");
        Product p2 = new Product(2, "Meesho", "3000");
        Product p3 = new Product(3, "Myntra", "4000");
        Product p4 = new Product(4, "Amazon", "5000");

        session.save(p1);
        session.save(p2);
        session.save(p3);
        session.save(p4);

        tx.commit();
        session.close();
        System.out.println("Products Inserted");

        // ================= PRODUCT READ =================
        session = HibernateUtil.getSessionFactory().openSession();

        // changed ID from 122 → 1
        Product p = session.get(Product.class, 1);

        if (p != null) {
            System.out.println(p.getName() + " " + p.getCost());
        } else {
            System.out.println("Product not found");
        }

        session.close();
}
}