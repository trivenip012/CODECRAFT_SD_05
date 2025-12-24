package com.codecraft.webscraper.model;

public class Product {
    private String name;
    private String price;
    private String rating;

    public Product(String name, String price, String rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getRating() { return rating; }

    @Override
    public String toString() {
        return name + " | " + price + " | " + rating;
    }
}