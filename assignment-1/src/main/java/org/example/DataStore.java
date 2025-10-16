package org.example;
import java.util.List;

import java.util.*;

public class DataStore {
    public static final List<Product> products = new ArrayList<>();
    public static final List<Order> orders = new ArrayList<>();
    public static final Map<String, List<Order>> ordersByCustomer = new HashMap<>();

    static {
        products.add(new Product(1, "Apple", "Fruit", 5.0));
        products.add(new Product(2, "Banana", "Fruit", 4.0));
        products.add(new Product(3, "Coffee", "Beverage", 39.0));
        products.add(new Product(4, "Milk", "Beverage", 15.0));
        products.add(new Product(5, "Chocolate", "Snack", 25.0));

        Order o1 = new Order(1001, List.of(products.get(0), products.get(2)), "Anna");
        Order o2 = new Order(1002, List.of(products.get(1), products.get(1), products.get(3)), "Erik");
        Order o3 = new Order(1003, List.of(products.get(4), products.get(0), products.get(0)), "Anna");

        addOrder(o1);
        addOrder(o2);
        addOrder(o3);
    }

    public static void addOrder(Order order) {
        orders.add(order);
        ordersByCustomer.computeIfAbsent(order.getCustomerName(), k -> new ArrayList<>()).add(order);
    }
}


