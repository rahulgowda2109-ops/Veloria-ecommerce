package com.fashionstore.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/delete-product")
public class DeleteProductServlet extends HttpServlet {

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

        int productId =
                Integer.parseInt(
                        request.getParameter("id"));

        try {

            Connection connection =
                    DBConnection.getConnection();

            /*
             DELETE VARIANTS FIRST
            */

            String variantSql =
                    "DELETE FROM product_variants WHERE product_id = ?";

            PreparedStatement variantStatement =
                    connection.prepareStatement(variantSql);

            variantStatement.setInt(1, productId);

            variantStatement.executeUpdate();

            /*
             DELETE PRODUCT
            */

            String productSql =
                    "DELETE FROM products WHERE product_id = ?";

            PreparedStatement productStatement =
                    connection.prepareStatement(productSql);

            productStatement.setInt(1, productId);

            productStatement.executeUpdate();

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