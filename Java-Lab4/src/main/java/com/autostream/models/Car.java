package com.autostream.models;

import java.time.LocalDate;

public class Car {
    private String brand;
    private String model;
    private int year;
    private String engine;
    private int engineScore;
    private int chassisScore;

    public Car(String brand, String model, int year, String engine, int engineScore, int chassisScore) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.engine = engine;
        this.engineScore = engineScore;
        this.chassisScore = chassisScore;
    }

    // Getters
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getEngine() { return engine; }
    public int getEngineScore() { return engineScore; }
    public int getChassisScore() { return chassisScore; }

    public int getAge() { return LocalDate.now().getYear() - year; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + ") - " + engine + " [Дв:" + engineScore + "/Ход:" + chassisScore + "]";
    }
}