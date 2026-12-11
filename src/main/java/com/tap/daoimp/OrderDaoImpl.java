package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.tap.dao.OrderDao;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.util.Dbconnection;

public class OrderDaoImpl implements OrderDao {
    private static final String INSERT_QUERY =
            "INSERT INTO orders (userId, restaurantId, orderDate, totalAmount, status, paymentMode) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String INSERT_ITEM_QUERY =
            "INSERT INTO orderitem (orderId, menuId, quantity, totalAmount) VALUES (?, ?, ?, ?)";
    private static final String SELECT_QUERY = "SELECT * FROM orders WHERE orderId = ?";
    private static final String UPDATE_QUERY =
            "UPDATE orders SET userId = ?, restaurantId = ?, orderDate = ?, totalAmount = ?, status = ?, paymentMode = ? WHERE orderId = ?";
    private static final String DELETE_QUERY = "DELETE FROM orders WHERE orderId = ?";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM orders ORDER BY orderDate DESC";
    private static final String SELECT_BY_USER_QUERY =
            "SELECT * FROM orders WHERE userId = ? ORDER BY orderDate DESC";

    @Override
    public int addOrder(Order order) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return 0;
            try (PreparedStatement ps = con.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)) {
                bindOrder(ps, order);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) return keys.getInt(1);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public int placeOrderWithItems(Order order, Collection<CartItem> items) throws SQLException {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) throw new SQLException("Database connection is unavailable.");
            con.setAutoCommit(false);
            try {
                int orderId;
                try (PreparedStatement ps = con.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)) {
                    bindOrder(ps, order);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("The database did not return an order ID.");
                        orderId = keys.getInt(1);
                    }
                }
                try (PreparedStatement ps = con.prepareStatement(INSERT_ITEM_QUERY)) {
                    for (CartItem item : items) {
                        ps.setInt(1, orderId);
                        ps.setInt(2, item.getMenuId());
                        ps.setInt(3, item.getQuantity());
                        ps.setDouble(4, item.getSubtotal());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
                con.commit();
                return orderId;
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                if (e instanceof SQLException) throw (SQLException) e;
                throw e;
            }
        }
    }

    private void bindOrder(PreparedStatement ps, Order order) throws SQLException {
        ps.setInt(1, order.getUserId());
        ps.setInt(2, order.getRestaurantId());
        ps.setTimestamp(3, order.getOrderDate());
        ps.setDouble(4, order.getTotalAmount());
        ps.setString(5, order.getStatus());
        ps.setString(6, order.getPaymentMode());
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("orderId"));
        order.setUserId(rs.getInt("userId"));
        order.setRestaurantId(rs.getInt("restaurantId"));
        order.setOrderDate(rs.getTimestamp("orderDate"));
        order.setTotalAmount(rs.getDouble("totalAmount"));
        order.setStatus(rs.getString("status"));
        order.setPaymentMode(rs.getString("paymentMode"));
        return order;
    }

    @Override
    public Order getOrder(int orderId) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return null;
            try (PreparedStatement ps = con.prepareStatement(SELECT_QUERY)) {
                ps.setInt(1, orderId);
                try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapOrder(rs) : null; }
            }
        } catch (SQLException e) { e.printStackTrace(); return null; }
    }

    @Override
    public void updateOrder(Order order) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(UPDATE_QUERY)) {
                bindOrder(ps, order);
                ps.setInt(7, order.getOrderId());
                ps.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteOrder(int orderId) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {
                ps.setInt(1, orderId);
                ps.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Order> getAllOrders() { return selectOrders(SELECT_ALL_QUERY, null); }

    @Override
    public List<Order> getOrdersByUserId(int userId) { return selectOrders(SELECT_BY_USER_QUERY, userId); }

    private List<Order> selectOrders(String sql, Integer userId) {
        List<Order> orders = new ArrayList<>();
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return orders;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                if (userId != null) ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) { while (rs.next()) orders.add(mapOrder(rs)); }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return orders;
    }
}
