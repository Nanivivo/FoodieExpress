<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Food Menu</title>

<style>
/* Reset */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Segoe UI", sans-serif;
}

/* Navbar */
.navbar {
  background: #ff4d4d;
  color: #fff;
  padding: 12px 40px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.navbar h2 { font-size: 22px; }
.nav-links a {
  color: #fff;
  text-decoration: none;
  margin-left: 20px;
  font-weight: 500;
}
.nav-links a:hover { text-decoration: underline; }

/* Page Title */
.title {
  text-align: center;
  font-size: 28px;
  margin: 20px 0;
  font-weight: bold;
}

/* Grid */
.container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
  gap: 20px;
  padding: 0 40px 40px;
}

/* Card */
.card {
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 8px 18px rgba(0,0,0,0.12);
  overflow: hidden;
  transition: 0.25s;
}
.card:hover { transform: translateY(-6px); }

/* Image */
.card img {
  width: 100%;
  height: 180px;
  object-fit: cover;
}

/* Body */
.card-body {
  padding: 14px;
}
.card-body h3 {
  font-size: 18px;
  margin-bottom: 6px;
}
.desc {
  font-size: 13px;
  color: #666;
  margin-bottom: 10px;
}

/* Info Row */
.info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
.rating {
  background: green;
  color: white;
  padding: 3px 7px;
  border-radius: 6px;
  font-size: 13px;
  font-weight: bold;
}
.price {
  font-size: 16px;
  font-weight: bold;
  color: #ff4d4d;
}

/* Button */
.btn {
  width: 100%;
  padding: 10px;
  border: none;
  background: #ff4d4d;
  color: white;
  font-size: 15px;
  border-radius: 8px;
  cursor: pointer;
  font-weight: bold;
}
.btn:hover {
  background: #e60000;
}

/* Footer */
footer {
  background: #222;
  color: #fff;
  text-align: center;
  padding: 12px;
}
</style>
</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
  <h2>🍽 FoodieExpress</h2>
  <div class="nav-links">
    <a href="restaurant">Home</a>
    <a href="restaurant">Restaurants</a>
    <a href="cart.jsp">Cart</a>
    <a href="#">Profile</a>
    <a href="login.html">Login</a>
  </div>
</div>

<!-- TITLE -->
<div class="title">Popular Menu Items</div>

<!-- MENU CARDS -->
<div class="container">
<%
    List<Menu> getAllMenusByRestaurant=(List<Menu>)request.getAttribute("getAllMenusByRestaurant");
      for(Menu menu:getAllMenusByRestaurant){
    	  
    	  %>
    	   <div class="card">
    	    <img src="<%=menu.getImageUrl() %>" />
    	    <div class="card-body">
    	      <h3><%=menu.getName() %></h3>
    	      <p class="desc"><%=menu.getDescription() %></p>
    	      <div class="info">
    	        <span class="rating"><%=menu.getRating() %>⭐</span>
    	        <span class="price">₹<%=menu.getPrice() %></span>
    	      </div>
    	       <form action="cart">
    	            <input type="hidden" name="itemId"value="<%=menu.getMenuId() %>">
    	            <input type="hidden" name="restaurantId"value="<%=menu.getRestaurantId() %>">
    	            <input type="hidden" name="quantity"value="1">
    	            <input type="hidden" name="action"value="add">
    	             <button class="btn">Add to Cart</button>
    	             
    	       </form>
    	      
    	     
    	    </div>
    	  </div>

    	  
    	
   <%  	
      }
    
      
    
    
%>
</div>

  <!-- 1 -->
 

<footer>
  © 2026 FoodieExpress | Online Food Delivery System
</footer>

</body>
</html>
    