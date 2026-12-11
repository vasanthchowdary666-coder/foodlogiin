<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         import="java.util.Locale,com.tap.model.Cart,com.tap.model.CartItem" %>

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
    Cart cart = (Cart) session.getAttribute("cart");
    String contextPath = request.getContextPath();
    int cartCount = cart == null ? 0 : cart.getTotalQuantity();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your Cart | FoodLogiin</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/cart.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>

<body>
<jsp:include page="/includes/navbar.jsp" />

<main>
    <p class="eyebrow">FoodLogiin</p>
    <h1>Your Cart (<%= cartCount %> items)</h1>

    <section class="cart-box">
        <% if (cart == null || cart.isEmpty()) { %>
            <div class="empty">
                <p>Your cart is empty.</p>
                <a class="browse-link" href="<%= contextPath %>/restaurant">
                    Browse restaurants
                </a>
            </div>
        <% } else { %>
            <div class="cart-header">
                <span>Item</span>
                <span>Price</span>
                <span>Quantity</span>
                <span>Subtotal</span>
            </div>

            <% for (CartItem item : cart.getItems()) { %>
                <article class="cart-row">
                    <div class="item-name">
                        <%= escapeHtml(item.getItemName()) %>
                    </div>

                    <div class="item-price">
                        ₹<%= String.format(Locale.US, "%.2f", item.getPrice()) %>
                    </div>

                    <div class="quantity-control">
                        <form class="quantity-form"
                              method="post"
                              action="<%= contextPath %>/cart">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden"
                                   name="menuId"
                                   value="<%= item.getMenuId() %>">
                            <input type="hidden"
                                   name="quantity"
                                   value="<%= item.getQuantity() - 1 %>">

                            <button class="quantity-button"
                                    type="submit"
                                    aria-label="Decrease quantity of <%= escapeHtml(item.getItemName()) %>">
                                &minus;
                            </button>
                        </form>

                        <span class="quantity-value"><%= item.getQuantity() %></span>

                        <form class="quantity-form"
                              method="post"
                              action="<%= contextPath %>/cart">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden"
                                   name="menuId"
                                   value="<%= item.getMenuId() %>">
                            <input type="hidden"
                                   name="quantity"
                                   value="<%= item.getQuantity() + 1 %>">

                            <button class="quantity-button"
                                    type="submit"
                                    aria-label="Increase quantity of <%= escapeHtml(item.getItemName()) %>"
                                    <%= item.getQuantity() >= 20 ? "disabled" : "" %>>
                                +
                            </button>
                        </form>
                    </div>

                    <div class="subtotal">
                        Subtotal:
                        <strong>
                            ₹<%= String.format(Locale.US, "%.2f", item.getSubtotal()) %>
                        </strong>
                    </div>
                </article>
            <% } %>

            <div class="cart-summary">
                <a class="continue-link" href="<%= contextPath %>/restaurant">
                    &larr; Continue browsing
                </a>

                <div class="total">
                    Cart total
                    <strong>
                        ₹<%= String.format(Locale.US, "%.2f", cart.getTotalPrice()) %>
                    </strong>
                </div>
            </div>

            <div class="checkout-row">
                <form method="get" action="<%= contextPath %>/checkout">
                    <button class="checkout-button" type="submit">
                        Proceed to Checkout
                    </button>
                </form>
            </div>
        <% } %>
    </section>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>