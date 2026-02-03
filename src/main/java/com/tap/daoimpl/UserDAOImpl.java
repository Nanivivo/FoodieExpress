package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDAOImpl implements UserDAO {

	private static final String INSERT_USER = "INSERT INTO `user` (username,password,email,address,phonenumber,role,lastlogindate,createddate) values(?,?,?,?,?,?,?,?)";
	private static final String GET_USER = "SELECT * FROM `user`WHERE userid=?";
	private static final String UPDATE_USER = "UPDATE `user` SET username=?,password=?,email=?,address=?,phonenumber=? where userid=?";
	private static final String GET_ALL_USERS = "SELECT * FROM `user`";
	private static final String DELETE_USER = "DELETE  FROM `user` where userid=?";

	@Override
	public int addUser(User user) {
		int res=0;
		
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement pstmt=connection.prepareStatement(INSERT_USER);) {
			
			pstmt.setString(1,user.getUsername());
			pstmt.setString(2,user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5 ,user.getPhonenumber());
			pstmt.setString(6,user.getRole());
			pstmt.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(8,new Timestamp(System.currentTimeMillis()));
		    res=pstmt.executeUpdate();
		   
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public User getUser(int id) {
		User user=null;
		
		
		try (Connection connection=DBConnection.getConnection();
			 PreparedStatement pstmt=connection.prepareStatement(GET_USER);){
			      pstmt.setInt(1,id);
			      ResultSet res=pstmt.executeQuery();
			      while(res.next()) {
			    	        int userid=res.getInt("userid");
			    	        String username=res.getString("username");
			    	        String password=res.getString("password");
			    	        String email=res.getString("email");
			    	        String address=res.getString("address");
			    	        String phonenumber=res.getString("phonenumber");
			    	        String role=res.getString("role");
			    	        Timestamp lastlogindate=res.getTimestamp("lastlogindate");
			    	        Timestamp createddate=res.getTimestamp("createddate");
			    	        user=new User(userid,username,password,email,address,phonenumber,role,lastlogindate,createddate);
			    	        
			    	        
			    	        
			      }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return user;
	}

	@Override
	public void updateUser(User user) {
		        
		        try(Connection connection =DBConnection.getConnection();
		        	PreparedStatement pstmt= connection.prepareStatement(UPDATE_USER);) {
		        	pstmt.setString(1,user.getUsername());
		        	pstmt.setString(2,user.getPassword());
		        	pstmt.setString(3,user.getEmail());
		        	pstmt.setString(4,user.getAddress());
		        	pstmt.setString(5,user.getPhonenumber());
		        	pstmt.setInt(6,user.getUserId());
		        	  int res=pstmt.executeUpdate();
		        	  System.out.println(res);
		        	  
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
	}

	@Override
	public void deleteUser(int id) {
		
		try(Connection connection=DBConnection.getConnection();
				PreparedStatement pstmt=connection.prepareStatement(DELETE_USER);) {
			     pstmt.setInt(1,id);
			     int res=pstmt.executeUpdate();
			     System.out.println(res);
				
				
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

	@Override
	public List<User> getAllUsers() {
		List<User> list=new ArrayList<User>();
		   try(Connection connection =DBConnection.getConnection();
		        	PreparedStatement pstmt= connection.prepareStatement(GET_ALL_USERS);) {
			        ResultSet res=pstmt.executeQuery();
			        while(res.next()) {
			        	 int userid=res.getInt("userid");
			    	        String username=res.getString("username");
			    	        String password=res.getString("password");
			    	        String email=res.getString("email");
			    	        String address=res.getString("address");
			    	        String phonenumber=res.getString("phonenumber");
			    	        String role=res.getString("role");
			    	        Timestamp lastlogindate=res.getTimestamp("lastlogindate");
			    	        Timestamp createddate=res.getTimestamp("createddate");
			    	        User user=new User(userid,username,password,email,address,phonenumber,role,lastlogindate,createddate);
			    	        list.add(user);
			    	        
			        }
		        	
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
		return list;
	}

}
