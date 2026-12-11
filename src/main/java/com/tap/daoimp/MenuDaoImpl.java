package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDao;
import com.tap.model.Menu;
import com.tap.util.Dbconnection;

public class MenuDaoImpl implements MenuDao {

    private static final String INSERT_QUERY =
            "INSERT INTO menu (restaurantId, itemName, description, price, isAvailable, imagePath) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SELECT_QUERY =
            "SELECT * FROM menu WHERE menuId = ?";

    private static final String UPDATE_QUERY =
            "UPDATE menu SET restaurantId = ?, itemName = ?, description = ?, price = ?, isAvailable = ?, imagePath = ? WHERE menuId = ?";

    private static final String DELETE_QUERY =
            "DELETE FROM menu WHERE menuId = ?";

    private static final String SELECT_ALL_QUERY =
            "SELECT * FROM menu";

    private static final String SELECT_BY_RESTAURANT_QUERY =
            "SELECT * FROM menu WHERE restaurantId = ?";


    // Add Menu
    @Override
    public void addMenu(Menu menu) {

        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());

            pstmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Get Menu By ID
    @Override
    public Menu getMenu(int menuId) {

        Menu menu = null;

        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return null;
            try (PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, menuId);

            try (ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {

                menu = new Menu();

                menu.setMenuId(rs.getInt("menuId"));
                menu.setRestaurantId(rs.getInt("restaurantId"));
                menu.setItemName(rs.getString("itemName"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setAvailable(rs.getBoolean("isAvailable"));
                menu.setImagePath(rs.getString("imagePath"));
            }
            }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menu;
    }


    // Update Menu
    @Override
    public void updateMenu(Menu menu) {

        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());
            pstmt.setInt(7, menu.getMenuId());

            pstmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Delete Menu
    @Override
    public void deleteMenu(int menuId) {

        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, menuId);

            pstmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Get All Menus
    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menus = new ArrayList<>();

        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return menus;
            try (PreparedStatement pstmt = con.prepareStatement(SELECT_ALL_QUERY);
                 ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menuId"));
                menu.setRestaurantId(rs.getInt("restaurantId"));
                menu.setItemName(rs.getString("itemName"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setAvailable(rs.getBoolean("isAvailable"));
                menu.setImagePath(rs.getString("imagePath"));

                menus.add(menu);
            }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menus;
    }


    // Get Menus By Restaurant ID
    @Override
    public List<Menu> getMenusByRestaurantId(int restaurantId) {

        List<Menu> menus = new ArrayList<>();

        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return menus;
            try (PreparedStatement pstmt = con.prepareStatement(SELECT_BY_RESTAURANT_QUERY)) {

            pstmt.setInt(1, restaurantId);

            try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menuId"));
                menu.setRestaurantId(rs.getInt("restaurantId"));
                menu.setItemName(rs.getString("itemName"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setAvailable(rs.getBoolean("isAvailable"));
                menu.setImagePath(rs.getString("imagePath"));

                menus.add(menu);
            }
            }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menus;
    }

}