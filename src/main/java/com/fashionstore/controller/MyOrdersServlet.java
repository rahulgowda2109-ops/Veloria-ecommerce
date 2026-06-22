package com.fashionstore.controller;

import java.io.IOException;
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

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Integer userId =
                (Integer) session.getAttribute("userId");

        /*
         LOGIN CHECK
        */

        if(userId == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login");

            return;
        }

        List<String[]> orders =
                new ArrayList<>();

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT p.product_name, " +
                    "p.image_url, " +
                    "oi.quantity, " +
                    "oi.price, " +
                    "o.created_at, " +
                    "o.order_status, " +
                    "o.payment_method " +
                    "FROM order_items oi " +
                    "JOIN products p " +
                    "ON oi.product_id = p.product_id " +
                    "JOIN orders o " +
                    "ON oi.order_id = o.order_id " +
                    "WHERE o.user_id = ? " +
                    "ORDER BY o.created_at DESC";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, userId);

            ResultSet result =
                    statement.executeQuery();

            while(result.next()) {

                String[] order =
                        new String[7];

                order[0] =
                        result.getString("product_name");

                order[1] =
                        result.getString("image_url");

                order[2] =
                        result.getString("quantity");

                order[3] =
                        result.getString("price");

                order[4] =
                        result.getString("created_at");

                order[5] =
                        result.getString("order_status");
                
                order[6] =
                        result.getString("payment_method");

                orders.add(order);
            }

            request.setAttribute(
                    "orders",
                    orders);

            request.getRequestDispatcher(
                    "/WEB-INF/views/my-orders.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}