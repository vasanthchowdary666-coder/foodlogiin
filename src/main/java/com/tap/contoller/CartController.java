package com.tap.contoller;

import com.tap.daoimp.MenuDaoImpl;
import com.tap.model.Cart;
import com.tap.model.Menu;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartController extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        request.setAttribute("cart", cart);
        request.getRequestDispatcher("/cart.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        String contextPath = request.getContextPath();
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addItemToCart(request, response, contextPath);
            return;
        }

        if ("update".equals(action)) {
            updateCartItem(request, response, contextPath);
            return;
        }

        response.sendRedirect(contextPath + "/cart");
    }

    private void addItemToCart(
            HttpServletRequest request,
            HttpServletResponse response,
            String contextPath
    ) throws IOException {

        try {
            int menuId = Integer.parseInt(request.getParameter("menuId"));
            Menu menu = new MenuDaoImpl().getMenu(menuId);

            if (menu == null || !menu.isAvailable()) {
                response.sendRedirect(contextPath + "/restaurant");
                return;
            }

            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");

            if (cart == null) {
                cart = new Cart();
            }

            int quantity = 1;
            String requestedQuantity = request.getParameter("quantity");
            if (requestedQuantity != null) {
                quantity = Integer.parseInt(requestedQuantity);
            }
            if (quantity < 1 || quantity > 20) {
                response.sendRedirect(contextPath + "/menu?restaurantId="
                        + menu.getRestaurantId());
                return;
            }

            cart.addItem(menu, quantity);
            session.setAttribute("cart", cart);

            response.sendRedirect(
                    contextPath + "/menu?restaurantId="
                    + menu.getRestaurantId() + "&added=1"
            );

        } catch (NumberFormatException e) {
            response.sendRedirect(contextPath + "/restaurant");
        }
    }

    private void updateCartItem(
            HttpServletRequest request,
            HttpServletResponse response,
            String contextPath
    ) throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(contextPath + "/cart");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(contextPath + "/cart");
            return;
        }

        try {
            int menuId = Integer.parseInt(request.getParameter("menuId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            if (menuId <= 0 || quantity < 0 || quantity > 20) {
                response.sendRedirect(contextPath + "/cart");
                return;
            }

            cart.updateQuantity(menuId, quantity);
            session.setAttribute("cart", cart);

        } catch (NumberFormatException e) {
            response.sendRedirect(contextPath + "/cart");
            return;
        }

        response.sendRedirect(contextPath + "/cart");
    }
}