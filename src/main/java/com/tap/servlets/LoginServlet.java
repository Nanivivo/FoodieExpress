package com.tap.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fooddeliveryapplication","root","Raju@1234");

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM user WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();
                user.setUserId(rs.getInt("userid"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));

                HttpSession session = req.getSession();
                session.setAttribute("user", user);

                // ✅ Update last login date
                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE user SET lastlogindate=NOW() WHERE userid=?");
                ps2.setInt(1, user.getUserId());
                ps2.executeUpdate();

                resp.sendRedirect("restaurant");

            } else {
                req.setAttribute("error", "Invalid Email or Password");
                RequestDispatcher rd = req.getRequestDispatcher("login.html");
                rd.forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
