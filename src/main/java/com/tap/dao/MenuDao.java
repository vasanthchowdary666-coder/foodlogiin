package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDao {

    // Insert Menu
    void addMenu(Menu menu);

    // Fetch Menu by ID
    Menu getMenu(int menuId);

    // Update Menu
    void updateMenu(Menu menu);

    // Delete Menu
    void deleteMenu(int menuId);

    // Fetch All Menus
    List<Menu> getAllMenus();

    // Fetch Menus Based on Restaurant ID
    List<Menu> getMenusByRestaurantId(int restaurantId);

}