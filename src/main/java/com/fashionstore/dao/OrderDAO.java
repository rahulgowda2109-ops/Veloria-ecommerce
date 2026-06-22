package com.fashionstore.dao;

import java.math.BigDecimal;
import java.util.List;

import com.fashionstore.model.Order;

public interface OrderDAO {

    boolean createOrder(Order order);

    Order getOrderById(int orderId);

    List<Order> getOrdersByUserId(int userId);

    List<Order> getAllOrders();

    List<Order> getOrdersByStatus(String status);

    List<Order> getRecentOrders(int limit);

    boolean updateOrder(Order order);

    boolean updateOrderStatus(int orderId,
                              String status);

    boolean deleteOrder(int orderId);

    int getTotalOrderCount();

    int getUserOrderCount(int userId);

    BigDecimal getTotalRevenue();

    BigDecimal getUserTotalSpent(int userId);
}