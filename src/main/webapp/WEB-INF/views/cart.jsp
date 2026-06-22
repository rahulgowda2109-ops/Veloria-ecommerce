<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Cart | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/cart.css">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="cart-section">

    <div class="cart-container">

        <h1 class="cart-title">

            Shopping Cart

        </h1>

        <!-- EMPTY CART -->

        <c:if test="${empty cartProducts}">

            <div class="empty-cart-box">

                <h2 class="empty-cart-title">

                    Your Cart Is Empty

                </h2>

                <p class="empty-cart-text">

                    Explore luxury fashion collections
                    and add your favorite products.

                </p>

                <a href="${pageContext.request.contextPath}/products"
                   class="shop-btn">

                    Continue Shopping

                </a>

            </div>

        </c:if>

        <!-- CART PRODUCTS -->

        <c:if test="${not empty cartProducts}">

            <div class="cart-grid">

                <c:forEach var="product"
                           items="${cartProducts}">

                    <div class="cart-card">

                        <!-- IMAGE -->

                        <img src="${product.imageUrl}"
                             alt="${product.productName}"
                             class="cart-image">

                        <!-- DETAILS -->

                        <div class="cart-details">

                            <h2 class="cart-product-name">

                                ${product.productName}

                            </h2>

                            <p class="cart-brand">

                                ${product.brand}

                            </p>

                            <p class="cart-price">

                                ₹ ${product.price}

                            </p>

                            <p class="cart-quantity">

                                Quantity:
                                ${product.stockQuantity}

                            </p>
<form action="${pageContext.request.contextPath}/remove-from-cart"
      method="post">

    <input type="hidden"
           name="productId"
           value="${product.productId}">

    <button type="submit"
            class="remove-btn">

        Remove

    </button>

</form>
                        </div>

                    </div>

                </c:forEach>

            </div>

            <!-- CHECKOUT -->

            <div class="cart-bottom">

                <a href="${pageContext.request.contextPath}/checkout"
                   class="checkout-btn">

                    Proceed To Checkout

                </a>

            </div>

        </c:if>

    </div>

</section>

</body>

</html>