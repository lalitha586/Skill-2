package app;

import model.Product;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class MainApp {
 public static void main(String[] args){

  SessionFactory factory=new Configuration().configure().buildSessionFactory();
  Session session=factory.openSession();
  Transaction tx=session.beginTransaction();

  Product p=new Product("Laptop","Dell",60000,5);
  session.save(p);

  tx.commit();
  session.close();
 }
}
