<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        My Orders | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/orders.css">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="orders-section">

    <h1 class="orders-title">

        My Orders

    </h1>

    <div class="orders-container">

        <c:if test="${empty orders}">

            <h2 class="empty-orders">

                No Orders Yet

            </h2>

        </c:if>

        <c:forEach var="order"
                   items="${orders}">

            <div class="order-card">

                <div class="order-image-container">

                    <img src="${order[1]}"
                         class="order-image">

                </div>

                <div class="order-details">

                    <div class="order-top">

                        <span class="order-status">

                            ${order[5]}

                        </span>

                    </div>

                    <h2 class="order-product">

                        ${order[0]}

                    </h2>

                    <p class="order-info">

                        Quantity:
                        ${order[2]}

                    </p>

                    <p class="order-info">

                        Price:
                        ₹ ${order[3]}

                    </p>

                    <p class="order-date">

                        ${order[4]}

                    </p>

                </div>

            </div>

        </c:forEach>

    </div>

</section>

</body>

</html>