package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin-dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        /*
         CHECK ADMIN LOGIN
        */

        if(session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin-login");

            return;
        }

        try {

            Connection connection =
                    DBConnection.getConnection();

            /*
             TOTAL PRODUCTS
            */

            String productSql =
                    "SELECT COUNT(*) FROM products";

            PreparedStatement productStatement =
                    connection.prepareStatement(productSql);

            ResultSet productResult =
                    productStatement.executeQuery();

            int totalProducts = 0;

            if(productResult.next()) {

                totalProducts =
                        productResult.getInt(1);
            }

            /*
             TOTAL USERS
            */

            String userSql =
                    "SELECT COUNT(*) FROM users";

            PreparedStatement userStatement =
                    connection.prepareStatement(userSql);

            ResultSet userResult =
                    userStatement.executeQuery();

            int totalUsers = 0;

            if(userResult.next()) {

                totalUsers =
                        userResult.getInt(1);
            }

            /*
             TOTAL ORDERS
            */

            String orderSql =
                    "SELECT COUNT(*) FROM orders";

            PreparedStatement orderStatement =
                    connection.prepareStatement(orderSql);

            ResultSet orderResult =
                    orderStatement.executeQuery();

            int totalOrders = 0;

            if(orderResult.next()) {

                totalOrders =
                        orderResult.getInt(1);
            }

            /*
             TOTAL REVENUE
            */

            String revenueSql =
                    "SELECT SUM(total_amount) FROM orders";

            PreparedStatement revenueStatement =
                    connection.prepareStatement(revenueSql);

            ResultSet revenueResult =
                    revenueStatement.executeQuery();

            BigDecimal totalRevenue =
                    BigDecimal.ZERO;

            if(revenueResult.next()) {

                totalRevenue =
                        revenueResult.getBigDecimal(1);

                if(totalRevenue == null) {

                    totalRevenue =
                            BigDecimal.ZERO;
                }
            }

            /*
             RECENT ORDERS
            */

            String recentSql =
                    "SELECT order_id, order_status, total_amount " +
                    "FROM orders " +
                    "ORDER BY created_at DESC LIMIT 5";

            PreparedStatement recentStatement =
                    connection.prepareStatement(recentSql);

            ResultSet recentResult =
                    recentStatement.executeQuery();

            List<String[]> recentOrders =
                    new ArrayList<>();

            while(recentResult.next()) {

                String[] recent =
                        new String[3];

                recent[0] =
                        recentResult.getString("order_id");

                recent[1] =
                        recentResult.getString("order_status");

                recent[2] =
                        recentResult.getString("total_amount");

                recentOrders.add(recent);
            }

            /*
             SEND DATA
            */

            request.setAttribute(
                    "recentOrders",
                    recentOrders);

            request.setAttribute(
                    "totalProducts",
                    totalProducts);

            request.setAttribute(
                    "totalUsers",
                    totalUsers);

            request.setAttribute(
                    "totalOrders",
                    totalOrders);

            request.setAttribute(
                    "totalRevenue",
                    totalRevenue);

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin-dashboard.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}