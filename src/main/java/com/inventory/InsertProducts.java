package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProducts {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

session.save(new Product("Laptop","Electronics",65000,10));
session.save(new Product("Mouse","Electronics",500,50));
session.save(new Product("Keyboard","Electronics",1200,20));
session.save(new Product("Monitor","Electronics",9000,15));
session.save(new Product("Printer","Electronics",7000,5));
session.save(new Product("Table","Furniture",5000,8));
session.save(new Product("Chair","Furniture",2500,12));
session.save(new Product("PenDrive","Accessories",800,40));

tx.commit();
session.close();

System.out.println("Products inserted successfully");

}
}
