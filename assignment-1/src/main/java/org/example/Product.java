package org.example;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;

    public Product(int id, String name, String category, double price) {

           this.id = id;
           this.name = name;

           this.category = category;
           if(price <= 0){
               throw new IllegalArgumentException("Price can not be less then 0");
           }
           this.price = price;

    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    public String toString() { return name + " (" + category + ") - " + price + " kr"; }
}

