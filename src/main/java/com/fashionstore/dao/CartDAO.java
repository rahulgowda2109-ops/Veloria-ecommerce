package com.fashionstore.dao;

import java.math.BigDecimal;

import com.fashionstore.model.Cart;

public interface CartDAO {

    boolean createCart(int userId);

    Cart getCartById(int cartId);

    Cart getCartByUserId(int userId);

    boolean cartExists(int userId);

    boolean clearCart(int cartId);

    boolean deleteCart(int cartId);

    int getCartItemCount(int cartId);

    BigDecimal getCartTotal(int cartId);
}