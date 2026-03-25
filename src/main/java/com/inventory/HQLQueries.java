package com.inventory;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLQueries {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

System.out.println("Sort by price ASC");
session.createQuery("from Product order by price asc", Product.class)
.list()
.forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

System.out.println("Sort by price DESC");
session.createQuery("from Product order by price desc", Product.class)
.list()
.forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

System.out.println("Sort by quantity DESC");
session.createQuery("from Product order by quantity desc", Product.class)
.list()
.forEach(p -> System.out.println(p.getName()+" "+p.getQuantity()));

Query<Product> q1 = session.createQuery("from Product", Product.class);
q1.setFirstResult(0);
q1.setMaxResults(3);
System.out.println("First 3 products");
q1.list().forEach(p -> System.out.println(p.getName()));

Query<Product> q2 = session.createQuery("from Product", Product.class);
q2.setFirstResult(3);
q2.setMaxResults(3);
System.out.println("Next 3 products");
q2.list().forEach(p -> System.out.println(p.getName()));

Long total = (Long)session.createQuery("select count(*) from Product").uniqueResult();
System.out.println("Total products: "+total);

Object[] price = (Object[])session.createQuery("select min(price),max(price) from Product").uniqueResult();
System.out.println("Min price: "+price[0]);
System.out.println("Max price: "+price[1]);

List<Object[]> group = session.createQuery(
"select description,count(*) from Product group by description").list();

for(Object[] o:group)
System.out.println(o[0]+" "+o[1]);

System.out.println("Price between 1000 and 8000");
session.createQuery("from Product where price between 1000 and 8000", Product.class)
.list()
.forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

System.out.println("Name starts with P");
session.createQuery("from Product where name like 'P%'", Product.class)
.list()
.forEach(p -> System.out.println(p.getName()));

System.out.println("Name ending with r");
session.createQuery("from Product where name like '%r'", Product.class)
.list()
.forEach(p -> System.out.println(p.getName()));

session.close();
}
}
