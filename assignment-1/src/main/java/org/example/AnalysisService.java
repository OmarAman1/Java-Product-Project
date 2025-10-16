package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class AnalysisService {
    public List<Product> getProductsByCategorySorted(String category) {
        return DataStore.products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .toList();
    }

    public double getCustomerTotal(String customerName) {
        return DataStore.ordersByCustomer.getOrDefault(customerName, List.of()).stream()
                .flatMap(o -> o.getProducts().stream())
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public List<String> getTop3Products() {
        return DataStore.orders.stream()
                .flatMap(o -> o.getProducts().stream())
                .collect(Collectors.groupingBy(Product::getName, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();
    }
}
