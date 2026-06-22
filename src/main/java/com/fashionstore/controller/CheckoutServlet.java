package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Map;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;

    @Override
    public void init() {

        productDAO =
                new ProductDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        if(session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login");

            return;
        }

        BigDecimal total =
                BigDecimal.ZERO;

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>)
                        session.getAttribute("cart");

        if(cart != null) {

            for(Map.Entry<Integer, Integer> entry
                    : cart.entrySet()) {

                int productId =
                        entry.getKey();

                int quantity =
                        entry.getValue();

                Product product =
                        productDAO.getProductById(
                                productId);

                BigDecimal subtotal =
                        product.getPrice().multiply(
                                BigDecimal.valueOf(quantity));

                total =
                        total.add(subtotal);
            }
        }

        request.setAttribute(
                "total",
                total);

        request.getRequestDispatcher(
                "/WEB-INF/views/checkout.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        Integer userId =
                (Integer) session.getAttribute("userId");

        if(userId == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login");

            return;
        }

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>)
                        session.getAttribute("cart");

        if(cart == null || cart.isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/cart");

            return;
        }

        String paymentMethod =
                request.getParameter("paymentMethod");

        try {

            Connection connection =
                    DBConnection.getConnection();

            BigDecimal total =
                    BigDecimal.ZERO;

            /*
             CALCULATE TOTAL
            */

            for(Map.Entry<Integer, Integer> entry
                    : cart.entrySet()) {

                int productId =
                        entry.getKey();

                int quantity =
                        entry.getValue();

                Product product =
                        productDAO.getProductById(
                                productId);

                /*
                 STOCK CHECK
                */

                if(product.getStockQuantity()
                        < quantity) {

                    response.getWriter().println(
                            "Insufficient stock for: "
                            + product.getProductName());

                    return;
                }

                BigDecimal subtotal =
                        product.getPrice().multiply(
                                BigDecimal.valueOf(quantity));

                total =
                        total.add(subtotal);
            }

            /*
             PAYMENT LABEL
            */

            String paymentLabel;

            if("COD".equals(paymentMethod)) {

                paymentLabel = "COD";

            } else {

                paymentLabel = "PREPAID";
            }

            /*
             INSERT ORDER
            */

            String orderSql =
                    "INSERT INTO orders(user_id, total_amount, order_status, payment_method) VALUES (?, ?, ?, ?)";

            PreparedStatement orderStatement =
                    connection.prepareStatement(
                            orderSql,
                            PreparedStatement.RETURN_GENERATED_KEYS);

            orderStatement.setInt(1, userId);

            orderStatement.setBigDecimal(2, total);

            orderStatement.setString(3, "PLACED");

            orderStatement.setString(4, paymentLabel);

            orderStatement.executeUpdate();

            /*
             GET ORDER ID
            */

            ResultSet generatedKeys =
                    orderStatement.getGeneratedKeys();

            int orderId = 0;

            if(generatedKeys.next()) {

                orderId =
                        generatedKeys.getInt(1);
            }

            /*
             INSERT ITEMS
            */

            String itemSql =
                    "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";

            PreparedStatement itemStatement =
                    connection.prepareStatement(itemSql);

            /*
             STOCK UPDATE
            */

            String stockSql =
                    "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ?";

            PreparedStatement stockStatement =
                    connection.prepareStatement(stockSql);

            /*
             PROCESS ITEMS
            */

            for(Map.Entry<Integer, Integer> entry
                    : cart.entrySet()) {

                int productId =
                        entry.getKey();

                int quantity =
                        entry.getValue();

                Product product =
                        productDAO.getProductById(
                                productId);

                itemStatement.setInt(1, orderId);

                itemStatement.setInt(2, productId);

                itemStatement.setInt(3, quantity);

                itemStatement.setBigDecimal(4,
                        product.getPrice());

                itemStatement.executeUpdate();

                stockStatement.setInt(1,
                        quantity);

                stockStatement.setInt(2,
                        productId);

                stockStatement.executeUpdate();
            }

            /*
             CLEAR CART
            */

            session.removeAttribute("cart");

            request.getRequestDispatcher(
                    "/WEB-INF/views/order-success.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}