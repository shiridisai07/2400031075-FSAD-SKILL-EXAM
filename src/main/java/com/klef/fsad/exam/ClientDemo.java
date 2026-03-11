
package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment(1,"Laptop Delivery","2026-03-11","Shipped");
        session.persist(s);

        String hql = "delete from Shipment where id = :sid";
        Query q = session.createQuery(hql);
        q.setParameter("sid",1);
        q.executeUpdate();

        tx.commit();
        session.close();
        factory.close();
    }
}
