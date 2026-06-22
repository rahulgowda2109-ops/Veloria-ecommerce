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

@WebServlet("/manage-products")
public class ManageProductsServlet extends HttpServlet {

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

        List<String[]> products =
                new ArrayList<>();

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM products ORDER BY product_id DESC";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet result =
                    statement.executeQuery();

            while(result.next()) {

                String[] product =
                        new String[5];

                product[0] =
                        String.valueOf(
                                result.getInt("product_id"));

                product[1] =
                        result.getString("product_name");

                product[2] =
                        result.getString("brand");

                product[3] =
                        result.getString("price");

                product[4] =
                        result.getString("image_url");

                products.add(product);
            }

            request.setAttribute(
                    "products",
                    products);

            request.getRequestDispatcher(
                    "/WEB-INF/views/manage-products.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}