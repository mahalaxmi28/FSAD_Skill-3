package com.inventory.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import java.util.List;

public class ProductDAO {

    // SAVE
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(product);
        tx.commit();
        session.close();
    }

    // GET
    public Product getProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, id);
        session.close();
        return product;
    }

    // UPDATE
    public void updateProduct(int id, double price, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);
        if (product != null) {
            product.setPrice(price);
            product.setQuantity(quantity);
            session.update(product);
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);
        if (product != null) {
            session.delete(product);
        }

        tx.commit();
        session.close();
    }

    // 🔹 SORT ASC
    public void sortPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product order by price asc", Product.class).list();

        System.out.println("\n--- Price ASC ---");
        for (Product p : list) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        session.close();
    }

    // 🔹 SORT DESC
    public void sortPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product order by price desc", Product.class).list();

        System.out.println("\n--- Price DESC ---");
        for (Product p : list) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        session.close();
    }

    // 🔹 SORT BY QUANTITY
    public void sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product order by quantity desc", Product.class).list();

        System.out.println("\n--- Quantity DESC ---");
        for (Product p : list) {
            System.out.println(p.getName() + " " + p.getQuantity());
        }

        session.close();
    }

    // 🔹 PAGINATION (FIRST 3)
    public void firstThreeProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("from Product", Product.class)
                .setFirstResult(0)
                .setMaxResults(3)
                .list();

        System.out.println("\n--- First 3 Products ---");
        for (Product p : list) {
            System.out.println(p.getName());
        }

        session.close();
    }

    // 🔹 PAGINATION (NEXT 3)
    public void nextThreeProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("from Product", Product.class)
                .setFirstResult(3)
                .setMaxResults(3)
                .list();

        System.out.println("\n--- Next 3 Products ---");
        for (Product p : list) {
            System.out.println(p.getName());
        }

        session.close();
    }

    // 🔹 COUNT
    public void countProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Long count = session.createQuery("select count(*) from Product", Long.class)
                .uniqueResult();

        System.out.println("\nTotal Products: " + count);

        session.close();
    }

    // 🔹 MIN & MAX
    public void minMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Double min = session.createQuery("select min(price) from Product", Double.class)
                .uniqueResult();

        Double max = session.createQuery("select max(price) from Product", Double.class)
                .uniqueResult();

        System.out.println("\nMin Price: " + min);
        System.out.println("Max Price: " + max);

        session.close();
    }

    // 🔹 WHERE (PRICE RANGE)
    public void filterByPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product where price between 2000 and 10000", Product.class).list();

        System.out.println("\n--- Price Between 2000 and 10000 ---");
        for (Product p : list) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        session.close();
    }

    // 🔹 LIKE
    public void nameStartsWithL() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product where name like 'L%'", Product.class).list();

        System.out.println("\n--- Names Starting with L ---");
        for (Product p : list) {
            System.out.println(p.getName());
        }

        session.close();
    }
}