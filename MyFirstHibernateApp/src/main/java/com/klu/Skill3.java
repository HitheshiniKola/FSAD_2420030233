package com.klu;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class Skill3 {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product(1,"Amazon","3000"));
        session.save(new Product(2,"Flipkart","2000"));
        session.save(new Product(3,"Myntra","4000"));
        session.save(new Product(4,"Ajio","1500"));
        session.save(new Product(5,"Zudio","2500"));

        tx.commit();

        System.out.println("\n=== SORT ASC ===");
        List<Product> list = session.createQuery(
                "from Product p order by p.cost asc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName()+" "+p.getCost()));

        System.out.println("\n=== COUNT ===");
        Long total = session.createQuery(
                "select count(p) from Product p", Long.class)
                .getSingleResult();
        System.out.println("Total: " + total);

        System.out.println("\n=== LIKE STARTS WITH A ===");
        session.createQuery(
                "from Product p where p.name like 'A%'",
                Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName()));

        session.close();
    }
}
