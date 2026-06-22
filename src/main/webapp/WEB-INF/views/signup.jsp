<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Signup | Veloria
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
                Create Account
            </h1>

            <p class="signup-subtitle">

                Join the Veloria luxury experience.

            </p>

            <!-- FORM -->

           <form action="${pageContext.request.contextPath}/signup"
      method="post">

                <!-- NAME -->

                <input type="text"
                       name="fullName"
                       placeholder="Full Name"
                       class="signup-input"
                       required>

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

                    Create Account

                </button>

            </form>

            <p class="login-link">

                Already have an account?

                <a href="${pageContext.request.contextPath}/login">

                    Login

                </a>

            </p>

        </div>

    </div>

</section>

</body>

</html>