package com.tap.contoller;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.tap.daoimp.OrderDaoImpl;
import com.tap.model.Cart;
import com.tap.model.Order;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Cart cart = session == null ? null : (Cart) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }
        if (session.getAttribute("loggedInUser") == null) {
            session.setAttribute("returnTo", "/checkout");
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.setAttribute("cart", cart);
        request.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !(session.getAttribute("loggedInUser") instanceof User)) {
            if (session != null) session.setAttribute("returnTo", "/checkout");
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.isEmpty() || cart.getRestaurantId() == null) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }
        String paymentMode = request.getParameter("paymentMode");
        if (!"Cash on Delivery".equals(paymentMode)) {
            request.setAttribute("cart", cart);
            request.setAttribute("errorMessage", "Please select a supported payment method.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");
        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setRestaurantId(cart.getRestaurantId());
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        order.setTotalAmount(cart.getTotalPrice());
        order.setStatus("Placed");
        order.setPaymentMode(paymentMode);

        try {
            int orderId = new OrderDaoImpl().placeOrderWithItems(order, cart.getItems());
            session.setAttribute("orderSuccessMessage", "Order #" + orderId + " was placed successfully.");
            cart.clear();
            response.sendRedirect(request.getContextPath() + "/orders");
        } catch (SQLException e) {
            getServletContext().log("Could not save FoodLogiin order", e);
            request.setAttribute("cart", cart);
            request.setAttribute("errorMessage", "We could not place your order. Please try again.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
        }
    }
}
