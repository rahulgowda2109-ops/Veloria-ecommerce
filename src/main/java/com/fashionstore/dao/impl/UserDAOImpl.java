package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.model.User;
import com.fashionstore.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean registerUser(User user) {

        return false;
    }

    @Override
    public User loginUser(String email,
                          String password) {

        User user = null;

        try {

            Connection connection =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, email);

            statement.setString(2, password);

            ResultSet resultSet =
                    statement.executeQuery();

            if(resultSet.next()) {

                user = new User();

                user.setUserId(
                        resultSet.getInt("user_id"));

                user.setFullName(
                        resultSet.getString("full_name"));

                user.setEmail(
                        resultSet.getString("email"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return user;
    }
}