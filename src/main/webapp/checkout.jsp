<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
         import="java.util.Locale,com.tap.model.Cart,com.tap.model.CartItem" %>
<%!
    private String escapeHtml(Object value) {
        if (value == null) return "";
        return String.valueOf(value).replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    Cart cart = (Cart) request.getAttribute("cart");
    if (cart == null || cart.isEmpty()) {
        response.sendRedirect(request.getContextPath() + "/cart");
        return;
    }
    String contextPath = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout | FoodLogiin</title>
    <link rel="stylesheet" href="<%= contextPath %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= contextPath %>/assets/css/checkout.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>
<body>
<jsp:include page="/includes/navbar.jsp" />
<main class="checkout-page">
    <p class="eyebrow">Almost there</p>
    <h1>Review your order</h1>
    <% if (request.getAttribute("errorMessage") != null) { %>
        <p class="form-error"><%= request.getAttribute("errorMessage") %></p>
    <% } %>
    <section class="panel">
        <% for (CartItem item : cart.getItems()) { %>
            <article class="checkout-item">
                <div><strong><%= escapeHtml(item.getItemName()) %></strong>
                    <p>₹<%= String.format(Locale.US, "%.2f", item.getPrice()) %> × <%= item.getQuantity() %></p></div>
                <strong>₹<%= String.format(Locale.US, "%.2f", item.getSubtotal()) %></strong>
            </article>
        <% } %>
        <div class="checkout-total"><span>Total</span><strong>₹<%= String.format(Locale.US, "%.2f", cart.getTotalPrice()) %></strong></div>
        <form class="confirm-order" method="post" action="<%= contextPath %>/checkout">
            <label for="paymentMode">Payment method</label>
            <select id="paymentMode" name="paymentMode" required>
                <option value="Cash on Delivery">Cash on Delivery</option>
            </select>
            <p class="payment-note">Online payment is not enabled yet.</p>
            <button class="checkout-button" type="submit">Confirm order</button>
        </form>
        <a class="back-link" href="<%= contextPath %>/cart">Back to cart</a>
    </section>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>
