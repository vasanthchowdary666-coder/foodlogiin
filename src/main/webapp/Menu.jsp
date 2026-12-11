<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         import="java.util.List,java.util.Locale,com.tap.model.Menu,com.tap.model.Cart" %>

<%!
    private String escapeHtml(Object value) {
        if (value == null) return "";

        return String.valueOf(value)
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    List<Menu> menuList = (List<Menu>) request.getAttribute("allmenus");
    Cart cart = (Cart) session.getAttribute("cart");
    int cartCount = cart == null ? 0 : cart.getTotalQuantity();
    boolean itemAdded = "1".equals(request.getParameter("added"));
    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Restaurant Menu | FoodLogiin</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/menu.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>

<body>
<jsp:include page="/includes/navbar.jsp" />

<main class="page">
    <header class="header-top">
        <div>
            <p class="eyebrow">FoodLogiin</p>
            <h1>Restaurant Menu</h1>
            <p class="subtitle">Choose from the items available at this restaurant.</p>
            <a class="back-link" href="<%= contextPath %>/restaurant">
                &larr; Back to restaurants
            </a>
        </div>

        <a class="cart-link" href="<%= contextPath %>/cart">
            View Cart (<%= cartCount %>)
        </a>
    </header>

    <% if (itemAdded) { %>
        <div class="notice">Item added to your cart.</div>
    <% } %>

    <% if (menuList == null || menuList.isEmpty()) { %>
        <div class="empty-state">
            No menu items are available for this restaurant right now.
        </div>
    <% } else { %>
        <p class="menu-count">Showing <%= menuList.size() %> menu items</p>

        <section class="menu-grid">
            <% for (Menu menu : menuList) { %>
                <article class="menu-card">
                    <div class="image-frame">
                        <% if (menu.getImagePath() != null
                                && !menu.getImagePath().trim().isEmpty()) { %>
                            <img class="menu-image"
                                 src="<%= escapeHtml(menu.getImagePath()) %>"
                                 alt="<%= escapeHtml(menu.getItemName()) %>"
                                 loading="lazy">
                            <div class="image-missing" hidden>Image unavailable</div>
                        <% } else { %>
                            <div class="image-missing">Image unavailable</div>
                        <% } %>
                    </div>

                    <div class="card-content">
                        <div class="item-heading">
                            <h2><%= escapeHtml(menu.getItemName()) %></h2>
                            <span class="price">
                                ₹<%= String.format(Locale.US, "%.2f", menu.getPrice()) %>
                            </span>
                        </div>

                        <p class="description">
                            <%= escapeHtml(menu.getDescription()) %>
                        </p>

                        <% if (menu.isAvailable()) { %>
                            <span class="availability available">Available</span>
                        <% } else { %>
                            <span class="availability unavailable">Unavailable</span>
                        <% } %>

                        <form method="post" action="<%= contextPath %>/cart">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden"
                                   name="menuId"
                                   value="<%= menu.getMenuId() %>">

                            <div class="menu-quantity" aria-label="Choose quantity">
                                <button type="button" class="quantity-button"
                                        data-quantity-change="-1" aria-label="Decrease quantity">−</button>
                                <input class="menu-quantity-value" type="number" name="quantity"
                                       value="1" min="1" max="20" readonly aria-label="Quantity">
                                <button type="button" class="quantity-button"
                                        data-quantity-change="1" aria-label="Increase quantity">+</button>
                            </div>
                            <button class="add-to-cart" type="submit"
                                    <%= menu.isAvailable() ? "" : "disabled" %>>Add to Cart</button>
                        </form>
                    </div>
                </article>
            <% } %>
        </section>
    <% } %>
</main>
<jsp:include page="/includes/footer.jsp" />
<script src="<%= contextPath %>/assets/js/menu.js" defer></script>
</body>
</html>