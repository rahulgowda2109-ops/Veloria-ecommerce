package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> products =
                new ArrayList<>();

        String keyword =
                request.getParameter("keyword");

        String category =
                request.getParameter("category");

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT p.* FROM products p " +
                    "LEFT JOIN categories c " +
                    "ON p.category_id = c.category_id " +
                    "WHERE 1=1 ";

            /*
             SEARCH
            */

            if(keyword != null &&
               !keyword.trim().isEmpty()) {

                sql +=
                    "AND (p.product_name LIKE ? " +
                    "OR p.brand LIKE ?) ";
            }

            /*
             CATEGORY FILTER
            */

            if(category != null &&
               !category.trim().isEmpty()) {

                sql +=
                    "AND c.category_name = ? ";
            }

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            int index = 1;

            /*
             SEARCH VALUES
            */

            if(keyword != null &&
               !keyword.trim().isEmpty()) {

                statement.setString(
                        index++,
                        "%" + keyword + "%");

                statement.setString(
                        index++,
                        "%" + keyword + "%");
            }

            /*
             CATEGORY VALUE
            */

            if(category != null &&
               !category.trim().isEmpty()) {

                statement.setString(
                        index++,
                        category);
            }

            ResultSet result =
                    statement.executeQuery();

            while(result.next()) {

                Product product =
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

                products.add(product);
            }

            /*
             SEND PRODUCTS
            */

            request.setAttribute(
                    "products",
                    products);

            request.getRequestDispatcher(
                    "/WEB-INF/views/products.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}