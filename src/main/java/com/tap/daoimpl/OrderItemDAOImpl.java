package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    private static final String INSERT_ITEM =
        "INSERT INTO orderitems (orderid, menuid, quantity, price, totalprice) VALUES (?,?,?,?,?)";

    private static final String GET_ITEM =
        "SELECT * FROM orderitems WHERE orderitemid=?";

    private static final String UPDATE_ITEM =
        "UPDATE orderitems SET orderid=?, menuid=?, quantity=?, price=?, totalprice=? WHERE orderitemid=?";

    private static final String DELETE_ITEM =
        "DELETE FROM orderitems WHERE orderitemid=?";

    private static final String GET_ALL_ITEMS =
        "SELECT * FROM orderitems";

    
    @Override
    public int addOrderItem(OrderItem item) {
        int res = 0;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_ITEM)) {

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getMenuId());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setDouble(4, item.getPrice());
            pstmt.setDouble(5, item.getTotalPrice());

            res = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    
    @Override
    public OrderItem getOrderItem(int id) {
        OrderItem item = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ITEM)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                item = new OrderItem(
                    rs.getInt("orderitemid"),
                    rs.getInt("orderid"),
                    rs.getInt("menuid"),
                    rs.getInt("quantity"),
                    rs.getDouble("price"),
                    rs.getDouble("totalprice")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return item;
    }

    
    @Override
    public void updateOrderItem(OrderItem item) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_ITEM)) {

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getMenuId());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setDouble(4, item.getPrice());
            pstmt.setDouble(5, item.getTotalPrice());
            pstmt.setInt(6, item.getOrderItemId());

            System.out.println("Updated rows: " + pstmt.executeUpdate());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    @Override
    public void deleteOrderItem(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_ITEM)) {

            pstmt.setInt(1, id);
            System.out.println("Deleted rows: " + pstmt.executeUpdate());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    @Override
    public List<OrderItem> getAllOrderItems() {
        List<OrderItem> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ALL_ITEMS)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                OrderItem item = new OrderItem(
                    rs.getInt("orderitemid"),
                    rs.getInt("orderid"),
                    rs.getInt("menuid"),
                    rs.getInt("quantity"),
                    rs.getDouble("price"),
                    rs.getDouble("totalprice")
                );
                list.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
