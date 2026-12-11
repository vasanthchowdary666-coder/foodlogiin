<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="theme-color" content="#f7f5ef">
    <title>FoodLogiin | Find your next favorite</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/common.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/index.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/navbar.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>
<body>
<main id="foodlogiin-home">
    <jsp:include page="/includes/navbar.jsp" />
    <section class="home-hero">
        <div class="home-copy">
            <p class="eyebrow">A good meal starts here</p>
            <h1 class="home-title">Find your next <span>favorite.</span></h1>
            <p class="home-lead">Explore neighborhood restaurants, discover the dishes you’re craving, and keep everything you love in one easy cart.</p>
            <div class="home-actions">
                <form action="restaurant" method="get">
                    <button class="view-menu" type="submit">Explore restaurants <span aria-hidden="true">&nbsp;→</span></button>
                </form>
                <a class="home-secondary" href="about.jsp">Get to know us</a>
            </div>
        </div>
        <div class="home-art" aria-hidden="true">
            <div class="plate">🍲</div>
            <div class="home-note">Made for your next craving</div>
        </div>
    </section>
    <section class="home-highlights" aria-label="How FoodLogiin works">
        <article class="home-highlight"><strong>Explore</strong><span>Browse restaurants and find a menu that sounds good.</span></article>
        <article class="home-highlight"><strong>Choose</strong><span>Pick the dishes you want and add them to your cart.</span></article>
        <article class="home-highlight"><strong>Review</strong><span>Check your selection and total before checkout.</span></article>
    </section>
</main>
<jsp:include page="/includes/footer.jsp" />
</body>
</html>
