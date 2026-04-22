package com.projet.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Forward the request to the login.jsp page for the login form
        request.getRequestDispatcher("/vues/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("mot_de_passe");

        // MySQL database connection details
        String url = "jdbc:mysql://localhost:3306/navette"; // Update with your DB name
        String user = "admin1"; // Your MySQL username
        String password = "Admin@123"; // Your MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "SELECT * FROM Utilisateur WHERE email = ? AND mot_de_passe = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, motDePasse); // It's a good practice to hash passwords in real projects
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Start a session and store the user information
                HttpSession session = request.getSession();
                session.setAttribute("user", rs.getString("nom")); // You can store more info like email, etc.

                // Redirect to the dashboard if the login is successful
                response.sendRedirect("vues/dashboard.jsp");
            } else {
                // Redirect to an error page or show an error message
                response.sendRedirect("vues/login.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("vues/login.jsp"); // Redirect to an error page if there is an exception
        }
    }
}
