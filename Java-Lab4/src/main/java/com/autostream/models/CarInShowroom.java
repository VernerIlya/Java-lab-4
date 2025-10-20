package com.autostream.models;

public class CarInShowroom {
    private String brand;
    private String model;
    private int year;
    private int price;
    private String bodyType;

    public CarInShowroom(String brand, String model, int year, int price, String bodyType) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.bodyType = bodyType;
    }

    // Getters
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public int getPrice() { return price; }
    public String getBodyType() { return bodyType; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + ") - " + price + " руб. - " + bodyType;
    }
}