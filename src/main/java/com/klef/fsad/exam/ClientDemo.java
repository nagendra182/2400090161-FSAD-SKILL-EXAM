
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Shipment.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment("Electronics Package", new Date(), "Shipped");

        session.save(s);

        tx.commit();

        System.out.println("Shipment record inserted successfully");

        Transaction tx2 = session.beginTransaction();

        Query q = session.createQuery("delete from Shipment where id=:sid");
        q.setParameter("sid",1);
        q.executeUpdate();

        tx2.commit();

        System.out.println("Shipment record deleted successfully");

        session.close();
        factory.close();
    }
}
