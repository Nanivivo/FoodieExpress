package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {
	

	private static final String INSERT_RESTAURANT = "INSERT INTO `restaurant`  (name,adminid,cuisinetype,rating,estimatedtime,imageurl,isavailable)values(?,?,?,?,?,?,?) ";
	private static final String GET_RESTAURANT="SELECT * FROM `restaurant` WHERE restaurantid=?";
	private static final String UPDATE_RESTAURANT ="UPDATE restaurant SET name=?, adminid=?, cuisinetype=?, rating=?, estimatedtime=?, imageurl=?, isavailable=? WHERE restaurantid=?";
	private static final String DELETE_RESTAURANT = "DELETE FROM restaurant WHERE restaurantid=?";
	private static final String GET_ALL_RESTAURANTS = "SELECT * FROM restaurant";
	@Override
	public int addRestaurant(Restaurant restaurant) {
		int res=0;
		 
		try (Connection connection=DBConnection.getConnection();
			 PreparedStatement pstmt =connection.prepareStatement(INSERT_RESTAURANT);	){
			 pstmt.setString(1, restaurant.getName());
	            pstmt.setInt(2, restaurant.getAdminId()); // FK from user table
	            pstmt.setString(3, restaurant.getCuisineType());
	            pstmt.setDouble(4, restaurant.getRating());
	            pstmt.setInt(5, restaurant.getEstimatedTimeOfArrival());
	            pstmt.setString(6, restaurant.getImageUrl());
	            pstmt.setBoolean(7, restaurant.isAvailable());

	            res = pstmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
			
		
	}

	@Override
	public Restaurant getRestaurant(int restaurantid) {
		Restaurant restaurant=null;
		
		try(Connection  connection=DBConnection.getConnection();
			PreparedStatement pstmt=connection.prepareStatement(GET_RESTAURANT);	) {
			pstmt.setInt(1,restaurantid);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				 restaurant = new Restaurant(
		                    res.getInt("restaurantid"),
		                    res.getString("name"),
		                    res.getInt("adminid"),
		                    res.getString("cuisinetype"),
		                    res.getDouble("rating"),
		                    res.getInt("estimatedtime"),
		                    res.getString("imageurl"),
		                    res.getBoolean("isavailable"));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return restaurant;
		
		
	}
	

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		 try (Connection connection = DBConnection.getConnection();
	             PreparedStatement pstmt = connection.prepareStatement(UPDATE_RESTAURANT)) {

	            pstmt.setString(1, restaurant.getName());
	            pstmt.setInt(2, restaurant.getAdminId());
	            pstmt.setString(3, restaurant.getCuisineType());
	            pstmt.setDouble(4, restaurant.getRating());
	            pstmt.setInt(5, restaurant.getEstimatedTimeOfArrival());
	            pstmt.setString(6, restaurant.getImageUrl());
	            pstmt.setBoolean(7, restaurant.isAvailable());
	            pstmt.setInt(8, restaurant.getRestaurantId());

	            int res = pstmt.executeUpdate();
	            System.out.println("Updated rows: " + res);

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
		
		
	}

	@Override
	public void deleteRestaurant(int restaurantid) {
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement pstmt = connection.prepareStatement(DELETE_RESTAURANT)) {

	            pstmt.setInt(1, restaurantid);
	            int res = pstmt.executeUpdate();
	            System.out.println("Deleted rows: " + res);

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
		
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		
		List<Restaurant> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ALL_RESTAURANTS)) {

            ResultSet res = pstmt.executeQuery();

            while (res.next()) {
                Restaurant r = new Restaurant(
                    res.getInt("restaurantid"),
                    res.getString("name"),
                    res.getInt("adminid"),
                    res.getString("cuisinetype"),
                    res.getDouble("rating"),
                    res.getInt("estimatedtime"),
                    res.getString("imageurl"),
                    res.getBoolean("isavailable")
                );
                list.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
	}

}

