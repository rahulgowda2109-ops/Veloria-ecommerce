package com.fashionstore.util;

import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;

public class TestProductDAO {

    public static void main(String[] args) {

        CategoryDAO categoryDAO =
                new CategoryDAOImpl();

        ProductDAO productDAO =
                new ProductDAOImpl();

        System.out.println("\n========== CATEGORY TEST ==========\n");

        List<Category> categories =
                categoryDAO.getAllCategories();

        for (Category category : categories) {

            System.out.println(
                    category.getCategoryId()
                    + " | "
                    + category.getCategoryName()
                    + " | "
                    + category.getDescription()
            );
        }

        System.out.println("\n========== PRODUCT TEST ==========\n");

        List<Product> products =
                productDAO.getAllProducts();

        for (Product product : products) {

            System.out.println(
                    product.getProductId()
                    + " | "
                    + product.getProductName()
                    + " | "
                    + product.getBrand()
                    + " | "
                    + product.getPrice()
            );
        }

        System.out.println(
                "\n========== PRODUCT BY CATEGORY TEST ==========\n"
        );

        List<Product> menProducts =
                productDAO.getProductsByCategory(1);

        for (Product product : menProducts) {

            System.out.println(
                    product.getProductId()
                    + " | "
                    + product.getProductName()
                    + " | "
                    + product.getBrand()
                    + " | "
                    + product.getPrice()
            );
        }
    }
}