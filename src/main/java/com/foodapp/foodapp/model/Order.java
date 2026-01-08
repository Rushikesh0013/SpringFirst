package com.foodapp.foodapp.model;

public class Order {
    private int OrderId;
    private  String foodItem;

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public int getOrderId() {
        return OrderId;
    }

    public void setOrderId(int orderId) {
        OrderId = orderId;
    }

    public Order(int orderId, String foodItem) {
        OrderId = orderId;
        this.foodItem = foodItem;
    }
}
