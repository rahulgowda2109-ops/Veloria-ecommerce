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

@WebServlet("/manage-users")
public class ManageUsersServlet extends HttpServlet {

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

        List<String[]> users =
                new ArrayList<>();

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users ORDER BY user_id DESC";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet result =
                    statement.executeQuery();

            while(result.next()) {

                String[] user =
                        new String[4];

                user[0] =
                        result.getString("user_id");

                user[1] =
                        result.getString("full_name");

                user[2] =
                        result.getString("email");

                user[3] =
                        result.getString("created_at");

                users.add(user);
            }

            request.setAttribute(
                    "users",
                    users);

            request.getRequestDispatcher(
                    "/WEB-INF/views/manage-users.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "Database Error: "
                    + e.getMessage());
        }
    }
}