<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Admin Dashboard | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-dashboard.css">

</head>

<body>

<section class="admin-dashboard">

    <div class="dashboard-container">

        <h1 class="dashboard-title">

            Veloria Admin Analytics

        </h1>

        <!-- ANALYTICS -->

        <div class="analytics-grid">

            <div class="analytics-card">

                <h2>${totalProducts}</h2>

                <p>Total Products</p>

            </div>

            <div class="analytics-card">

                <h2>${totalUsers}</h2>

                <p>Registered Users</p>

            </div>

            <div class="analytics-card">

                <h2>${totalOrders}</h2>

                <p>Total Orders</p>

            </div>

            <div class="analytics-card">

                <h2>₹ ${totalRevenue}</h2>

                <p>Total Revenue</p>

            </div>

        </div>

        <!-- SALES CHART -->

        <div class="sales-chart-box">

            <h2 class="chart-title">

                Revenue Overview

            </h2>

            <div class="chart-bars">

                <!-- JAN -->

                <div class="chart-item">

                    <div class="chart-bar"
                         style="height:140px;">

                        <span class="chart-value">

                            ₹ 8K

                        </span>

                    </div>

                    <p class="chart-label">

                        Jan

                    </p>

                </div>

                <!-- FEB -->

                <div class="chart-item">

                    <div class="chart-bar"
                         style="height:220px;">

                        <span class="chart-value">

                            ₹ 14K

                        </span>

                    </div>

                    <p class="chart-label">

                        Feb

                    </p>

                </div>

                <!-- MAR -->

                <div class="chart-item">

                    <div class="chart-bar"
                         style="height:180px;">

                        <span class="chart-value">

                            ₹ 11K

                        </span>

                    </div>

                    <p class="chart-label">

                        Mar

                    </p>

                </div>

                <!-- APR -->

                <div class="chart-item">

                    <div class="chart-bar"
                         style="height:260px;">

                        <span class="chart-value">

                            ₹ 18K

                        </span>

                    </div>

                    <p class="chart-label">

                        Apr

                    </p>

                </div>

                <!-- MAY -->

                <div class="chart-item">

                    <div class="chart-bar"
                         style="height:210px;">

                        <span class="chart-value">

                            ₹ 13K

                        </span>

                    </div>

                    <p class="chart-label">

                        May

                    </p>

                </div>

            </div>

        </div>

        <!-- RECENT ORDERS -->

        <div class="recent-orders-box">

            <h2 class="recent-orders-title">

                Recent Orders

            </h2>

            <div class="recent-orders-table">

                <div class="table-head">

                    <span>Order</span>

                    <span>Status</span>

                    <span>Amount</span>

                </div>

                <c:forEach var="recentOrder"
                           items="${recentOrders}">

                    <div class="table-row">

                        <span>

                            #${recentOrder[0]}

                        </span>

                        <span class="status-badge">

                            ${recentOrder[1]}

                        </span>

                        <span>

                            ₹ ${recentOrder[2]}

                        </span>

                    </div>

                </c:forEach>

            </div>

        </div>

        <!-- ACTIONS -->

        <div class="dashboard-grid">

            <a href="${pageContext.request.contextPath}/add-product"
               class="dashboard-card">

                Add Product

            </a>

            <a href="${pageContext.request.contextPath}/manage-products"
               class="dashboard-card">

                Manage Products

            </a>

            <a href="${pageContext.request.contextPath}/admin-orders"
               class="dashboard-card">

                View Orders

            </a>

            <a href="${pageContext.request.contextPath}/manage-users"
               class="dashboard-card">

                User Data

            </a>

        </div>

    </div>

</section>

</body>

</html>