package com.autostream.models;

import java.time.LocalDate;
import java.util.List;

public class AutoPartOrder {
    private String clientName;
    private LocalDate orderDate;
    private List<AutoPart> parts;

    public AutoPartOrder(String clientName, LocalDate orderDate, List<AutoPart> parts) {
        this.clientName = clientName;
        this.orderDate = orderDate;
        this.parts = parts;
    }

    // Getters
    public String getClientName() { return clientName; }
    public LocalDate getOrderDate() { return orderDate; }
    public List<AutoPart> getParts() { return parts; }

    public double getTotalCost() {
        return parts.stream()
                .mapToDouble(part -> part.getPrice() * part.getQuantity())
                .sum();
    }

    @Override
    public String toString() {
        return clientName + " - " + orderDate + " - " + getTotalCost() + " руб.";
    }
}