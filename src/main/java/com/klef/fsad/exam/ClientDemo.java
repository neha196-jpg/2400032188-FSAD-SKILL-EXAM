package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
   public static void main(String[] args) 
   {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");
      cfg.addAnnotatedClass(Restaurant.class);

      SessionFactory sf = cfg.buildSessionFactory();
      Session session = sf.openSession();

      Transaction tx = session.beginTransaction();

      // Insert Record
      Restaurant r = new Restaurant();
      r.setId(1);
      r.setName("Paradise");
      r.setDate("10-03-2026");
      r.setStatus("Open");

      session.save(r);

      System.out.println("Record Inserted Successfully");

      tx.commit();

      // Update using HQL
      Transaction tx2 = session.beginTransaction();

      String hql = "update Restaurant set name=:n, status=:s where id=:i";

      Query q = session.createQuery(hql);
      q.setParameter("n","Bawarchi");
      q.setParameter("s","Closed");
      q.setParameter("i",1);

      int result = q.executeUpdate();

      System.out.println("Records Updated = " + result);

      tx2.commit();

      session.close();
      sf.close();
   }
}