package org.example;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        log.info("Program started");

        List<Product> extraProducts = ProductFactory.createSampleProducts();
        System.out.println("Extra products from ProductFactory:");
        extraProducts.forEach(System.out::println);

        try {
            Product found = ProductFactory.getProductById(11, extraProducts);
            System.out.println("Found product: " + found);
        } catch (ProductNotFoundException e) {
            log.error(e.getMessage());
        }

        try {
            Order okOrder = ProductFactory.createOrderSafely(2001, List.of(extraProducts.get(0)), "Lisa");
            System.out.println("Created order: " + okOrder.getOrderId() + " for " + okOrder.getCustomerName());
        } catch (EmptyOrderException e) {
            log.error(e.getMessage());
        }

        AnalysisService analysis = new AnalysisService();
        System.out.println("Products in category 'Frukt':");
        analysis.getProductsByCategorySorted("Frukt").forEach(System.out::println);

        System.out.println("\nTotal value for Anna: " + analysis.getCustomerTotal("Anna") + " kr");

        System.out.println("\nTop 3 most purchased products:");
        analysis.getTop3Products().forEach(System.out::println);

        try {
            Product product = new Product(0, "Hammer", "Tool", -2);
        } catch (IllegalArgumentException e) {
            log.error(e.getMessage());
        }
    }
}
