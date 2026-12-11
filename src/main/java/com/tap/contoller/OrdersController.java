package com.tap.contoller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.tap.daoimp.OrderDaoImpl;
import com.tap.daoimp.OrderItemDaoImpl;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/orders")
public class OrdersController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("loggedInUser");
        if (user == null) {
            if (session != null) session.setAttribute("returnTo", "/orders");
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        List<Order> orders = new OrderDaoImpl().getOrdersByUserId(user.getUserId());
        Map<Integer, List<OrderItem>> itemsByOrder = new HashMap<>();
        OrderItemDaoImpl itemDao = new OrderItemDaoImpl();
        for (Order order : orders) {
            itemsByOrder.put(order.getOrderId(), itemDao.getOrderItemsByOrderId(order.getOrderId()));
        }
        req.setAttribute("orders", orders);
        req.setAttribute("itemsByOrder", itemsByOrder);
        req.getRequestDispatcher("/orders.jsp").forward(req, resp);
    }
}
