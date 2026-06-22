package com.fashionstore.controller;

import java.io.IOException;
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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
   protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp")
                .forward(request, response);
    }

    @Override
   protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE email = ?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, email);

            ResultSet result =
                    statement.executeQuery();

            /*
             EMAIL NOT FOUND
            */

            if(!result.next()) {

                request.setAttribute(
                        "error",
                        "Email does not exist. Please signup.");

                request.getRequestDispatcher(
                        "/WEB-INF/views/login.jsp")
                        .forward(request, response);

                return;
            }

            /*
             PASSWORD CHECK
            */

            String dbPassword =
                    result.getString("password");

            if(!dbPassword.equals(password)) {

                request.setAttribute(
                        "error",
                        "Incorrect password.");

                request.getRequestDispatcher(
                        "/WEB-INF/views/login.jsp")
                        .forward(request, response);

                return;
            }

            /*
             LOGIN SUCCESS
            */

            int userId =
                    result.getInt("user_id");

            String fullName =
                    result.getString("full_name");

            HttpSession session =
                    request.getSession();

            /*
             STORE REAL VALUES
            */

            session.setAttribute(
                    "userId",
                    userId);

            session.setAttribute(
                    "userName",
                    fullName);

            response.sendRedirect(
                    request.getContextPath() + "/home");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: " + e.getMessage());
        }
    }
}