<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Cart, com.tap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<title>Order Confirmed</title>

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

/* MAIN BOX */
.container{
    width:60%;
    margin:50px auto;
    background:white;
    padding:30px;
    border-radius:12px;
    box-shadow:0 8px 18px rgba(0,0,0,0.15);
    text-align:center;
}

/* SUCCESS ICON */
.success{
    font-size:60px;
    color:green;
}

/* TITLE */
h2{
    color:#ff4d4d;
    margin:15px 0;
}

/* ORDER SUMMARY */
.table-box{
    margin-top:20px;
    text-align:left;
}

table{
    width:100%;
    border-collapse:collapse;
}

th, td{
    padding:10px;
    border-bottom:1px solid #ddd;
}

th{
    background:#ff4d4d;
    color:white;
}

.total{
    text-align:right;
    font-size:20px;
    font-weight:bold;
    margin-top:10px;
    color:#ff4d4d;
}

/* BUTTON */
.btn{
    display:inline-block;
    margin-top:20px;
    padding:12px 30px;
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
    <h2>🍔 FoodieExpress</h2>
    <div class="nav-links">
        <a href="restaurant">Home</a>
        <a href="cart.jsp">Cart</a>
    </div>
</div>

<%
    Cart cart = (Cart) session.getAttribute("cart");
%>

<div class="container">

    <div class="success">✅</div>
    <h2>Order Placed Successfully!</h2>
    <p>Thank you for ordering with FoodieExpress 🎉</p>

<%
if(cart != null && !cart.getItems().isEmpty()){
%>

<div class="table-box">
<table>
    <tr>
        <th>Item</th>
        <th>Price</th>
        <th>Qty</th>
        <th>Total</th>
    </tr>

<%
    for(CartItem item : cart.getItems().values()){
%>
    <tr>
        <td><%= item.getName() %></td>
        <td>₹<%= item.getPrice() %></td>
        <td><%= item.getQuantity() %></td>
        <td>₹<%= item.getPrice() * item.getQuantity() %></td>
    </tr>
<%
    }
%>
</table>

<div class="total">
    Grand Total: ₹<%= cart.getDoublePrice() %>
</div>
</div>

<%
    // Clear cart after order placed
    session.removeAttribute("cart");
%>

<%
}
%>

<a href="restaurant" class="btn">Order More Food</a>

</div>

<footer>
    © 2026 FoodieExpress | Online Food Delivery System
</footer>

</body>
</html>
