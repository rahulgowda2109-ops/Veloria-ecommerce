package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/edit-product")
public class EditProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        if(session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin-login");

            return;
        }

        int productId =
                Integer.parseInt(
                        request.getParameter("id"));

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM products WHERE product_id = ?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, productId);

            ResultSet result =
                    statement.executeQuery();

            if(result.next()) {

                request.setAttribute(
                        "productId",
                        result.getInt("product_id"));

                request.setAttribute(
                        "categoryId",
                        result.getInt("category_id"));

                request.setAttribute(
                        "productName",
                        result.getString("product_name"));

                request.setAttribute(
                        "brand",
                        result.getString("brand"));

                request.setAttribute(
                        "description",
                        result.getString("description"));

                request.setAttribute(
                        "imageUrl",
                        result.getString("image_url"));

                request.setAttribute(
                        "price",
                        result.getBigDecimal("price"));

                request.setAttribute(
                        "stockQuantity",
                        result.getInt("stock_quantity"));

                request.getRequestDispatcher(
                        "/WEB-INF/views/edit-product.jsp")
                        .forward(request, response);
            }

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

        if(session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin-login");

            return;
        }

        int productId =
                Integer.parseInt(
                        request.getParameter("productId"));

        int categoryId =
                Integer.parseInt(
                        request.getParameter("categoryId"));

        String productName =
                request.getParameter("productName");

        String brand =
                request.getParameter("brand");

        String description =
                request.getParameter("description");

        String imageUrl =
                request.getParameter("imageUrl");

        BigDecimal price =
                new BigDecimal(
                        request.getParameter("price"));

        int stockQuantity =
                Integer.parseInt(
                        request.getParameter("stockQuantity"));

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE products " +
                    "SET category_id=?, " +
                    "product_name=?, " +
                    "brand=?, " +
                    "description=?, " +
                    "image_url=?, " +
                    "price=?, " +
                    "stock_quantity=? " +
                    "WHERE product_id=?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, categoryId);

            statement.setString(2, productName);

            statement.setString(3, brand);

            statement.setString(4, description);

            statement.setString(5, imageUrl);

            statement.setBigDecimal(6, price);

            statement.setInt(7, stockQuantity);

            statement.setInt(8, productId);

            statement.executeUpdate();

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