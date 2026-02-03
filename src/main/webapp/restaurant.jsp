<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Food Delivery - Restaurants</title>

<style>

/* ---------- RESET ---------- */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', sans-serif;
}

/* ---------- NAVBAR ---------- */
.navbar {
    background: #ff4d4d;
    color: white;
    padding: 12px 40px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.navbar h2 {
    font-size: 24px;
    font-weight: bold;
}

.nav-links a {
    color: white;
    text-decoration: none;
    margin-left: 25px;
    font-size: 16px;
    font-weight: 500;
}

.nav-links a:hover {
    text-decoration: underline;
}

/* ---------- PAGE HEADING ---------- */
.heading {
    text-align: center;
    margin: 25px 0;
    font-size: 28px;
    font-weight: bold;
}

/* ---------- RESTAURANT GRID ---------- */
.container {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
    gap: 25px;
    padding: 0 50px 50px;
}

/* ---------- CARD ---------- */
.card {
    background: white;
    border-radius: 12px;
    box-shadow: 0px 8px 18px rgba(0,0,0,0.12);
    overflow: hidden;
    transition: 0.3s;
    cursor: pointer;
}

.card:hover {
    transform: translateY(-8px);
}

/* IMAGE */
.card img {
    width: 100%;
    height: 180px;
    object-fit: cover;
}

/* CARD CONTENT */
.card-body {
    padding: 15px;
}

.card-body h3 {
    font-size: 20px;
    margin-bottom: 8px;
}

.location {
    color: gray;
    font-size: 14px;
}

.info {
    display: flex;
    justify-content: space-between;
    margin-top: 10px;
    font-size: 14px;
}

/* RATING BADGE */
.rating {
    background: green;
    color: white;
    padding: 3px 8px;
    border-radius: 6px;
    font-weight: bold;
}

/* EST TIME */
.time {
    color: #ff4d4d;
    font-weight: bold;
}

/* ---------- FOOTER ---------- */
footer {
    background: #222;
    color: white;
    text-align: center;
    padding: 15px;
    margin-top: 30px;
}

</style>
</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
    <h2>🍔 FoodieExpress</h2>
    <div class="nav-links">
        <a href="#">Home</a>
        <a href="cart.jsp">Cart</a>
        <a href="#">Profile</a>
        <a href="login.html">Login</a>
    </div>
</div>
          
<!-- HEADING -->
<div class="heading">Top Restaurants Near You</div>

<!-- RESTAURANT CARDS -->
<div class="container">

<%
     List<Restaurant> allRestaurants=(List<Restaurant>)request.getAttribute("allRestaurants");
     for(Restaurant restaurant:allRestaurants){
    	 %>
    	 <a href="menu?restaurantId=<%=restaurant.getRestaurantId() %>">
    	  <div class="card">
    	 <img src="<%=restaurant.getImageUrl()%>" />
    	 <div class="card-body">
    	     <h3><%=restaurant.getName() %></h3>
    	     <div class="location"><%=restaurant.getCuisineType() %></div>
    	     <div class="info">
    	         <span class="rating"><%=restaurant.getRating() %></span>
    	         <span class="time"><%=restaurant.getEstimatedTimeOfArrival() %></span>
    	     </div>
    	 </div>
    	 </div>
    	 </a>
    	
  <%   	 
     }



     
%>



    <!-- CARD 1 -->
   

   

</div>

<!-- FOOTER -->
<footer>
    © 2026 FoodieExpress | Online Food Delivery System
</footer>

</body>
</html>
    