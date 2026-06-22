<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Manage Users | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/manage-users.css">

</head>

<body>

<section class="manage-users-section">

    <div class="container">

        <!-- TOP BUTTON -->

        <div class="admin-top-buttons">

            <a href="${pageContext.request.contextPath}/admin-dashboard"
               class="top-btn">

                ← Dashboard

            </a>

        </div>

        <h1 class="manage-users-title">

            Registered Users

        </h1>

        <div class="users-container">

            <c:forEach var="user"
                       items="${users}">

                <div class="user-card">

                    <div class="user-details">

                        <h2>

                            ${user[1]}

                        </h2>

                        <p>

                            ${user[2]}

                        </p>

                        <span>

                            Joined:
                            ${user[3]}

                        </span>

                    </div>

                </div>

            </c:forEach>

        </div>

    </div>

</section>

</body>

</html>