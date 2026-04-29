package com.fooddelivery.servlet;

import com.fooddelivery.dao.OrderDAO;
import com.fooddelivery.model.FoodOrder;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.UUID;

/**
 * AddOrderServlet - Handles adding new orders
 * Maps to: /addOrder
 */
@WebServlet("/addOrder")
public class AddOrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Get parameters from the form
            String customerName = request.getParameter("customerName");
            String restaurant = request.getParameter("restaurant");
            String amountStr = request.getParameter("amount");
            String status = request.getParameter("status");

            // Validation
            if (customerName == null || customerName.trim().isEmpty() ||
                restaurant == null || restaurant.trim().isEmpty() ||
                amountStr == null || amountStr.trim().isEmpty() ||
                status == null || status.trim().isEmpty()) {

                response.sendRedirect("index.jsp?error=All fields are required");
                return;
            }

            // Auto-generate unique Order ID (prevents duplicates)
            String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

            // Parse amount
            double amount;
            try {
                amount = Double.parseDouble(amountStr);
                if (amount <= 0) {
                    response.sendRedirect("index.jsp?error=Amount must be greater than zero");
                    return;
                }
            } catch (NumberFormatException e) {
                response.sendRedirect("index.jsp?error=Invalid amount value");
                return;
            }

            // Create FoodOrder object
            FoodOrder order = new FoodOrder(orderId, customerName, restaurant, amount, status);

            // Add order to database using DAO
            boolean isAdded = OrderDAO.addOrder(order);

            if (isAdded) {
                response.sendRedirect("index.jsp?success=Order added successfully!");
            } else {
                response.sendRedirect("index.jsp?error=Failed to add order");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            if (e.getMessage().contains("Duplicate entry")) {
                response.sendRedirect("index.jsp?error=Order ID already exists. Please try again.");
            } else if (e.getMessage().contains("Connection")) {
                response.sendRedirect("index.jsp?error=Database connection failed. Check database server.");
            } else {
                response.sendRedirect("index.jsp?error=Database error: " + e.getMessage());
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp?error=An error occurred: " + e.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}
