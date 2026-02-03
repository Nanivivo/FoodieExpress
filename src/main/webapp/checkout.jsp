<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart" %>

<!DOCTYPE html>
<html>
<head>
<title>Checkout</title>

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

/* CHECKOUT BOX */
.container{
    width:50%;
    margin:40px auto;
    background:white;
    padding:25px 30px;
    border-radius:12px;
    box-shadow:0 8px 18px rgba(0,0,0,0.15);
}

/* TITLE */
h2{
    text-align:center;
    margin-bottom:20px;
    color:#ff4d4d;
}

/* FORM */
label{
    font-weight:bold;
    display:block;
    margin:12px 0 5px;
}

textarea, select{
    width:100%;
    padding:10px;
    border-radius:6px;
    border:1px solid #ccc;
    font-size:14px;
}

textarea{
    resize:none;
    height:80px;
}

/* BUTTON */
input[type="submit"]{
    width:100%;
    padding:12px;
    margin-top:18px;
    background:#ff4d4d;
    border:none;
    color:white;
    font-size:16px;
    font-weight:bold;
    border-radius:8px;
    cursor:pointer;
}

input[type="submit"]:hover{
    background:#e60000;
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

<div class="container">

<h2>Checkout</h2>

<form action="checkout" method="post">

    <!-- DELIVERY ADDRESS -->
    <label for="address">Delivery Address</label>
    <textarea name="address" id="address" required></textarea>

    <!-- PAYMENT METHOD -->
    <label for="paymentMethod">Payment Method</label>
    <select name="paymentMethod" id="paymentMethod" required>
        <option value="Credit Card">Credit Card</option>
        <option value="Debit Card">Debit Card</option>
        <option value="Cash on Delivery">Cash on Delivery</option>
        <option value="UPI">UPI</option>
    </select>

    <!-- PLACE ORDER BUTTON -->
    <input type="submit" value="Place Order">

</form>

</div>

<footer>
    © 2026 FoodieExpress | Online Food Delivery System
</footer>

</body>
</html>
