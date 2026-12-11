<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign up | FoodLogiin</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/signup.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>
<body class="auth-page">
<jsp:include page="/includes/navbar.jsp" />
<main class="auth-main">
    <section class="auth-card">
        <p class="eyebrow">Join FoodLogiin</p>
        <h1>Create your account</h1>
        <p class="auth-subtitle">Sign up to save your orders and check out easily.</p>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <p class="form-error"><%= request.getAttribute("errorMessage") %></p>
        <% } %>
        <form action="<%= request.getContextPath() %>/signup" method="post">
            <label for="username">Name</label>
            <input type="text" id="username" name="username" maxlength="100" autocomplete="name" required>
            <label for="email">Email</label>
            <input type="email" id="email" name="email" maxlength="150" autocomplete="email" required>
            <label for="phone">Phone <span class="optional">(optional)</span></label>
            <input type="tel" id="phone" name="phone" maxlength="30" autocomplete="tel">
            <label for="address">Delivery address <span class="optional">(optional)</span></label>
            <textarea id="address" name="address" rows="3" maxlength="500" autocomplete="street-address"></textarea>
            <label for="password">Password</label>
            <input type="password" id="password" name="password" minlength="6" autocomplete="new-password" required>
            <button class="form-submit" type="submit">Create account</button>
        </form>
        <p class="auth-switch">Already registered? <a href="<%= request.getContextPath() %>/login">Log in</a></p>
    </section>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>
