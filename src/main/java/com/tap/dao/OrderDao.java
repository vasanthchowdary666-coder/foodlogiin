package com.tap.dao;

import java.sql.SQLException;
import java.util.Collection;
import java.util.List;
import com.tap.model.CartItem;
import com.tap.model.Order;

public interface OrderDao {
    int addOrder(Order order);
    int placeOrderWithItems(Order order, Collection<CartItem> items) throws SQLException;
    Order getOrder(int orderId);
    void updateOrder(Order order);
    void deleteOrder(int orderId);
    List<Order> getAllOrders();
    List<Order> getOrdersByUserId(int userId);
}
