package com.tap.model;

public class CartItem {
    private final int menuId;
    private final String itemName;
    private final double price;
    private int quantity;

    public CartItem(Menu menu, int quantity) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        this.menuId = menu.getMenuId();
        this.itemName = menu.getItemName();
        this.price = menu.getPrice();
        this.quantity = quantity;
    }

    public int getMenuId() {
        return menuId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }
}