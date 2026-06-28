package com.example.mybookcatalog;

import java.util.List;

public class Order {
    public enum Status {
        PENDING, SHIPPED, DELIVERED, CANCELLED
    }

    private String orderId;
    private String userId;
    private List<OrderItem> items;
    private String shippingAddress;
    private Status status;
    private double totalAmount;

    public Order(String orderId, String userId, List<OrderItem> items, String shippingAddress, Status status, double totalAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.items = items;
        this.shippingAddress = shippingAddress;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public String getOrderId() { return orderId; }
    public String getUserId() { return userId; }
    public List<OrderItem> getItems() { return items; }
    public String getShippingAddress() { return shippingAddress; }
    public Status getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }

    public void setStatus(Status status) { this.status = status; }
}