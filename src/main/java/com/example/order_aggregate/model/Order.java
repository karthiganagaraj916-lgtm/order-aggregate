package com.example.order_aggregate.model;

import java.util.List;

public class Order {

    private int orderId;
    private String customerName;
    private List<OrderItem> items;
    private Address address;

    public Order() {
    }

    public Order(int orderId, String customerName,
                 List<OrderItem> items,
                 Address address) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.items = items;
        this.address = address;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}