package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            /*
             SESSION
            */

            HttpSession session =
                    request.getSession();

            /*
             GET CART
            */

            Map<Integer, Integer> cart =
                    (Map<Integer, Integer>)
                            session.getAttribute("cart");

            /*
             PRODUCT LIST
            */

            List<Product> cartProducts =
                    new ArrayList<>();

            /*
             CHECK CART
            */

            if(cart != null &&
               !cart.isEmpty()) {

                Connection connection =
                        DBConnection.getConnection();

                /*
                 LOOP PRODUCTS
                */

                for(Integer productId : cart.keySet()) {

                    String sql =
                            "SELECT * FROM products WHERE product_id=?";

                    PreparedStatement statement =
                            connection.prepareStatement(sql);

                    statement.setInt(1, productId);

                    ResultSet result =
                            statement.executeQuery();

                    if(result.next()) {

                        Product product =
                                new Product();

                        product.setProductId(
                                result.getInt("product_id"));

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

                        /*
                         IMPORTANT
                        */

                        product.setStockQuantity(
                                result.getInt("stock_quantity"));

                        /*
                         CART QUANTITY
                        */

                        request.setAttribute(
                                "cartQuantity_" + productId,
                                cart.get(productId));

                        /*
                         ADD PRODUCT
                        */

                        cartProducts.add(product);
                    }
                }
            }

            /*
             SEND TO JSP
            */

            request.setAttribute(
                    "cartProducts",
                    cartProducts);

            /*
             DEBUG
            */

            System.out.println(
                    "CART PRODUCTS SIZE: "
                    + cartProducts.size());

            /*
             FORWARD
            */

            request.getRequestDispatcher(
                    "/WEB-INF/views/cart.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}