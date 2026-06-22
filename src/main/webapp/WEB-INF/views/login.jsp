<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Login | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/signup.css">

</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="signup-section">

    <div class="signup-container">

        <div class="signup-box">

            <h1 class="signup-title">
                Welcome Back
            </h1>

            <p class="signup-subtitle">

                Login to continue shopping.

            </p>

            <!-- ERROR MESSAGE -->

            <c:if test="${not empty error}">

                <p class="login-error">

                    ${error}

                </p>

            </c:if>

            <!-- FORM -->

            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <!-- EMAIL -->

                <input type="email"
                       name="email"
                       placeholder="Email Address"
                       class="signup-input"
                       required>

                <!-- PASSWORD -->

                <input type="password"
                       name="password"
                       placeholder="Password"
                       class="signup-input"
                       required>

                <!-- BUTTON -->

                <button type="submit"
                        class="signup-btn">

                    Login

                </button>

            </form>

            <p class="login-link">

                Don’t have an account?

                <a href="${pageContext.request.contextPath}/signup">

                    Signup

                </a>

            </p>

        </div>

    </div>

</section>

</body>

</html>