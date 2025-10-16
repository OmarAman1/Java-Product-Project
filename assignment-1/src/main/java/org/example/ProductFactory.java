package org.example;

import java.util.ArrayList;
import java.util.List;

public class ProductFactory {

    public static List<Product> createSampleProducts() {
        List<Product> products = new ArrayList<>();
        addSafely(products, 10, "Orange", "Fruit", 6.0);
        addSafely(products, 11, "Screwdriver", "Tool", 79.0);
        addSafely(products, 12, "Mineral Water", "Beverage", 12.0);
        addSafely(products, 13, "Magic Stone", "Other", -100.0);
        return products;
    }

    private static void addSafely(List<Product> target, int id, String name, String category, double price) {
        try {
            Product p = new Product(id, name, category, price);
            target.add(p);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to create product (" + name + "): " + e.getMessage());
        }
    }

    public static Product getProductById(int id, List<Product> source) throws ProductNotFoundException {
        return source.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product with id " + id + " not found"));
    }

    public static Order createOrderSafely(int orderId, List<Product> products, String customerName)
            throws EmptyOrderException {
        if (products == null || products.isEmpty()) {
            throw new EmptyOrderException("Order must contain at least one product");
        }
        return new Order(orderId, products, customerName);
    }
}
