<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login | FoodLogiin</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/login.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>
<body class="auth-page">
<jsp:include page="/includes/navbar.jsp" />
<main class="auth-main">
    <section class="auth-card">
        <p class="eyebrow">FoodLogiin account</p>
        <h1>Welcome back</h1>
        <p class="auth-subtitle">Log in to continue to your restaurants, cart, and orders.</p>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <p class="form-error"><%= request.getAttribute("errorMessage") %></p>
        <% } %>
        <form action="<%= request.getContextPath() %>/login" method="post">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" autocomplete="email" required>
            <label for="password">Password</label>
            <input type="password" id="password" name="password" autocomplete="current-password" required>
            <button class="form-submit" type="submit">Log in</button>
        </form>
        <p class="auth-switch">New to FoodLogiin? <a href="<%= request.getContextPath() %>/signup">Create an account</a></p>
    </section>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>
