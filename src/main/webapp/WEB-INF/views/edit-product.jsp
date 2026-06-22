<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Edit Product | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/add-product.css">

</head>

<body>

<section class="add-product-section">

    <div class="add-product-box">

        <!-- TOP BUTTONS -->

        <div class="admin-top-buttons">

            <a href="${pageContext.request.contextPath}/manage-products"
               class="top-btn">

                ← Manage Products

            </a>

            <a href="${pageContext.request.contextPath}/admin-dashboard"
               class="top-btn">

                Dashboard

            </a>

        </div>

        <h1 class="add-product-title">

            Edit Product

        </h1>

        <form action="${pageContext.request.contextPath}/edit-product"
              method="post">

            <!-- PRODUCT ID -->

            <input type="hidden"
                   name="productId"
                   value="${productId}">

            <!-- CATEGORY -->

            <select name="categoryId"
                    class="product-input"
                    required>

                <option value="1"
                    ${categoryId == 1 ? 'selected' : ''}>

                    Men

                </option>

                <option value="2"
                    ${categoryId == 2 ? 'selected' : ''}>

                    Women

                </option>

                <option value="3"
                    ${categoryId == 3 ? 'selected' : ''}>

                    Footwear

                </option>

                <option value="4"
                    ${categoryId == 4 ? 'selected' : ''}>

                    Accessories

                </option>

            </select>

            <!-- PRODUCT NAME -->

            <input type="text"
                   name="productName"
                   value="${productName}"
                   class="product-input"
                   required>

            <!-- BRAND -->

            <input type="text"
                   name="brand"
                   value="${brand}"
                   class="product-input"
                   required>

            <!-- PRICE -->

            <input type="number"
                   step="0.01"
                   name="price"
                   value="${price}"
                   class="product-input"
                   required>

            <!-- STOCK -->

            <input type="number"
                   name="stockQuantity"
                   value="${stockQuantity}"
                   class="product-input"
                   required>

            <!-- IMAGE URL -->

            <input type="text"
                   name="imageUrl"
                   value="${imageUrl}"
                   class="product-input"
                   required>

            <!-- DESCRIPTION -->

            <textarea name="description"
                      class="product-textarea"
                      required>${description}</textarea>

            <!-- BUTTON -->

            <button type="submit"
                    class="add-product-btn">

                Update Product

            </button>

        </form>

    </div>

</section>

</body>

</html>