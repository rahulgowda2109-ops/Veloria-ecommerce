package com.fashionstore.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.model.Cart;
import com.fashionstore.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    private Connection connection;

    private static final String CREATE_CART_SQL = """
            INSERT INTO cart (
                user_id
            ) VALUES (?)
            """;

    private static final String GET_CART_BY_ID_SQL = """
            SELECT * FROM cart
            WHERE cart_id = ?
            """;

    private static final String GET_CART_BY_USER_ID_SQL = """
            SELECT * FROM cart
            WHERE user_id = ?
            """;

    private static final String CART_EXISTS_SQL = """
            SELECT * FROM cart
            WHERE user_id = ?
            """;

    private static final String CLEAR_CART_SQL = """
            DELETE FROM cart_items
            WHERE cart_id = ?
            """;

    private static final String DELETE_CART_SQL = """
            DELETE FROM cart
            WHERE cart_id = ?
            """;

    private static final String GET_CART_ITEM_COUNT_SQL = """
            SELECT COUNT(*) AS total_items
            FROM cart_items
            WHERE cart_id = ?
            """;

    private static final String GET_CART_TOTAL_SQL = """
            SELECT SUM(ci.quantity * oi.price) AS total_amount
            FROM cart_items ci
            JOIN order_items oi
            ON ci.variant_id = oi.variant_id
            WHERE ci.cart_id = ?
            """;

    public CartDAOImpl() {

        connection = DBConnection.getConnection();
    }

    @Override
    public boolean createCart(int userId) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(CREATE_CART_SQL);

            preparedStatement.setInt(1, userId);

            int rowsAffected =
                    preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Cart getCartById(int cartId) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_CART_BY_ID_SQL);

            preparedStatement.setInt(1, cartId);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                Cart cart = new Cart();

                cart.setCartId(
                        resultSet.getInt("cart_id"));

                cart.setUserId(
                        resultSet.getInt("user_id"));

                cart.setCreatedAt(
                        resultSet.getTimestamp("created_at"));

                return cart;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    @Override
    public Cart getCartByUserId(int userId) {

        return null;
    }

    @Override
    public boolean cartExists(int userId) {

        return false;
    }

    @Override
    public boolean clearCart(int cartId) {

        return false;
    }

    @Override
    public boolean deleteCart(int cartId) {

        return false;
    }

    @Override
    public int getCartItemCount(int cartId) {

        return 0;
    }

    @Override
    public BigDecimal getCartTotal(int cartId) {

        return null;
    }
}