<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Payment Page | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/checkout.css">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="checkout-section">

    <div class="container">

        <h1 class="checkout-title">

            Payment Page

        </h1>

        <div class="checkout-container">

            <!-- PAYMENT FORM -->

            <div class="checkout-form">

                <h2>

                    Payment Details

                </h2>

                <form method="post"
                      action="${pageContext.request.contextPath}/checkout">

                    <!-- PAYMENT METHOD -->

                    <div class="payment-method-box">

                        <label class="payment-option">

                            <input type="radio"
                                   name="paymentMethod"
                                   value="PREPAID"
                                   checked
                                   onclick="togglePaymentFields()">

                            Card Payment

                        </label>

                        <label class="payment-option">

                            <input type="radio"
                                   name="paymentMethod"
                                   value="COD"
                                   onclick="togglePaymentFields()">

                            Cash On Delivery

                        </label>

                    </div>

                    <!-- CARD PAYMENT FIELDS -->

                    <div id="cardFields">

                        <!-- NAME -->

                        <input type="text"
                               name="fullName"
                               placeholder="Card Holder Name"
                               class="checkout-input">

                        <!-- CARD NUMBER -->

                        <input type="text"
                               name="cardNumber"
                               placeholder="Card Number"
                               maxlength="16"
                               class="checkout-input">

                        <!-- EXPIRY -->

                        <input type="text"
                               name="expiry"
                               placeholder="MM/YY"
                               class="checkout-input">

                        <!-- CVV -->

                        <input type="password"
                               name="cvv"
                               placeholder="CVV"
                               maxlength="3"
                               class="checkout-input">

                        <!-- ADDRESS -->

                        <textarea name="address"
                                  placeholder="Billing Address"
                                  class="checkout-textarea"></textarea>

                    </div>

                    <!-- COD FIELDS -->

                    <div id="codFields"
                         style="display:none;">

                        <input type="text"
                               name="codName"
                               placeholder="Full Name"
                               class="checkout-input">

                        <input type="text"
                               name="codPhone"
                               placeholder="Phone Number"
                               class="checkout-input">

                        <textarea name="codAddress"
                                  placeholder="Delivery Address"
                                  class="checkout-textarea"></textarea>

                    </div>

                    <!-- BUTTON -->

                    <button type="submit"
                            class="place-order-btn">

                        Complete Order

                    </button>

                </form>

            </div>

            <!-- SUMMARY -->

            <div class="checkout-summary">

                <h2>

                    Payment Summary

                </h2>

                <div class="summary-row">

                    <span>

                        Subtotal

                    </span>

                    <span>

                        ₹ ${total}

                    </span>

                </div>

                <div class="summary-row">

                    <span>

                        Shipping

                    </span>

                    <span>

                        FREE

                    </span>

                </div>

                <div class="summary-row total-row">

                    <span>

                        Total

                    </span>

                    <span>

                        ₹ ${total}

                    </span>

                </div>

                <div class="secure-box">

                    🔒 256-bit Secure Payment Gateway

                </div>

            </div>

        </div>

    </div>

</section>

<jsp:include page="partials/footer.jsp" />

<script>

function togglePaymentFields() {

    const paymentMethod =
        document.querySelector(
            'input[name="paymentMethod"]:checked'
        ).value;

    const cardFields =
        document.getElementById("cardFields");

    const codFields =
        document.getElementById("codFields");

    if(paymentMethod === "COD") {

        cardFields.style.display = "none";

        codFields.style.display = "block";

    } else {

        cardFields.style.display = "block";

        codFields.style.display = "none";
    }
}

</script>

</body>

</html>