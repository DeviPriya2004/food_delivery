<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.tap.model.Restaurant,java.util.List" %>
<!DOCTYPE html>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Restaurant App</title>
    <link rel="stylesheet" href="Restaurant.css">
</head>
<body>
<a href="restaurant"></a>

    <!-- NAVBAR -->
    <nav class="navbar">
        <div class="logo">
            🍽️ FoodieHub
        </div>

        <div class="search-box">
            <input type="text" placeholder="Search restaurants or cuisines">
            <button>Search</button>
        </div>

        <ul class="nav-links">
            <li><a href="login.html">Login</a></li>
            <li><a href="index.html">Register</a></li>
            <li><a href="cart.jsp">🛒 Cart</a></li>
        </ul>
    </nav>

    <!-- PAGE TITLE -->
    <h1 class="title">Popular Restaurants</h1>
    <div class="restaurant-container">
    <%
   
	List<Restaurant> allrestaurant=(List<Restaurant>) request.getAttribute("allrestaurant");
	for(Restaurant restaurant:allrestaurant) {%>
		  <!-- RESTAURANT CARDS -->
     <a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>" style="text-decoration:none;">

        <div class="restaurant-card">
            <img src="<%=restaurant.getImagePath() %>" alt="<%=restaurant.getName() %>">
            <div class="details">
                <h2><%=restaurant.getName() %></h2>
                <p class="cuisine"><%=restaurant.getCusineType() %></p>
                <p class="info">📍 <%=restaurant.getAddress()%></p>
                <p class="info">⏱ ETA: <%=restaurant.getDeliveryTime()%> mins</p>
                <p class="rating">⭐ <%=restaurant.getRating()%></p>
            </div>
        </div>
     
	<% }
		%>
		</a>

    </div>
</body>
</html>


