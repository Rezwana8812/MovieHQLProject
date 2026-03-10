package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
 public static void main(String[] args)
 {
  Configuration cfg = new Configuration();
  cfg.configure();
  cfg.addAnnotatedClass(Movie.class);

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Movie m = new Movie(1,"RRR","2022","Released");
  session.persist(m);

  tx.commit();

  session.beginTransaction();

  String hql="update Movie set name=?1,status=?2 where id=?3";

  Query q=session.createQuery(hql);
  q.setParameter(1,"Bahubali");
  q.setParameter(2,"SuperHit");
  q.setParameter(3,1);

  int result=q.executeUpdate();

  System.out.println(result+" Record Updated");

  session.getTransaction().commit();

  session.close();
  sf.close();
 }
}