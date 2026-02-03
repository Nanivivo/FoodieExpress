package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

    private static final String INSERT_MENU =
        "INSERT INTO menu (restaurantid,name,description,price,rating,imageurl,type,isavailable) VALUES (?,?,?,?,?,?,?,?)";

    private static final String GET_MENU =
        "SELECT * FROM menu WHERE menuid=?";

    private static final String UPDATE_MENU =
        "UPDATE menu SET restaurantid=?, name=?, description=?, price=?, rating=?, imageurl=?, type=?, isavailable=? WHERE menuid=?";

    private static final String DELETE_MENU =
        "DELETE FROM menu WHERE menuid=?";

    private static final String GET_ALL_MENUS =
        "SELECT * FROM menu";
     private static final String GET_MENU_BY_RESTAURANT =
            "SELECT * FROM menu WHERE restaurantid=?";

    
    @Override
    public int addMenu(Menu menu) {
        int res = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_MENU)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setDouble(5, menu.getRating());
            pstmt.setString(6, menu.getImageUrl());
            pstmt.setString(7, menu.getType());
            pstmt.setBoolean(8, menu.isAvailable());

            res = pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    
    @Override
    public Menu getMenu(int menuid) {
        Menu menu = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_MENU)) {

            pstmt.setInt(1, menuid);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                menu = new Menu(
                    rs.getInt("menuid"),
                    rs.getInt("restaurantid"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getDouble("rating"),
                    rs.getString("imageurl"),
                    rs.getString("type"),
                    rs.getBoolean("isavailable")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    
    @Override
    public void updateMenu(Menu menu) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_MENU)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setDouble(5, menu.getRating());
            pstmt.setString(6, menu.getImageUrl());
            pstmt.setString(7, menu.getType());
            pstmt.setBoolean(8, menu.isAvailable());
            pstmt.setInt(9, menu.getMenuId());

            int res = pstmt.executeUpdate();
            System.out.println("Updated rows: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ✅ DELETE MENU
    @Override
    public void deleteMenu(int menuid) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_MENU)) {

            pstmt.setInt(1, menuid);
            int res = pstmt.executeUpdate();
            System.out.println("Deleted rows: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    @Override
    public List<Menu> getAllMenus() {
        List<Menu> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ALL_MENUS)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Menu menu = new Menu(
                    rs.getInt("menuid"),
                    rs.getInt("restaurantid"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getDouble("price"),
                    rs.getDouble("rating"),
                    rs.getString("imageurl"),
                    rs.getString("type"),
                    rs.getBoolean("isavailable")
                );
                list.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }


	@Override
	public List<Menu> getAllMenusByRestaurantId(int id) {
		 
		 List<Menu> list = new ArrayList<>();
		 try (Connection con = DBConnection.getConnection();
		         PreparedStatement pstmt = con.prepareStatement(GET_MENU_BY_RESTAURANT)) {

		        pstmt.setInt(1, id);
		        ResultSet rs = pstmt.executeQuery();

		        while (rs.next()) {
		            Menu menu = new Menu(
		                rs.getInt("menuid"),
		                rs.getInt("restaurantid"),
		                rs.getString("name"),
		                rs.getString("description"),
		                rs.getDouble("price"),
		                rs.getDouble("rating"),
		                rs.getString("imageurl"),
		                rs.getString("type"),
		                rs.getBoolean("isavailable")
		            );

		            list.add(menu);
		        }
		 } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return list;

	}
}
