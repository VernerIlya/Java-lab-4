package com.autostream.models;

import java.util.List;

public class ServiceClient {
    private String name;
    private String contact;
    private List<ServiceOrder> orders;

    public ServiceClient(String name, String contact, List<ServiceOrder> orders) {
        this.name = name;
        this.contact = contact;
        this.orders = orders;
    }

    // Getters
    public String getName() { return name; }
    public String getContact() { return contact; }
    public List<ServiceOrder> getOrders() { return orders; }

    @Override
    public String toString() {
        return name + " - " + contact + " [Заказов: " + orders.size() + "]";
    }
}