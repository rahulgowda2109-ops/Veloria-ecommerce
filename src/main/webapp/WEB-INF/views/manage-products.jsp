<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Manage Products | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/manage-products.css">

</head>

<body>

<section class="manage-products-section">

    <div class="container">

        <!-- TOP BUTTONS -->

        <div class="admin-top-buttons">

            <a href="${pageContext.request.contextPath}/admin-dashboard"
               class="top-btn">

                ← Dashboard

            </a>

            <a href="${pageContext.request.contextPath}/add-product"
               class="top-btn">

                + Add Product

            </a>

        </div>

        <h1 class="manage-title">

            Manage Products

        </h1>

        <div class="manage-products-container">

            <c:forEach var="product"
                       items="${products}">

                <div class="manage-card">

                    <img src="${product[4]}"
                         alt="${product[1]}"
                         class="manage-image">

                    <div class="manage-details">

                        <h2>

                            ${product[1]}

                        </h2>

                        <p>

                            ${product[2]}

                        </p>

                        <p>

                            ₹ ${product[3]}

                        </p>

                    </div>

                    <div class="manage-buttons">

                        <a href="${pageContext.request.contextPath}/edit-product?id=${product[0]}"
                           class="edit-btn">

                            Edit

                        </a>

                        <a href="${pageContext.request.contextPath}/delete-product?id=${product[0]}"
                           class="delete-btn">

                            Delete

                        </a>

                    </div>

                </div>

            </c:forEach>

        </div>

    </div>

</section>

</body>

</html>