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

@WebServlet("/admin-orders")
public class AdminOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        /*
         ADMIN CHECK
        */

        if(session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin-login");

            return;
        }

        List<String[]> orders =
                new ArrayList<>();

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT o.order_id, " +
                    "p.product_name, " +
                    "p.image_url, " +
                    "oi.quantity, " +
                    "oi.price, " +
                    "o.created_at, " +
                    "o.order_status " +
                    "FROM order_items oi " +
                    "JOIN products p " +
                    "ON oi.product_id = p.product_id " +
                    "JOIN orders o " +
                    "ON oi.order_id = o.order_id " +
                    "ORDER BY o.created_at DESC";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet result =
                    statement.executeQuery();

            while(result.next()) {

                String[] order =
                        new String[7];

                order[0] =
                        result.getString("order_id");

                order[1] =
                        result.getString("product_name");

                order[2] =
                        result.getString("image_url");

                order[3] =
                        result.getString("quantity");

                order[4] =
                        result.getString("price");

                order[5] =
                        result.getString("created_at");

                order[6] =
                        result.getString("order_status");

                orders.add(order);
            }

            request.setAttribute(
                    "orders",
                    orders);

            request.getRequestDispatcher(
                    "/WEB-INF/views/admin-orders.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        /*
         ADMIN CHECK
        */

        if(session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin-login");

            return;
        }

        int orderId =
                Integer.parseInt(
                        request.getParameter("orderId"));

        String status =
                request.getParameter("status");

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE orders " +
                    "SET order_status=? " +
                    "WHERE order_id=?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, status);

            statement.setInt(2, orderId);

            statement.executeUpdate();

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin-orders");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}