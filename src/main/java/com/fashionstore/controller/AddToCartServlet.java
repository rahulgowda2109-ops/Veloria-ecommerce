package com.fashionstore.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            /*
             PRODUCT ID
            */

            String productIdParam =
                    request.getParameter("productId");

            /*
             QUANTITY
            */

            String quantityParam =
                    request.getParameter("quantity");

            /*
             VALIDATION
            */

            if(productIdParam == null ||
               productIdParam.isEmpty()) {

                response.getWriter().println(
                        "Product ID missing");

                return;
            }

            /*
             DEFAULT QUANTITY
            */

            int quantity = 1;

            if(quantityParam != null &&
               !quantityParam.isEmpty()) {

                quantity =
                        Integer.parseInt(quantityParam);
            }

            /*
             PARSE PRODUCT ID
            */

            int productId =
                    Integer.parseInt(productIdParam);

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
             CREATE CART
            */

            if(cart == null) {

                cart =
                        new HashMap<>();
            }

            /*
             ADD PRODUCT
            */

            if(cart.containsKey(productId)) {

                int existingQty =
                        cart.get(productId);

                cart.put(
                        productId,
                        existingQty + quantity);

            } else {

                cart.put(
                        productId,
                        quantity);
            }

            /*
             SAVE CART
            */

            session.setAttribute(
                    "cart",
                    cart);

            /*
             DEBUG
            */

            System.out.println(
                    "CART DATA: " + cart);

            /*
             REDIRECT
            */

            response.sendRedirect(
                    request.getContextPath()
                    + "/cart");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Error: "
                    + e.getMessage());
        }
    }
}