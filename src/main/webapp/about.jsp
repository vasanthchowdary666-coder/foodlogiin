<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%
    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>About FoodLogiin</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/about.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>

<body>
<jsp:include page="/includes/navbar.jsp" />


<main>
    <header>
        <p class="eyebrow">FoodLogiin</p>
        <h1>About us</h1>
        <p class="intro">
            FoodLogiin makes it easy to explore restaurants, discover their menus,
            and keep your meal selection together in one convenient cart.
        </p>
    </header>

    <section class="panel">
        <h2>What you can do</h2>
        <ul>
            <li>Browse a collection of restaurants and their cuisine details.</li>
            <li>Open a restaurant’s menu and choose the dishes you want.</li>
            <li>Review your selected items and adjust quantities in your cart.</li>
            <li>Keep the cart focused on one restaurant at a time.</li>
            <li>Continue to checkout to review your order.</li>
        </ul>
    </section>

    <section class="panel">
        <h2>How it works</h2>
        <div class="steps">
            <article class="step">
                <span class="step-number">01</span>
                <h3>Choose a restaurant</h3>
                <p>Browse the restaurant list and open a menu that interests you.</p>
            </article>

            <article class="step">
                <span class="step-number">02</span>
                <h3>Add dishes</h3>
                <p>Add menu items to your cart and update their quantities.</p>
            </article>

            <article class="step">
                <span class="step-number">03</span>
                <h3>Review your cart</h3>
                <p>Check the selected dishes, quantities, and total before checkout.</p>
            </article>

            <article class="step">
                <span class="step-number">04</span>
                <h3>Continue to checkout</h3>
                <p>Review your cart details on the checkout page.</p>
            </article>
        </div>
    </section>

    <section class="panel">
        <h2>Built as a learning project</h2>
        <p>
            FoodLogiin is built with Java, JSP, Servlets, JDBC, and MySQL.
            The project uses model classes for application data, DAO classes
            for database operations, servlets to handle requests, and JSP pages
            to display the restaurant, menu, cart, and checkout flows.
        </p>
    </section>

    <div class="actions">
        <a class="button" href="<%= contextPath %>/restaurant">
            Browse restaurants
        </a>
        <a class="button secondary" href="<%= contextPath %>/cart">
            View cart
        </a>
    </div>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>