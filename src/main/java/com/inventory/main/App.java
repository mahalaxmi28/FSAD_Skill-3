package com.inventory.main;
import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();

        // Existing data
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);

       // dao.saveProduct(p1);
        //dao.saveProduct(p2);

        // 👉 ADD MORE RECORDS HERE 👇
        dao.saveProduct(new Product("Keyboard", "Mechanical", 3000, 20));
        dao.saveProduct(new Product("Monitor", "LED Monitor", 12000, 15));
        dao.saveProduct(new Product("Headphones", "Bluetooth", 2500, 30));
        dao.saveProduct(new Product("Tablet", "Android Tablet", 15000, 5));
        dao.saveProduct(new Product("Printer", "Laser Printer", 8000, 7));

        // Existing operations
        dao.updateProduct(1, 72000, 8);
        //dao.deleteProduct(2);
        dao.sortPriceAsc();

    }
}