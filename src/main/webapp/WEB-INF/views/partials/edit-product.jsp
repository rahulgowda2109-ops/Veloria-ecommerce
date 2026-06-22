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

        <h1 class="add-product-title">

            Edit Product

        </h1>

        <form action="${pageContext.request.contextPath}/edit-product"
              method="post">

            <input type="hidden"
                   name="productId"
                   value="${productId}">

            <input type="text"
                   name="productName"
                   value="${productName}"
                   class="product-input"
                   required>

            <input type="text"
                   name="brand"
                   value="${brand}"
                   class="product-input"
                   required>

            <input type="number"
                   step="0.01"
                   name="price"
                   value="${price}"
                   class="product-input"
                   required>

            <input type="text"
                   name="imageUrl"
                   value="${imageUrl}"
                   class="product-input"
                   required>

            <textarea name="description"
                      class="product-textarea"
                      required>${description}</textarea>

            <button type="submit"
                    class="add-product-btn">

                Update Product

            </button>

        </form>

    </div>

</section>

</body>

</html>