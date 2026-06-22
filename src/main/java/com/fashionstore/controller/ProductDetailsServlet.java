package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String idParam =
                    request.getParameter("id");

            /*
             CHECK NULL ID
            */

            if(idParam == null ||
               idParam.isEmpty()) {

                response.getWriter().println(
                        "Product ID missing");

                return;
            }

            int productId =
                    Integer.parseInt(idParam);

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM products WHERE product_id = ?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, productId);

            ResultSet result =
                    statement.executeQuery();

            /*
             PRODUCT OBJECT
            */

            Product product =
                    null;

            if(result.next()) {

                product =
                        new Product();

                product.setProductId(
                        result.getInt("product_id"));

                product.setCategoryId(
                        result.getInt("category_id"));

                product.setProductName(
                        result.getString("product_name"));

                product.setBrand(
                        result.getString("brand"));

                product.setDescription(
                        result.getString("description"));

                product.setImageUrl(
                        result.getString("image_url"));

                product.setPrice(
                        result.getBigDecimal("price"));

                product.setStockQuantity(
                        result.getInt("stock_quantity"));

                product.setCreatedAt(
                        result.getTimestamp("created_at"));
            }

            /*
             SEND PRODUCT TO JSP
            */

            request.setAttribute(
                    "product",
                    product);

            request.getRequestDispatcher(
                    "/WEB-INF/views/product-details.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}