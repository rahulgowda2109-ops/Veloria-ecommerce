<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Product Details | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          type="text/css"
          href="${pageContext.request.contextPath}/assets/css/product-details.css?v=2">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="product-details-section">

    <div class="product-details-container">

        <!-- IMAGE -->

        <div class="product-image-container">

            <img src="${product.imageUrl}"
                 alt="${product.productName}"
                 class="product-image">

        </div>

        <!-- DETAILS -->

        <div class="product-details">

            <h1 class="product-name">

                ${product.productName}

            </h1>

            <p class="product-brand">

                ${product.brand}

            </p>

            <h2 class="product-price">

                ₹ ${product.price}

            </h2>

            <p class="product-description">

                ${product.description}

            </p>

            <!-- SIZE -->

            <div class="size-section">

                <h3 class="section-title">

                    Select Size

                </h3>

                <div class="sizes">

                    <button type="button"
                            class="size-btn"
                            onclick="selectSize(this)">

                        S

                    </button>

                    <button type="button"
                            class="size-btn active"
                            onclick="selectSize(this)">

                        M

                    </button>

                    <button type="button"
                            class="size-btn"
                            onclick="selectSize(this)">

                        L

                    </button>

                </div>

            </div>

            <!-- QUANTITY -->

            <div class="quantity-section">

                <h3 class="section-title">

                    Quantity

                </h3>

                <div class="quantity-box">

                    <button type="button"
                            class="qty-btn"
                            onclick="decreaseQty()">

                        -

                    </button>

                    <input type="text"
                           value="1"
                           id="quantity"
                           name="quantity"
                           class="qty-input"
                           readonly>

                    <button type="button"
                            class="qty-btn"
                            onclick="increaseQty()">

                        +

                    </button>

                </div>

            </div>

            <!-- STOCK -->

            <p class="available-quantity">

                Available Quantity:
                ${product.stockQuantity}

            </p>

            <!-- ADD TO CART -->

            <form action="${pageContext.request.contextPath}/add-to-cart"
                  method="post">

                <input type="hidden"
                       name="productId"
                       value="${product.productId}">

                <input type="hidden"
                       id="cartQuantity"
                       name="quantity"
                       value="1">

                <button type="submit"
                        class="add-cart-btn">

                    Add To Cart

                </button>

            </form>

        </div>

    </div>

</section>

<!-- JAVASCRIPT -->

<script>

    function selectSize(button){

        let buttons =
                document.querySelectorAll(".size-btn");

        buttons.forEach(btn => {

            btn.classList.remove("active");

        });

        button.classList.add("active");
    }

    function increaseQty(){

        let qtyInput =
                document.getElementById("quantity");

        let hiddenQty =
                document.getElementById("cartQuantity");

        let current =
                parseInt(qtyInput.value);

        qtyInput.value = current + 1;

        hiddenQty.value = current + 1;
    }

    function decreaseQty(){

        let qtyInput =
                document.getElementById("quantity");

        let hiddenQty =
                document.getElementById("cartQuantity");

        let current =
                parseInt(qtyInput.value);

        if(current > 1){

            qtyInput.value = current - 1;

            hiddenQty.value = current - 1;
        }
    }

</script>

</body>

</html>