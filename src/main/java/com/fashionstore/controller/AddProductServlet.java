package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add-product")
public class AddProductServlet extends HttpServlet {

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

        request.getRequestDispatcher(
                "/WEB-INF/views/add-product.jsp")
                .forward(request, response);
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

        /*
         CATEGORY
        */

        int categoryId =
                Integer.parseInt(
                        request.getParameter("categoryId"));

        /*
         PRODUCT DETAILS
        */

        String productName =
                request.getParameter("productName");

        String brand =
                request.getParameter("brand");

        BigDecimal price =
                new BigDecimal(
                        request.getParameter("price"));

        int stockQuantity =
                Integer.parseInt(
                        request.getParameter("stockQuantity"));

        String imageUrl =
                request.getParameter("imageUrl");

        String description =
                request.getParameter("description");

        try {

            Connection connection =
                    DBConnection.getConnection();

            /*
             INSERT PRODUCT
            */

            String sql =
                    "INSERT INTO products " +
                    "(category_id, product_name, brand, description, image_url, price, stock_quantity) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, categoryId);

            statement.setString(2, productName);

            statement.setString(3, brand);

            statement.setString(4, description);

            statement.setString(5, imageUrl);

            statement.setBigDecimal(6, price);

            statement.setInt(7, stockQuantity);

            statement.executeUpdate();

            /*
             REDIRECT
            */

            response.sendRedirect(
                    request.getContextPath()
                    + "/manage-products");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}