package com.fashionstore.controller;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/remove-from-cart")
public class RemoveFromCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int productId =
                    Integer.parseInt(
                            request.getParameter(
                                    "productId"));

            HttpSession session =
                    request.getSession();

            Map<Integer, Integer> cart =
                    (Map<Integer, Integer>)
                            session.getAttribute("cart");

            if(cart != null) {

                cart.remove(productId);

                session.setAttribute(
                        "cart",
                        cart);
            }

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