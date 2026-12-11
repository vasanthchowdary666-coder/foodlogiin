package com.tap.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private final Map<Integer, CartItem> items = new LinkedHashMap<>();
    private Integer restaurantId;

    public void addItem(Menu menu, int quantity) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        if (!menu.isAvailable()) {
            throw new IllegalArgumentException("This menu item is unavailable");
        }

        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        int newRestaurantId = menu.getRestaurantId();

        // Adding from a different restaurant replaces the current cart.
        if (restaurantId != null && restaurantId != newRestaurantId) {
            items.clear();
        }

        restaurantId = newRestaurantId;

        int menuId = menu.getMenuId();
        CartItem existingItem = items.get(menuId);

        if (existingItem == null) {
            items.put(menuId, new CartItem(menu, quantity));
        } else {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
        }
    }

    public void updateQuantity(int menuId, int quantity) {
        if (quantity < 1) {
            removeItem(menuId);
            return;
        }

        CartItem item = items.get(menuId);

        if (item != null) {
            item.setQuantity(quantity);
        }
    }

    public void removeItem(int menuId) {
        items.remove(menuId);

        if (items.isEmpty()) {
            restaurantId = null;
        }
    }

    public Collection<CartItem> getItems() {
        return items.values();
    }

    public int getTotalQuantity() {
        int total = 0;

        for (CartItem item : items.values()) {
            total += item.getQuantity();
        }

        return total;
    }

    public double getTotalPrice() {
        double total = 0;

        for (CartItem item : items.values()) {
            total += item.getSubtotal();
        }

        return total;
    }

    public Integer getRestaurantId() {
        return restaurantId;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
        restaurantId = null;
    }
}