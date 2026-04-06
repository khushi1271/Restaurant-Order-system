package com.restaurant.utils;

import com.restaurant.model.MenuItem;
import com.restaurant.model.OrderItem;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<OrderItem> cartItems;

    private CartManager() {
        this.cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public List<OrderItem> getCartItems() {
        return cartItems;
    }

    public void addItem(MenuItem menuItem) {
        for (OrderItem orderItem : cartItems) {
            if (orderItem.getItemId() == menuItem.getId()) {
                orderItem.setQuantity(orderItem.getQuantity() + 1);
                return;
            }
        }
        OrderItem newItem = new OrderItem(0, 0, menuItem.getId(), 1);
        newItem.setMenuItem(menuItem);
        cartItems.add(newItem);
    }

    public void removeItem(OrderItem item) {
        cartItems.remove(item);
    }

    public void updateQuantity(OrderItem item, int delta) {
        int newQuantity = item.getQuantity() + delta;
        if (newQuantity <= 0) {
            cartItems.remove(item);
        } else {
            item.setQuantity(newQuantity);
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (OrderItem item : cartItems) {
            if (item.getMenuItem() != null) {
                total += item.getMenuItem().getPrice() * item.getQuantity();
            }
        }
        return total;
    }

    public void clearCart() {
        cartItems.clear();
    }
}
