package com.tap.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoimpl.OrderDAOImpl;
import com.tap.daoimpl.OrderItemDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");
        Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

        String address = req.getParameter("address");
        String paymentMethod = req.getParameter("paymentMethod");

        
        if (user == null) {
            RequestDispatcher rd = req.getRequestDispatcher("login.html");
            rd.forward(req, resp);
            return;
        }

        
        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        
        if (restaurantId == null) {
            resp.sendRedirect("restaurant");
            return;
        }

        
        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setRestaurantId(restaurantId);
        order.setAddress(address);
        order.setPaymentMethod(paymentMethod);
        order.setStatus("PENDING");
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));

        double totalAmount = 0.0;
        for (CartItem item : cart.getItems().values()) {
            totalAmount += item.getPrice() * item.getQuantity();
        }
        order.setTotalAmount(totalAmount);

        OrderDAOImpl orderdaoimpl = new OrderDAOImpl();
        int orderId = orderdaoimpl.addOrder(order);

        // SAVE ORDER ITEMS
        OrderItemDAOImpl orderitemdaoimpl = new OrderItemDAOImpl();

        for (CartItem item : cart.getItems().values()) {
            OrderItem orderitem = new OrderItem();
            orderitem.setOrderId(orderId);
            orderitem.setMenuId(item.getItemId());
            orderitem.setQuantity(item.getQuantity());
            orderitem.setTotalPrice(item.getPrice() * item.getQuantity());
            orderitem.setPrice(item.getPrice());

            orderitemdaoimpl.addOrderItem(orderitem);
        }

        
        session.removeAttribute("cart");
        session.removeAttribute("oldRestaurantId");

        
        resp.sendRedirect("orderconfirmationpage.jsp");
    }
}
