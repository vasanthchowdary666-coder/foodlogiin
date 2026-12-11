<%@ page import="com.tap.model.User,com.tap.model.Cart"%>
<%!private String navEscape(Object value) {
		if (value == null)
			return "";
		return String.valueOf(value).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("'", "&#39;");
	}%>
<%
User navUser = (User) session.getAttribute("loggedInUser");
Cart navCart = (Cart) session.getAttribute("cart");
int navCartCount = navCart == null ? 0 : navCart.getTotalQuantity();
String navLoginMessage = (String) session.getAttribute("loginSuccessMessage");
if (navLoginMessage != null)
	session.removeAttribute("loginSuccessMessage");
%>
<nav class="site-nav" aria-label="Main navigation">
	<a class="nav-brand" href="<%=request.getContextPath()%>/restaurant">FoodLogiin</a>
	<div class="nav-links">
		<a class="nav-button"
			href="<%=request.getContextPath()%>/restaurant">Restaurants</a> <a
			class="nav-button" href="<%=request.getContextPath()%>/cart">Cart
			<span class="cart-count"><%=navCartCount%></span>
		</a> <a class="nav-button" href="<%=request.getContextPath()%>/orders">Orders</a>
		<a class="nav-button" href="<%=request.getContextPath()%>/about.jsp">About</a>
		<%
		if (navUser == null) {
		%>
		<a class="nav-button auth-link login-icon-link"
			href="<%=request.getContextPath()%>/login" aria-label="Log in"
			title="Log in"> <svg class="login-icon" viewBox="0 0 24 24"
				aria-hidden="true" focusable="false">
				<path
					d="M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4M10 17l5-5-5-5M15 12H3"
					fill="none" stroke="currentColor" stroke-width="2"
					stroke-linecap="round" stroke-linejoin="round" /></svg>
		</a> <a class="nav-button auth-link signup-link"
			href="<%=request.getContextPath()%>/signup">Sign up</a>
		<%
		} else {
		%>
		<div class="profile-menu">
			<button class="nav-button profile-button" type="button"
				aria-haspopup="true"
				aria-label="Profile menu for <%=navEscape(navUser.getUsername())%>">
				<span><%=navEscape(navUser.getUsername())%></span><span
					aria-hidden="true"></span>
			</button>
			<div class="profile-popover">
				<%
				if (navLoginMessage != null) {
				%>
				<strong class="login-success"><%=navLoginMessage%></strong>
				<%
				}
				%>
				<strong><%=navEscape(navUser.getUsername())%></strong> <span><%=navEscape(navUser.getEmail())%></span>
				<form method="post" action="<%=request.getContextPath()%>/logout">
					<button class="logout-button" type="submit">Log out</button>
				</form>
			</div>
		</div>
		<%
		}
		%>
	</div>
</nav>
