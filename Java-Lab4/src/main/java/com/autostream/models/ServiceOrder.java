package com.autostream.models;

import java.time.LocalDate;

public class ServiceOrder {
    private LocalDate date;
    private String serviceType;
    private double cost;
    private int quantity;

    public ServiceOrder(LocalDate date, String serviceType, double cost, int quantity) {
        this.date = date;
        this.serviceType = serviceType;
        this.cost = cost;
        this.quantity = quantity;
    }

    // Getters
    public LocalDate getDate() { return date; }
    public String getServiceType() { return serviceType; }
    public double getCost() { return cost; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return serviceType + " - " + date + " - " + cost + " руб. x" + quantity;
    }
}