<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.tap.model.Cart,com.tap.model.CartItem" %>
<!-- cart.html -->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Swiggy Style Cart</title>
    <style>
/* Redesigned Swiggy-Themed Cart CSS */

body {
    font-family: 'Segoe UI', Tahoma, sans-serif;
    background: #f5f6fa;
    margin: 0;
    padding: 20px;
}

.container {
    max-width: 650px;
    margin: auto;
    background: #fff;
    padding: 25px;
    border-radius: 18px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.12);
    border-top: 6px solid #ff512f;
}

h2 {
    text-align: center;
    margin-bottom: 25px;
    color: #dd2476;
    font-size: 26px;
    font-weight: 700;
}

.cart-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    background: #fff5f8;
    padding: 15px;
    border-radius: 14px;
    margin-bottom: 18px;
    border: 1px solid #ffd2e0;
    box-shadow: 0 4px 10px rgba(0,0,0,0.06);
}

.item-name {
    font-size: 18px;
    font-weight: bold;
    color: #333;
}

.price {
    color: #dd2476;
    font-weight: bold;
    margin-top: 6px;
    font-size: 16px;
}

.qty-box {
    display: flex;
    align-items: center;
    gap: 10px;
    background: #ffe6ee;
    padding: 6px 12px;
    border-radius: 25px;
    border: 1px solid #ffb3cd;
}

.qty-box button {
    width: 30px;
    height: 30px;
    font-size: 20px;
    border: none;
    background: #ff512f;
    color: #fff;
    border-radius: 50%;
    cursor: pointer;
    transition: 0.2s;
}

.qty-box button:hover {
    background: #dd2476;
}

.qty {
    font-size: 18px;
    font-weight: 600;
    color: #333;
}

.remove-btn {
    background: #ff2052;
    color: white;
    border: none;
    padding: 8px 12px;
    border-radius: 6px;
    cursor: pointer;
    font-weight: bold;
    transition: 0.2s;
}

.remove-btn:hover {
    background: #cc003d;
}

.bill {
    background: #fff8e6;
    padding: 18px;
    border-radius: 12px;
    margin-top: 25px;
    border: 1px solid #ffe0a3;
    box-shadow: 0 4px 10px rgba(0,0,0,0.06);
}

.bill .row {
    display: flex;
    justify-content: space-between;
    margin-bottom: 10px;
    font-size: 16px;
    color: #444;
}

.bill .total {
    font-weight: 700;
    font-size: 20px;
    color: #dd2476;
}

.add-more {
    width: 100%;
    padding: 14px;
    background: #ffb3cd;
    border: none;
    color: #dd2476;
    font-size: 18px;
    border-radius: 10px;
    cursor: pointer;
    margin-top: 20px;
    font-weight: bold;
    transition: 0.3s;
}

.add-more:hover {
    background: #ff94b8;
}

.pay-btn {
    width: 100%;
    padding: 16px;
    background: linear-gradient(90deg, #ff512f, #dd2476);
    border: none;
    color: white;
    font-size: 18px;
    border-radius: 10px;
    cursor: pointer;
    margin-top: 15px;
    font-weight: bold;
    letter-spacing: 1px;
    transition: 0.3s;
}

.pay-btn:hover {
    opacity: 0.9;
}
</style>
</head>
<body>
    <div class="container">
        <h2>Your Cart</h2>
       <% Cart cart=(Cart) session.getAttribute("cart");
       Integer restaurantId=(Integer) session.getAttribute("oldRestaurantId");
       if(cart!=null&& !cart.getItems().isEmpty()){
    	   for(CartItem item:cart.getItems().values()){
    		   %>
    		    <div class="cart-item">
            <div class="left">
                <div class="item-name"><%=item.getName() %></div>
                <div class="price">Price:<%=item.getPrice() %></div>
            </div>
    		   

      
        		 <!-- Item Card -->
       

            <div class="qty-box">
            <form action="cart" style="display-inline">
                 <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
                  <input type="hidden" name="action" value="update">
                  <input type="hidden" name="restaurantId" value="<%=restaurantId %>">
                 <input type="hidden" name="quantity" value="<%=item.getQuantity()-1 %>">
                <button class="minus" <%if(item.getQuantity()==1){ %>disabled<%} %>>−</button>
               </form>
                <span class="qty"><%=item.getQuantity() %></span>
                <form action="cart" style="display-inline">
                  <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
                  <input type="hidden" name="action" value="update">
                  <input type="hidden" name="restaurantId" value="<%=restaurantId %>">
                 <input type="hidden" name="quantity" value="<%=item.getQuantity()+1 %>">
                  
                  
                <button class="plus">+</button>
                
                </form>
                
                
            </div>
            
            <form action="cart">
             <input type="hidden" name="itemId" value="<%=item.getItemId() %>">
             <input type="hidden" name="restaurantId" value="<%=restaurantId %>">
              <input type="hidden" name="action" value="delete">
              <button class="remove-btn">Remove</button>
            </form>
                        
        </div>
        		<%} %>
      


        	
       


        <!-- Bill Summary -->
        <div class="bill">
            <div class="row"><span>Item Total</span><span>₹480</span></div>
            <div class="row"><span>Delivery Fee</span><span>₹40</span></div>
            <div class="row"><span>GST & Charges</span><span>₹28</span></div>
            <hr>
            <div class="row total"><span>Total Amount</span><span><%=cart.getTotalPrice() %></span></div>
        </div>
        <a href="menu?restaurantId=<%=session.getAttribute("oldRestaurantId") %>" > <button class="add-more">Add more Items</button>
        </a>
        
        
                  	<%    }
       else{
                  		%>
                  		<p style="text-align:center; color:#757575;">Your cart is empty.</p>
                  		<a href="restaurant"><button class="add-more">Add Items</button></a>
      <% 
       }%>
       <%if(session.getAttribute("cart")!=null){ %>
       <form action="checkout.jsp">
          <button class="pay-btn">Proceed to Payment</button>
       </form>
       <%} %>
    </div>
</body>
</html>


<!-- cart.css -->
