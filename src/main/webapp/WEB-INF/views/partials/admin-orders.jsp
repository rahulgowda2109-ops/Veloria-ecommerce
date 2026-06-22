<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Admin Orders | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-orders.css">

</head>

<body>

<section class="admin-orders-section">

    <div class="container">

        <h1 class="admin-orders-title">

            Customer Orders

        </h1>

        <div class="admin-orders-container">

            <c:forEach var="order"
                       items="${orders}">

                <div class="admin-order-card">

                    <img src="${order[1]}"
                         alt="${order[0]}"
                         class="admin-order-image">

                    <div class="admin-order-details">

                        <h2>

                            ${order[0]}

                        </h2>

                        <p>

                            Quantity:
                            ${order[2]}

                        </p>

                        <p>

                            Price:
                            ₹ ${order[3]}

                        </p>

                        <p class="admin-order-date">

                            ${order[4]}

                        </p>

                    </div>

                    <div class="admin-order-status">

                        PLACED

                    </div>

                </div>

            </c:forEach>

        </div>

    </div>

</section>

</body>

</html>