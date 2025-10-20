package com.autostream.models;

public class AutoPart {
    private String name;
    private String category;
    private double price;
    private int quantity;

    public AutoPart(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return name + " (" + category + ") - " + price + " руб. [Остаток: " + quantity + "]";
    }
}