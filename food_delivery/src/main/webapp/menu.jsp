<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@page import="com.tap.model.Menu,java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Restaurant Menu</title>
    <link rel="stylesheet" href="Menu.css">
</head>
<body>
   
    <h1 class="title">Our Menu</h1>

    <div class="menu-container">
<%
   
	List<Menu> allmenu=(List<Menu>)request.getAttribute("allmenu");
	for(Menu menu:allmenu) {
	%>
        <div class="menu-card">
            <img src="<%=menu.getImagePath() %>" class="item-img" alt="<%=menu.getItemName() %>">
            <h2 class="item-name"><%=menu.getItemName() %></h2>
            <p class="item-desc"><%=menu.getDescription() %></p>
            <p class="item-price"><%=menu.getPrice() %></p>
            <form action="cart">
            <input type="hidden" name="menuId" value="<%=menu.getMenuId() %>">
            <input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId() %>">
            <input type="hidden" name="quantity" value="1">
            <input type="hidden" name="action" value="add">
             <button type="submit" class="cart-btn" >Add to Cart</button></a>
            </form>
            
        </div>

        <%} %>

    </div>

</body>
</html>