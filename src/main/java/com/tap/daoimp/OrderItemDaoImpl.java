package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDao;
import com.tap.model.OrderItem;
import com.tap.util.Dbconnection;

public class OrderItemDaoImpl implements OrderItemDao {
    private static final String INSERT = "INSERT INTO orderitem (orderId, menuId, quantity, totalAmount) VALUES (?, ?, ?, ?)";
    private static final String SELECT = "SELECT * FROM orderitem WHERE orderItemId = ?";
    private static final String UPDATE = "UPDATE orderitem SET orderId = ?, menuId = ?, quantity = ?, totalAmount = ? WHERE orderItemId = ?";
    private static final String DELETE = "DELETE FROM orderitem WHERE orderItemId = ?";
    private static final String ALL = "SELECT * FROM orderitem";
    private static final String BY_ORDER = "SELECT oi.*, m.itemName FROM orderitem oi LEFT JOIN menu m ON m.menuId = oi.menuId WHERE oi.orderId = ? ORDER BY oi.orderItemId";

    @Override
    public void addOrderItem(OrderItem item) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(INSERT)) {
                ps.setInt(1, item.getOrderId()); ps.setInt(2, item.getMenuId());
                ps.setInt(3, item.getQuantity()); ps.setDouble(4, item.getTotalAmount());
                ps.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public OrderItem getOrderItem(int id) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return null;
            try (PreparedStatement ps = con.prepareStatement(SELECT)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
            }
        } catch (SQLException e) { e.printStackTrace(); return null; }
    }

    @Override
    public void updateOrderItem(OrderItem item) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(UPDATE)) {
                ps.setInt(1, item.getOrderId()); ps.setInt(2, item.getMenuId());
                ps.setInt(3, item.getQuantity()); ps.setDouble(4, item.getTotalAmount());
                ps.setInt(5, item.getOrderItemId()); ps.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteOrderItem(int id) {
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(DELETE)) {
                ps.setInt(1, id); ps.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<OrderItem> getAllOrderItems() { return select(ALL, null, false); }

    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) { return select(BY_ORDER, orderId, true); }

    private List<OrderItem> select(String sql, Integer id, boolean includeName) {
        List<OrderItem> items = new ArrayList<>();
        try (Connection con = Dbconnection.getConnection()) {
            if (con == null) return items;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                if (id != null) ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        OrderItem item = map(rs);
                        if (includeName) item.setItemName(rs.getString("itemName"));
                        items.add(item);
                    }
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return items;
    }

    private OrderItem map(ResultSet rs) throws SQLException {
        OrderItem item = new OrderItem();
        item.setOrderItemId(rs.getInt("orderItemId"));
        item.setOrderId(rs.getInt("orderId"));
        item.setMenuId(rs.getInt("menuId"));
        item.setQuantity(rs.getInt("quantity"));
        item.setTotalAmount(rs.getDouble("totalAmount"));
        return item;
    }
}
