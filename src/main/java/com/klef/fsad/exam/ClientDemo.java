package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Dell Laptop");
        p.setDate(new Date());
        p.setStatus("Available");

        session.save(p);

        Product p1 = session.get(Product.class,1);
        p1.setName("Updated Laptop");
        p1.setStatus("Sold");

        session.update(p1);

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Record Inserted and Updated Successfully");
    }
}