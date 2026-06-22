package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.util.DBConnection;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    private Connection connection;

    private static final String INSERT_VARIANT_SQL = """
            INSERT INTO product_variants (
                product_id,
                size,
                stock_quantity
            ) VALUES (?, ?, ?)
            """;

    private static final String GET_VARIANT_BY_ID_SQL = """
            SELECT * FROM product_variants
            WHERE variant_id = ?
            """;

    private static final String GET_VARIANTS_BY_PRODUCT_SQL = """
            SELECT * FROM product_variants
            WHERE product_id = ?
            """;

    private static final String GET_ALL_VARIANTS_SQL = """
            SELECT * FROM product_variants
            """;

    private static final String GET_VARIANT_BY_PRODUCT_AND_SIZE_SQL = """
            SELECT * FROM product_variants
            WHERE product_id = ?
            AND size = ?
            """;

    private static final String UPDATE_VARIANT_SQL = """
            UPDATE product_variants
            SET size = ?,
                stock_quantity = ?
            WHERE variant_id = ?
            """;

    private static final String UPDATE_STOCK_SQL = """
            UPDATE product_variants
            SET stock_quantity = ?
            WHERE variant_id = ?
            """;

    private static final String DELETE_VARIANT_SQL = """
            DELETE FROM product_variants
            WHERE variant_id = ?
            """;

    private static final String VARIANT_EXISTS_SQL = """
            SELECT * FROM product_variants
            WHERE product_id = ?
            AND size = ?
            """;

    private static final String STOCK_AVAILABLE_SQL = """
            SELECT * FROM product_variants
            WHERE variant_id = ?
            AND stock_quantity >= ?
            """;

    public ProductVariantDAOImpl() {

        connection = DBConnection.getConnection();
    }

    @Override
    public boolean addVariant(ProductVariant variant) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(INSERT_VARIANT_SQL);

            preparedStatement.setInt(1,
                    variant.getProductId());

            preparedStatement.setString(2,
                    variant.getSize());

            preparedStatement.setInt(3,
                    variant.getStockQuantity());

            int rowsAffected =
                    preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @Override
    public ProductVariant getVariantById(int variantId) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(GET_VARIANT_BY_ID_SQL);

            preparedStatement.setInt(1, variantId);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                ProductVariant variant =
                        new ProductVariant();

                variant.setVariantId(
                        resultSet.getInt("variant_id"));

                variant.setProductId(
                        resultSet.getInt("product_id"));

                variant.setSize(
                        resultSet.getString("size"));

                variant.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                return variant;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    @Override
    public ProductVariant getVariantByProductAndSize(int productId,
                                                     String size) {

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(
                            GET_VARIANT_BY_PRODUCT_AND_SIZE_SQL);

            preparedStatement.setInt(1, productId);

            preparedStatement.setString(2, size);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                ProductVariant variant =
                        new ProductVariant();

                variant.setVariantId(
                        resultSet.getInt("variant_id"));

                variant.setProductId(
                        resultSet.getInt("product_id"));

                variant.setSize(
                        resultSet.getString("size"));

                variant.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                return variant;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<ProductVariant> getVariantsByProduct(int productId) {

        List<ProductVariant> variants =
                new ArrayList<>();

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(
                            GET_VARIANTS_BY_PRODUCT_SQL);

            preparedStatement.setInt(1, productId);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while (resultSet.next()) {

                ProductVariant variant =
                        new ProductVariant();

                variant.setVariantId(
                        resultSet.getInt("variant_id"));

                variant.setProductId(
                        resultSet.getInt("product_id"));

                variant.setSize(
                        resultSet.getString("size"));

                variant.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                variants.add(variant);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return variants;
    }

    @Override
    public List<ProductVariant> getAllVariants() {

        List<ProductVariant> variants =
                new ArrayList<>();

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(
                            GET_ALL_VARIANTS_SQL);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while (resultSet.next()) {

                ProductVariant variant =
                        new ProductVariant();

                variant.setVariantId(
                        resultSet.getInt("variant_id"));

                variant.setProductId(
                        resultSet.getInt("product_id"));

                variant.setSize(
                        resultSet.getString("size"));

                variant.setStockQuantity(
                        resultSet.getInt("stock_quantity"));

                variants.add(variant);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return variants;
    }

    @Override
    public boolean updateVariant(ProductVariant variant) {

        return false;
    }

    @Override
    public boolean updateStock(int variantId,
                               int stockQuantity) {

        return false;
    }

    @Override
    public boolean deleteVariant(int variantId) {

        return false;
    }

    @Override
    public boolean variantExists(int productId,
                                 String size) {

        return false;
    }

    @Override
    public boolean isStockAvailable(int variantId,
                                    int quantity) {

        return false;
    }
}