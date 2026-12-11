<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
	import="java.util.List,com.tap.model.Restaurant,com.tap.model.Cart"%>

<%!
    private String escapeHtml(Object value) {
        if (value == null) {
            return "";
        }

        return String.valueOf(value)
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    List<Restaurant> restaurants =
            (List<Restaurant>) request.getAttribute("restaurants");

    Cart navCart = (Cart) session.getAttribute("cart");
    int navCartCount = (navCart == null) ? 0 : navCart.getTotalQuantity();
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurants | FoodLogiin</title>



<link rel="stylesheet"
	href="<%= request.getContextPath() %>/assets/css/common.css">
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/assets/css/restaurant.css">
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/assets/css/navbar.css">
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/assets/css/footer.css">
</head>

<body>
	<jsp:include page="/includes/navbar.jsp" />

	<main class="page">
		<header class="page-header">
			<p class="eyebrow">FoodLogiin</p>
			<h4 class="page-title">Restaurants</h4>
			<p class="subtitle">Find a place to enjoy your next meal.</p>
		</header>

		<% if (restaurants == null || restaurants.isEmpty()) { %>
		<div class="empty-state">
			<p>No restaurants are available right now.</p>
		</div>
		<% } else { %>
		<p class="restaurant-count">
			Showing
			<%= restaurants.size() %>
			restaurants
		</p>

		<section class="restaurant-grid">
			<% for (Restaurant restaurant : restaurants) { %>
			<article class="restaurant-card">
				<div class="image-frame">
					<% if (restaurant.getImagePath() != null
                                    && !restaurant.getImagePath().trim().isEmpty()) { %>
					<img class="restaurant-image"
						src="<%= escapeHtml(restaurant.getImagePath()) %>"
						alt="<%= escapeHtml(restaurant.getName()) %>" loading="lazy">
					<div class="image-missing" hidden>
						<strong>Image unavailable</strong> <small>Add or correct
							this restaurant's imagePath in MySQL.</small>
					</div>
					<% } else { %>
					<div class="image-missing">
						<strong>Image path missing: <%= escapeHtml(restaurant.getName()) %></strong>
						<small>Add imagePath in MySQL.</small>
					</div>
					<% } %>
				</div>

				<div class="card-content">
					<div class="card-heading">
						<h2 class="restaurant-name">
							<%= escapeHtml(restaurant.getName()) %>
						</h2>

						<span class="rating"> ★ <%= restaurant.getRating() %>
						</span>
					</div>

					<p class="cuisine">
						<%= escapeHtml(restaurant.getCuisineType()) %>
					</p>

					<div class="details">
						<span> Delivery: <%= escapeHtml(restaurant.getDeliveryTime()) %>
						</span> <span><%= escapeHtml(restaurant.getAddress()) %></span>
					</div>

					<div class="card-actions">
						<a class="view-menu"
							href="<%= request.getContextPath() %>/menu?restaurantId=<%= restaurant.getRestaurantId() %>">
							View Menu </a>

						<% if (restaurant.isActive()) { %>
						<span class="status status-open">Active</span>
						<% } else { %>
						<span class="status status-inactive">Inactive</span>
						<% } %>
					</div>
				</div>
			</article>
			<% } %>
		</section>
		<% } %>
	</main>
	<jsp:include page="/includes/footer.jsp" />
	<script src="<%= request.getContextPath() %>/assets/js/restaurant.js"
		defer></script>
</body>
</html>