package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.model.CartItem;
import com.fashionstore.util.DBConnection;

public class CartItemDAOImpl implements CartItemDAO {

    private Connection connection;

    private static final String ADD_CART_ITEM_SQL = """
            INSERT INTO cart_items (
                cart_id,
                variant_id,
                quantity
            ) VALUES (?, ?, ?)
            """;

    private static final String GET_CART_ITEM_BY_ID_SQL = """
            SELECT * FROM cart_items
            WHERE cart_item_id = ?
            """;

    private static final String GET_CART_ITEM_SQL = """
            SELECT * FROM cart_items
            WHERE cart_id = ?
            AND variant_id = ?
            """;

    private static final String GET_CART_ITEMS_BY_CART_ID_SQL = """
            SELECT * FROM cart_items
            WHERE cart_id = ?
            """;

    private static final String GET_ALL_CART_ITEMS_SQL = """
            SELECT * FROM cart_items
            """;

    private static final String UPDATE_CART_ITEM_QUANTITY_SQL = """
            UPDATE cart_items
            SET quantity = ?
            WHERE cart_item_id = ?
            """;

    private static final String UPDATE_CART_ITEM_BY_CART_AND_VARIANT_SQL = """
            UPDATE cart_items
            SET quantity = ?
            WHERE cart_id = ?
            AND variant_id = ?
            """;

    private static final String REMOVE_CART_ITEM_SQL = """
            DELETE FROM cart_items
            WHERE cart_item_id = ?
            """;

    private static final String REMOVE_CART_ITEM_BY_CART_AND_VARIANT_SQL = """
            DELETE FROM cart_items
            WHERE cart_id = ?
            AND variant_id = ?
            """;

    private static final String CLEAR_CART_SQL = """
            DELETE FROM cart_items
            WHERE cart_id = ?
            """;

    private static final String CART_ITEM_EXISTS_SQL = """
            SELECT * FROM cart_items
            WHERE cart_id = ?
            AND variant_id = ?
            """;

    private static final String GET_CART_ITEM_COUNT_SQL = """
            SELECT COUNT(*) AS total_items
            FROM cart_items
            WHERE cart_id = ?
            """;

    public CartItemDAOImpl() {

        connection = DBConnection.getConnection();
    }

    @Override
    public boolean addCartItem(CartItem cartItem) {

        return false;
    }

    @Override
    public CartItem getCartItemById(int cartItemId) {

        return null;
    }

    @Override
    public CartItem getCartItem(int cartId,
                                int variantId) {

        return null;
    }

    @Override
    public List<CartItem> getCartItemsByCartId(int cartId) {

        return null;
    }

    @Override
    public List<CartItem> getAllCartItems() {

        return null;
    }

    @Override
    public boolean updateCartItemQuantity(int cartItemId,
                                          int quantity) {

        return false;
    }

    @Override
    public boolean updateCartItemQuantityByCartAndVariant(int cartId,
                                                          int variantId,
                                                          int quantity) {

        return false;
    }

    @Override
    public boolean removeCartItem(int cartItemId) {

        return false;
    }

    @Override
    public boolean removeCartItemByCartAndVariant(int cartId,
                                                  int variantId) {

        return false;
    }

    @Override
    public boolean clearCart(int cartId) {

        return false;
    }

    @Override
    public boolean cartItemExists(int cartId,
                                  int variantId) {

        return false;
    }

    @Override
    public int getCartItemCount(int cartId) {

        return 0;
    }
}