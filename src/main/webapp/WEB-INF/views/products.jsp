<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Products | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/products.css">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="products-section">

    <div class="container">

        <h1 class="products-title">

            Luxury Collection

        </h1>

        <div class="products-grid">

            <c:forEach var="product"
                       items="${products}">

                <div class="product-card">

                    <!-- IMAGE -->

                    <img src="${product.imageUrl}"
                         alt="${product.productName}"
                         class="product-image">

                    <!-- INFO -->

                    <div class="product-info">

                        <h2 class="product-name">

                            ${product.productName}

                        </h2>

                        <p class="product-brand">

                            ${product.brand}

                        </p>

                        <p class="product-price">

                            ₹ ${product.price}

                        </p>

                        <p class="product-stock">

                            Stock:
                            ${product.stockQuantity}

                        </p>

                        <!-- BUTTONS -->

                        <div class="product-buttons">

                            <a href="${pageContext.request.contextPath}/product-details?id=${product.productId}"
                               class="view-btn">

                                View Product

                            </a>

                            <button class="quick-btn"

                                    onclick="openModal(
                                    '${product.imageUrl}',
                                    '${product.productName}',
                                    '${product.brand}',
                                    '${product.price}',
                                    '${product.stockQuantity}'
                                    )">

                                Quick View

                            </button>

                        </div>

                    </div>

                </div>

            </c:forEach>

        </div>

    </div>

</section>

<!-- QUICK VIEW MODAL -->

<div class="quick-modal"
     id="quickModal">

    <div class="quick-modal-content">

        <!-- CLOSE -->

        <span class="close-modal"
              onclick="closeModal()">

            ×

        </span>

        <!-- IMAGE -->

        <img id="modalImage"
             class="modal-image">

        <!-- DETAILS -->

        <div class="modal-details">

            <h2 id="modalName"></h2>

            <p id="modalBrand"></p>

            <h3 id="modalPrice"></h3>

            <p id="modalStock"></p>

        </div>

    </div>

</div>

<!-- SCRIPT -->

<script>

    function openModal(image,
                       name,
                       brand,
                       price,
                       stock){

        document.getElementById("quickModal")
                .style.display = "flex";

        document.getElementById("modalImage")
                .src = image;

        document.getElementById("modalName")
                .innerText = name;

        document.getElementById("modalBrand")
                .innerText = brand;

        document.getElementById("modalPrice")
                .innerText = "₹ " + price;

        document.getElementById("modalStock")
                .innerText = "Stock: " + stock;
    }

    function closeModal(){

        document.getElementById("quickModal")
                .style.display = "none";
    }

    window.onclick = function(event){

        const modal =
                document.getElementById("quickModal");

        if(event.target === modal){

            modal.style.display = "none";
        }
    }

</script>

</body>

</html>