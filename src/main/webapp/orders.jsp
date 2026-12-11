<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
         import="java.util.List,java.util.Map,com.tap.model.Order,com.tap.model.OrderItem" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    Map<Integer, List<OrderItem>> itemsByOrder = (Map<Integer, List<OrderItem>>) request.getAttribute("itemsByOrder");
    String orderMessage = (String) session.getAttribute("orderSuccessMessage");
    if (orderMessage != null) session.removeAttribute("orderSuccessMessage");
%>
<%!
    private String escapeHtml(Object value) {
        if (value == null) return "";
        return String.valueOf(value).replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your orders | FoodLogiin</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/orders.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>
<body>
<jsp:include page="/includes/navbar.jsp" />
<main class="orders-page">
    <p class="eyebrow">Your FoodLogiin account</p>
    <h1>Order history</h1>
    <% if (orderMessage != null) { %><p class="notice order-notice"><%= orderMessage %></p><% } %>
    <% if (orders == null || orders.isEmpty()) { %>
        <section class="empty-state"><p>You haven’t placed an order yet.</p>
            <a class="view-menu" href="<%= request.getContextPath() %>/restaurant">Browse restaurants</a></section>
    <% } else { %>
        <% for (Order order : orders) { %>
            <article class="order-card">
                <header class="order-heading">
                    <div><h2>Order #<%= order.getOrderId() %></h2>
                        <p><%= order.getOrderDate() == null ? "Date unavailable" : order.getOrderDate() %></p></div>
                    <span class="order-status"><%= escapeHtml(order.getStatus() == null ? "Placed" : order.getStatus()) %></span>
                </header>
                <p class="order-meta">Payment: <%= escapeHtml(order.getPaymentMode() == null ? "Not specified" : order.getPaymentMode()) %></p>
                <ul class="order-items">
                    <% List<OrderItem> items = itemsByOrder.get(order.getOrderId());
                       if (items != null) for (OrderItem item : items) { %>
                        <li><span><%= escapeHtml(item.getItemName() == null ? "Menu item " + item.getMenuId() : item.getItemName()) %> × <%= item.getQuantity() %></span>
                            <strong>₹<%= String.format(java.util.Locale.US, "%.2f", item.getTotalAmount()) %></strong></li>
                    <% } %>
                </ul>
                <div class="order-total"><span>Total</span><strong>₹<%= String.format(java.util.Locale.US, "%.2f", order.getTotalAmount()) %></strong></div>
            </article>
        <% } %>
    <% } %>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>
