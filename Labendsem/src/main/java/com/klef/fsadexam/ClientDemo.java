package com.klef.fsadexam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Department d = new Department();
        d.setName("CSE");
        d.setDescription("Computer Science Department");
        d.setDate(new Date());
        d.setStatus("Active");

        session.save(d);

        tx.commit();

        System.out.println("Department Inserted Successfully");

        // Delete Record
        Transaction tx2 = session.beginTransaction();

        Department dep = session.get(Department.class, d.getId());

        if(dep != null)
        {
            session.delete(dep);
            System.out.println("Department Deleted Successfully");
        }

        tx2.commit();

        session.close();
        sf.close();
    }
}