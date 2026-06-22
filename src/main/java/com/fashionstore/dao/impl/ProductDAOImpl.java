package com.fashionstore.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {

    private Connection connection;

    private static final String INSERT_PRODUCT_SQL = """
            INSERT INTO products (
                category_id,
                product_name,
                brand,
                price,
                description,
                image_url,
                is_active
            ) VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

    private static final String GET_PRODUCT_BY_ID_SQL = """
            SELECT * FROM products
            WHERE product_id = ?
            """;

    private static final String GET_ALL_PRODUCTS_SQL = """
            SELECT * FROM products
            """;

    private static final String GET_ALL_ACTIVE_PRODUCTS_SQL = """
            SELECT * FROM products
            WHERE is_active = true
            """;

    private static final String GET_PRODUCTS_BY_CATEGORY_SQL = """
            SELECT * FROM products
            WHERE category_id = ?
            """;

    private static final String GET_PRODUCTS_BY_BRAND_SQL = """
            SELECT * FROM products
            WHERE brand = ?
            """;

    private static final String SEARCH_PRODUCTS_SQL = """
            SELECT * FROM products
            WHERE product_name LIKE ?
            OR brand LIKE ?
            """;

    private static final String UPDATE_PRODUCT_SQL = """
            UPDATE products
            SET category_id = ?,
                product_name = ?,
                brand = ?,
                price = ?,
                description = ?,
                image_url = ?,
                is_active = ?
            WHERE product_id = ?
            """;

    private static final String UPDATE_PRODUCT_STATUS_SQL = """
            UPDATE products
            SET is_active = ?
            WHERE product_id = ?
            """;

    private static final String DELETE_PRODUCT_SQL = """
            DELETE FROM products
            WHERE product_id = ?
            """;

    private static final String PRODUCT_EXISTS_SQL = """
            SELECT * FROM products
            WHERE product_name = ?
            AND brand = ?
            """;

    public ProductDAOImpl() {

        connection = DBConnection.getConnection();
    }

    @Override
    public boolean addProduct(Product product) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(INSERT_PRODUCT_SQL);

            preparedStatement.setInt(1,
                    product.getCategoryId());

            preparedStatement.setString(2,
                    product.getProductName());

            preparedStatement.setString(3,
                    product.getBrand());

            preparedStatement.setBigDecimal(4,
                    product.getPrice());

            preparedStatement.setString(5,
                    product.getDescription());

            preparedStatement.setString(6,
                    product.getImageUrl());

            preparedStatement.setBoolean(7,
                    product.isActive());

            int rowsAffected =
                    preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Product getProductById(int productId) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_PRODUCT_BY_ID_SQL);

            preparedStatement.setInt(1, productId);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                Product product = new Product();

                product.setProductId(
                        resultSet.getInt("product_id"));

                product.setCategoryId(
                        resultSet.getInt("category_id"));

                product.setProductName(
                        resultSet.getString("product_name"));

                product.setBrand(
                        resultSet.getString("brand"));

                product.setPrice(
                        resultSet.getBigDecimal("price"));

                product.setDescription(
                        resultSet.getString("description"));

                product.setImageUrl(
                        resultSet.getString("image_url"));

                product.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                product.setActive(
                        resultSet.getBoolean("is_active"));

                product.setCreatedAt(
                        resultSet.getTimestamp("created_at"));

                return product;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Product> getAllProducts() {

        List<Product> products =
                new ArrayList<>();

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_ALL_PRODUCTS_SQL);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while (resultSet.next()) {

                Product product = new Product();

                product.setProductId(
                        resultSet.getInt("product_id"));

                product.setCategoryId(
                        resultSet.getInt("category_id"));

                product.setProductName(
                        resultSet.getString("product_name"));

                product.setBrand(
                        resultSet.getString("brand"));

                product.setPrice(
                        resultSet.getBigDecimal("price"));

                product.setDescription(
                        resultSet.getString("description"));

                product.setImageUrl(
                        resultSet.getString("image_url"));

                product.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                product.setActive(
                        resultSet.getBoolean("is_active"));

                product.setCreatedAt(
                        resultSet.getTimestamp("created_at"));

                products.add(product);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> getAllActiveProducts() {

        return null;
    }

    @Override
    public List<Product> getProductsByCategory(int categoryId) {

        List<Product> products =
                new ArrayList<>();

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_PRODUCTS_BY_CATEGORY_SQL);

            preparedStatement.setInt(1, categoryId);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while (resultSet.next()) {

                Product product = new Product();

                product.setProductId(
                        resultSet.getInt("product_id"));

                product.setCategoryId(
                        resultSet.getInt("category_id"));

                product.setProductName(
                        resultSet.getString("product_name"));

                product.setBrand(
                        resultSet.getString("brand"));

                product.setPrice(
                        resultSet.getBigDecimal("price"));

                product.setDescription(
                        resultSet.getString("description"));

                product.setImageUrl(
                        resultSet.getString("image_url"));

                product.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                product.setActive(
                        resultSet.getBoolean("is_active"));

                product.setCreatedAt(
                        resultSet.getTimestamp("created_at"));

                products.add(product);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> getProductsByBrand(String brand) {

        return null;
    }

    @Override
    public List<Product> searchProducts(String keyword) {

        return null;
    }

    @Override
    public List<Product> getProductsByPriceRange(BigDecimal minPrice,
                                                 BigDecimal maxPrice) {

        return null;
    }

    @Override
    public List<Product> sortProductsByPrice(String order) {

        return null;
    }

    @Override
    public List<Product> filterProducts(int categoryId,
                                        String brand) {

        return null;
    }

    @Override
    public List<Product> getLatestProducts(int limit) {

        return null;
    }

    @Override
    public List<Product> getRelatedProducts(int categoryId,
                                            int productId) {

        return null;
    }

    @Override
    public boolean updateProduct(Product product) {

        return false;
    }

    @Override
    public boolean updateProductStatus(int productId,
                                       boolean isActive) {

        return false;
    }

    @Override
    public boolean deleteProduct(int productId) {

        return false;
    }

    @Override
    public boolean productExists(String productName,
                                 String brand) {

        return false;
    }
}