<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Admin Login | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-login.css">

</head>

<body>

<section class="admin-login-section">

    <div class="admin-login-box">

        <h1 class="admin-title">

            Admin Panel

        </h1>

        <p class="admin-subtitle">

            Login to manage Veloria store.

        </p>

        <!-- ERROR -->

        <%
            String error =
                    (String) request.getAttribute("error");

            if(error != null){
        %>

            <p class="admin-error">

                <%= error %>

            </p>

        <%
            }
        %>

        <!-- FORM -->

        <form action="${pageContext.request.contextPath}/admin-login"
              method="post">

            <input type="text"
                   name="username"
                   placeholder="Admin Username"
                   class="admin-input"
                   required>

            <input type="password"
                   name="password"
                   placeholder="Admin Password"
                   class="admin-input"
                   required>

            <button type="submit"
                    class="admin-btn">

                Login

            </button>

        </form>

    </div>

</section>

</body>

</html>