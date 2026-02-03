package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderDAO;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    private static final String INSERT_ORDER =
        "INSERT INTO orders (userid, restaurantid, totalamount, orderdate, address, paymentmethod, status) VALUES (?,?,?,?,?,?,?)";

    private static final String GET_ORDER =
        "SELECT * FROM orders WHERE orderid=?";

    private static final String UPDATE_ORDER =
        "UPDATE orders SET userid=?, restaurantid=?, totalamount=?, orderdate=?, address=?, paymentmethod=?, status=? WHERE orderid=?";

    private static final String DELETE_ORDER =
        "DELETE FROM orders WHERE orderid=?";

    private static final String GET_ALL_ORDERS =
        "SELECT * FROM orders";

    // ✅ ADD ORDER
    @Override
    public int addOrder(Order order) {
        int res = 0;
        int orderId=0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_ORDER,Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setTimestamp(4, order.getOrderDate() != null 
                                   ? order.getOrderDate() 
                                   : new Timestamp(System.currentTimeMillis()));
            pstmt.setString(5, order.getAddress());
            pstmt.setString(6, order.getPaymentMethod());
            pstmt.setString(7, order.getStatus());

            res = pstmt.executeUpdate();
            ResultSet generatedKeys=pstmt.getGeneratedKeys();
            if(generatedKeys.next()) {
            	     orderId=generatedKeys.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderId;
    }

    
    @Override
    public Order getOrder(int orderid) {
        Order order = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ORDER)) {

            pstmt.setInt(1, orderid);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                order = new Order(
                    rs.getInt("orderid"),
                    rs.getInt("userid"),
                    rs.getInt("restaurantid"),
                    rs.getDouble("totalamount"),
                    rs.getTimestamp("orderdate"),
                    rs.getString("address"),
                    rs.getString("paymentmethod"),
                    rs.getString("status")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return order;
    }

   
    @Override
    public void updateOrder(Order order) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_ORDER)) {

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setTimestamp(4, order.getOrderDate());
            pstmt.setString(5, order.getAddress());
            pstmt.setString(6, order.getPaymentMethod());
            pstmt.setString(7, order.getStatus());
            pstmt.setInt(8, order.getOrderId());

            int res = pstmt.executeUpdate();
            System.out.println("Updated rows: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    @Override
    public void deleteOrder(int orderid) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_ORDER)) {

            pstmt.setInt(1, orderid);
            int res = pstmt.executeUpdate();
            System.out.println("Deleted rows: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    @Override
    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ALL_ORDERS)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Order order = new Order(
                    rs.getInt("orderid"),
                    rs.getInt("userid"),
                    rs.getInt("restaurantid"),
                    rs.getDouble("totalamount"),
                    rs.getTimestamp("orderdate"),
                    rs.getString("address"),
                    rs.getString("paymentmethod"),
                    rs.getString("status")
                );
                list.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
