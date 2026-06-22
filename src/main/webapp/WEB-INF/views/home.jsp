<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Veloria | Premium Fashion
    </title>

    <!-- GLOBAL CSS -->

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- HOME CSS -->

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/home.css">

</head>

<body>

<!-- NAVBAR -->

<jsp:include page="partials/navbar.jsp" />

<!-- HERO SECTION -->

<section class="hero">

    <div class="hero-content">

        <p class="hero-subtitle">
            LUXURY FASHION COLLECTION
        </p>

        <h1 class="hero-title">
            Elevate Your Style
            With Premium Fashion
        </h1>

        <p class="hero-description">

            Discover curated fashion collections
            crafted for modern elegance,
            timeless confidence,
            and everyday luxury.

        </p>

        <a href="${pageContext.request.contextPath}/products"
           class="hero-btn">

            Shop Now

        </a>

    </div>

</section>

<!-- CATEGORY SECTION -->

<section class="categories-section">

    <div class="container">

        <h2 class="section-title">
            Shop By Categories
        </h2>

        <div class="categories-grid">

            <!-- MEN -->

            <a href="${pageContext.request.contextPath}/products?category=Men"
               class="category-link">

                <div class="category-card">

                    <h3>
                        Men
                    </h3>

                    <p>
                        Mens Fashion Collection
                    </p>

                </div>

            </a>

            <!-- WOMEN -->

            <a href="${pageContext.request.contextPath}/products?category=Women"
               class="category-link">

                <div class="category-card">

                    <h3>
                        Women
                    </h3>

                    <p>
                        Womens Fashion 
                    </p>

                </div>

            </a>

            <!-- FOOTWEAR -->

            <a href="${pageContext.request.contextPath}/products?category=Footwear"
               class="category-link">

                <div class="category-card">

                    <h3>
                        Footwear
                    </h3>

                    <p>
                        Shoes and Sneakers
                    </p>

                </div>

            </a>

            <!-- ACCESSORIES -->

            <a href="${pageContext.request.contextPath}/products?category=Accessories"
               class="category-link">

                <div class="category-card">

                    <h3>
                        Accessories
                    </h3>

                    <p>
                        Fashion Accessories
                    </p>

                </div>

            </a>

        </div>

    </div>

</section>

<!-- PRODUCT SECTION -->

<section class="products-section">

    <div class="container">

        <h2 class="section-title">
            Featured Products
        </h2>

        <div class="products-grid">

            <c:forEach var="product"
                       items="${products}">

                <div class="product-card">

                    <img src="${product.imageUrl}"
                         alt="${product.productName}"
                         class="product-image">

                    <div class="product-info">

                        <p class="product-brand">
                            ${product.brand}
                        </p>

                        <h3 class="product-name">
                            ${product.productName}
                        </h3>

                        <p class="product-price">
                            ₹ ${product.price}
                        </p>

                    </div>

                </div>

            </c:forEach>

        </div>

    </div>

</section>

<!-- FOOTER -->

<jsp:include page="partials/footer.jsp" />

</body>

</html>