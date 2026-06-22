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

    <!-- TOP BUTTON -->

    <div class="admin-top-buttons">

        <a href="${pageContext.request.contextPath}/admin-dashboard"
           class="top-btn">

            ← Dashboard

        </a>

    </div>

    <h1 class="admin-orders-title">

        Customer Orders

    </h1>

    <div class="admin-orders-container">

        <!-- EMPTY -->

        <c:if test="${empty orders}">

            <h2 style="text-align:center; color:#d97cff;">

                No Orders Found

            </h2>

        </c:if>

        <!-- ORDERS -->

        <c:forEach var="order"
                   items="${orders}">

            <div class="admin-order-card">

                <!-- IMAGE -->

                <img src="${order[2]}"
                     class="admin-order-image">

                <!-- DETAILS -->

                <div class="admin-order-details">

                    <h2>

                        ${order[1]}

                    </h2>

                    <p>

                        Quantity:
                        ${order[3]}

                    </p>

                    <p>

                        Price:
                        ₹ ${order[4]}

                    </p>

                    <p class="admin-order-date">

                        ${order[5]}

                    </p>

                </div>

                <!-- STATUS UPDATE -->

                <div class="admin-order-status-box">

                    <p class="current-status">

                        ${order[6]}

                    </p>

                    <form action="${pageContext.request.contextPath}/admin-orders"
                          method="post">

                        <input type="hidden"
                               name="orderId"
                               value="${order[0]}">

                        <select name="status"
                                class="status-select">

                            <option value="PLACED">

                                PLACED

                            </option>

                            <option value="PROCESSING">

                                PROCESSING

                            </option>

                            <option value="SHIPPED">

                                SHIPPED

                            </option>

                            <option value="DELIVERED">

                                DELIVERED

                            </option>

                        </select>

                        <button type="submit"
                                class="update-status-btn">

                            Update

                        </button>

                    </form>

                </div>

            </div>

        </c:forEach>

    </div>

</section>

</body>

</html>