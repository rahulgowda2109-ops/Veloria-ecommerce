package com.fashionstore.dao;

import java.math.BigDecimal;
import java.util.List;

import com.fashionstore.model.Product;

public interface ProductDAO {

    boolean addProduct(Product product);

    Product getProductById(int productId);

    List<Product> getAllProducts();

    List<Product> getAllActiveProducts();

    List<Product> getProductsByCategory(int categoryId);

    List<Product> getProductsByBrand(String brand);

    List<Product> searchProducts(String keyword);

    List<Product> getProductsByPriceRange(BigDecimal minPrice,
                                          BigDecimal maxPrice);

    List<Product> sortProductsByPrice(String order);

    List<Product> filterProducts(int categoryId,
                                 String brand);

    List<Product> getLatestProducts(int limit);

    List<Product> getRelatedProducts(int categoryId,
                                     int productId);

    boolean updateProduct(Product product);

    boolean updateProductStatus(int productId,
                                boolean isActive);

    boolean deleteProduct(int productId);

    boolean productExists(String productName,
                          String brand);
}