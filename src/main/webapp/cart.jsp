<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Cart, com.tap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<title>Your Cart</title>

<style>

/* RESET */
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI', sans-serif;
}

/* BODY */
body{
    background:#f8f8f8;
}

/* NAVBAR */
.navbar{
    background:#ff4d4d;
    color:white;
    padding:12px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.navbar h2{
    font-size:22px;
    font-weight:bold;
}

.nav-links a{
    color:white;
    text-decoration:none;
    margin-left:20px;
    font-size:16px;
}

/* TITLE */
.title{
    text-align:center;
    margin:25px 0;
    font-size:28px;
    font-weight:bold;
}

/* CART BOX */
.cart-container{
    width:70%;
    margin:auto;
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0 8px 18px rgba(0,0,0,0.12);
}

/* CART ITEM */
.cart-item{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:15px 0;
    border-bottom:1px solid #eee;
}

.item-left{
    display:flex;
    align-items:center;
}

.item-details h4{
    font-size:18px;
    margin-bottom:5px;
}

.item-details p{
    font-size:14px;
    color:gray;
}

/* QTY BOX */
.qty-box{
    display:flex;
    align-items:center;
    gap:10px;
    margin-top:8px;
}

.qty-box button{
    padding:5px 12px;
    background:#ff4d4d;
    border:none;
    color:white;
    font-size:16px;
    border-radius:5px;
    cursor:pointer;
}

/* PRICE */
.price{
    font-size:18px;
    font-weight:bold;
    color:#ff4d4d;
}

/* REMOVE BUTTON */
.remove-btn{
    padding:6px 12px;
    background:#ff4d4d;
    border:none;
    color:white;
    border-radius:6px;
    cursor:pointer;
}

/* TOTAL */
.total-box{
    text-align:right;
    font-size:20px;
    font-weight:bold;
    margin-top:15px;
    color:#ff4d4d;
}

/* ACTION BUTTONS */
.action-buttons{
    text-align:center;
    margin-top:20px;
}

.action-buttons a, .action-buttons input{
    padding:12px 25px;
    border:none;
    border-radius:8px;
    font-size:16px;
    font-weight:bold;
    cursor:pointer;
    margin:5px;
    text-decoration:none;
}

.add-more{
    background:#ddd;
    color:black;
}

.checkout{
    background:#ff4d4d;
    color:white;
}

/* EMPTY CART */
.empty-cart{
    text-align:center;
    margin:40px 0;
    font-size:20px;
    color:#757575;
}

.add-items-btn{
    display:inline-block;
    margin-top:15px;
    padding:10px 25px;
    background:#ff4d4d;
    color:white;
    text-decoration:none;
    border-radius:8px;
    font-size:16px;
    font-weight:bold;
}

/* FOOTER */
footer{
    background:#222;
    color:white;
    text-align:center;
    padding:12px;
    margin-top:40px;
}

</style>
</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
    <h2>🛒 FoodieExpress</h2>
    <div class="nav-links">
        <a href="restaurant">Home</a>
        <a href="cart.jsp">Cart</a>
    </div>
</div>

<div class="title">Your Cart</div>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");
%>

<div class="cart-container">

<%
if(cart != null && !cart.getItems().isEmpty()){
    for(CartItem item : cart.getItems().values()){
%>

<!-- CART ITEM -->
<div class="cart-item">

    <div class="item-left">
        <div class="item-details">
            <h4><%= item.getName() %></h4>
            <p>Price: ₹<%= item.getPrice() %></p>

            <!-- UPDATE QTY -->
            <form action="cart" method="get" class="qty-box">
                <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                <input type="hidden" name="action" value="update">

                <% if(item.getQuantity() > 1){ %>
                    <button type="submit" name="quantity" value="<%= item.getQuantity() - 1 %>">-</button>
                <% } %>

                <span><%= item.getQuantity() %></span>

                <button type="submit" name="quantity" value="<%= item.getQuantity() + 1 %>">+</button>
            </form>
        </div>
    </div>

    <div class="price">₹<%= item.getPrice() * item.getQuantity() %></div>

    <!-- REMOVE ITEM -->
    <form action="cart" method="get">
        <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
        <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
        <input type="hidden" name="action" value="remove">
        <button class="remove-btn">Remove</button>
    </form>

</div>

<%
    }
%>

<!-- TOTAL -->
<div class="total-box">
    Grand Total: ₹<%= cart.getDoublePrice() %>
</div>

<!-- ACTION BUTTONS -->
<div class="action-buttons">
    <a href="menu?restaurantId=<%=restaurantId %>" class="add-more">Add More Items</a>

    <% if(cart != null && !cart.getItems().isEmpty()){ %>
        <form action="checkout.jsp" method="get" style="display:inline;">
            <input type="submit" value="Proceed To Checkout" class="checkout">
        </form>
    <% } %>
</div>

<%
} else {
%>

<!-- EMPTY CART -->
<div class="empty-cart">
    <p>Your cart is empty</p>
    <a href="restaurant" class="add-items-btn">Add Items</a>
</div>

<%
}
%>

</div>

<footer>
    © 2026 FoodieExpress | Online Food Delivery System
</footer>

</body>
</html>
