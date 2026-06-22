package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.CartItem;

public interface CartItemDAO {

    boolean addCartItem(CartItem cartItem);

    CartItem getCartItemById(int cartItemId);

    CartItem getCartItem(int cartId,
                         int variantId);

    List<CartItem> getCartItemsByCartId(int cartId);

    List<CartItem> getAllCartItems();

    boolean updateCartItemQuantity(int cartItemId,
                                   int quantity);

    boolean updateCartItemQuantityByCartAndVariant(int cartId,
                                                   int variantId,
                                                   int quantity);

    boolean removeCartItem(int cartItemId);

    boolean removeCartItemByCartAndVariant(int cartId,
                                           int variantId);

    boolean clearCart(int cartId);

    boolean cartItemExists(int cartId,
                           int variantId);

    int getCartItemCount(int cartId);
}