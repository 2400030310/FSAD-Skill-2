package com.klu.HibernateCRUD;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.klu.entity.Product;

import java.util.List;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // ------------------ CREATE ------------------
        Product p1 = new Product("Laptop", "HP", 60000, 5);
        Product p2 = new Product("Phone", "Samsung", 30000, 10);
        Product p3 = new Product("Tablet", "Samsung", 25000, 7);

        session.save(p1);
        session.save(p2);
        session.save(p3);

        tx.commit();
        System.out.println("✅ Products Inserted");

        // ------------------ READ ------------------
        session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("\n--- All Products ---");

        List<Product> list =
                session.createQuery("from Product", Product.class).list();

        for(Product p : list)
        {
            System.out.println(p);
        }

        session.close();

        // ------------------ UPDATE ------------------
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        Product product = session.get(Product.class, 1); // id = 1

        if(product != null)
        {
            product.setPrice(65000);
            session.update(product);
            System.out.println("\n✅ Product Updated");
        }

        tx.commit();
        session.close();

        // ------------------ DELETE ------------------
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        Product deleteProduct = session.get(Product.class, 2); // id = 2

        if(deleteProduct != null)
        {
            session.delete(deleteProduct);
            System.out.println("✅ Product Deleted");
        }

        tx.commit();
        session.close();

        System.out.println("\n🎉 CRUD Operations Completed Successfully");
    }
}