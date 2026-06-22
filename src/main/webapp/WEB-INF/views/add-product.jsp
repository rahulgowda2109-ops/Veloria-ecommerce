<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Add Product | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/add-product.css">

</head>

<body>

<section class="add-product-section">

    <div class="add-product-box">

        <h1 class="add-product-title">

            Add Product

        </h1>

        <form action="${pageContext.request.contextPath}/add-product"
              method="post">

            <!-- CATEGORY -->

            <select name="categoryId"
                    class="product-input"
                    required>

                <option value="">
                    Select Category
                </option>

                <option value="1">
                    Men
                </option>

                <option value="2">
                    Women
                </option>

                <option value="3">
                    Footwear
                </option>

                <option value="4">
                    Accessories
                </option>

            </select>

            <!-- PRODUCT NAME -->

            <input type="text"
                   name="productName"
                   placeholder="Product Name"
                   class="product-input"
                   required>

            <!-- BRAND -->

            <input type="text"
                   name="brand"
                   placeholder="Brand Name"
                   class="product-input"
                   required>

            <!-- PRICE -->

            <input type="number"
                   step="0.01"
                   name="price"
                   placeholder="Price"
                   class="product-input"
                   required>

            <!-- STOCK -->

            <input type="number"
                   name="stockQuantity"
                   placeholder="Stock Quantity"
                   class="product-input"
                   required>

            <!-- IMAGE URL -->

            <input type="text"
                   name="imageUrl"
                   placeholder="Image URL"
                   class="product-input"
                   required>

            <!-- DESCRIPTION -->

            <textarea name="description"
                      placeholder="Product Description"
                      class="product-textarea"
                      required></textarea>

            <!-- BUTTON -->

            <button type="submit"
                    class="add-product-btn">

                Add Product

            </button>

        </form>

    </div>

</section>

</body>

</html>