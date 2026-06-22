<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<header class="navbar">

    <div class="container navbar-container">

        <!-- LOGO -->

        <div class="logo">

            <a href="${pageContext.request.contextPath}/home">

                VELORIA

            </a>

        </div>

        <!-- SEARCH BAR -->

        <form class="search-bar"
              action="${pageContext.request.contextPath}/products"
              method="get">

            <input type="text"
                   name="keyword"
                   placeholder="Search fashion products">

            <button type="submit">

                Search

            </button>

        </form>

        <!-- NAV LINKS -->

        <nav class="nav-links">

            <a href="${pageContext.request.contextPath}/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/products">
                Products
            </a>

            <a href="${pageContext.request.contextPath}/cart">
                Cart
            </a>

            <a href="${pageContext.request.contextPath}/my-orders">
                My Orders
            </a>

            <!-- IF USER LOGGED IN -->

            <c:if test="${not empty sessionScope.userName}">

                <span class="user-name">

                    Hi, ${sessionScope.userName}

                </span>

                <a href="${pageContext.request.contextPath}/logout">
                    Logout
                </a>

            </c:if>

            <!-- IF USER NOT LOGGED IN -->

            <c:if test="${empty sessionScope.userName}">

                <a href="${pageContext.request.contextPath}/login">
                    Login
                </a>

            </c:if>

        </nav>

    </div>

</header>