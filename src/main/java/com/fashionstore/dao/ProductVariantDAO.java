package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.ProductVariant;

public interface ProductVariantDAO {

    boolean addVariant(ProductVariant variant);

    ProductVariant getVariantById(int variantId);

    ProductVariant getVariantByProductAndSize(int productId,
                                              String size);

    List<ProductVariant> getVariantsByProduct(int productId);

    List<ProductVariant> getAllVariants();

    boolean updateVariant(ProductVariant variant);

    boolean updateStock(int variantId,
                        int stockQuantity);

    boolean deleteVariant(int variantId);

    boolean variantExists(int productId,
                          String size);

    boolean isStockAvailable(int variantId,
                             int quantity);
}