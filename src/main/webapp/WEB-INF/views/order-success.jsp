<%@ page contentType="text/html;charset=UTF-8"
         language="java" %>

<!DOCTYPE html>

<html>

<head>

    <title>
        Order Success | Veloria
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <style>

        .success-section{

            min-height:100vh;

            background:#02140d;

            display:flex;

            justify-content:center;

            align-items:center;

            padding:40px;
        }

        .success-box{

            width:100%;

            max-width:760px;

            background:rgba(255,255,255,0.04);

            border:1px solid rgba(255,255,255,0.08);

            border-radius:40px;

            padding:90px 70px;

            text-align:center;

            color:white;

            animation:fadeIn 0.8s ease;
        }

        /* ICON */

        .success-icon{

            width:130px;

            height:130px;

            margin:0 auto 40px;

            border-radius:50%;

            background:linear-gradient(
                    135deg,
                    #d97cff,
                    #8f5cff);

            display:flex;

            align-items:center;

            justify-content:center;

            font-size:64px;

            font-weight:900;

            animation:pop 0.6s ease;
        }

        .success-title{

            font-size:68px;

            margin-bottom:25px;

            font-weight:800;
        }

        .success-text{

            font-size:24px;

            color:#d7d7d7;

            line-height:1.8;

            margin-bottom:55px;
        }

        /* BUTTONS */

        .success-buttons{

            display:flex;

            justify-content:center;

            gap:25px;

            flex-wrap:wrap;
        }

        .success-btn{

            display:inline-flex;

            align-items:center;

            justify-content:center;

            text-decoration:none;

            width:260px;

            height:70px;

            border-radius:50px;

            background:linear-gradient(
                    135deg,
                    #d97cff,
                    #8f5cff);

            color:white;

            font-size:20px;

            font-weight:700;

            transition:0.3s;
        }

        .success-btn:hover{

            transform:translateY(-4px);

            opacity:0.95;
        }

        .secondary-btn{

            background:#102419;

            border:1px solid rgba(255,255,255,0.08);
        }

        /* ANIMATIONS */

        @keyframes pop{

            0%{

                transform:scale(0.4);

                opacity:0;
            }

            100%{

                transform:scale(1);

                opacity:1;
            }
        }

        @keyframes fadeIn{

            from{

                opacity:0;

                transform:translateY(40px);
            }

            to{

                opacity:1;

                transform:translateY(0);
            }
        }

    </style>

</head>

<body>

<section class="success-section">

    <div class="success-box">

        <!-- ICON -->

        <div class="success-icon">

            ✓

        </div>

        <!-- TITLE -->

        <h1 class="success-title">

            Order Confirmed

        </h1>

        <!-- TEXT -->

        <p class="success-text">

            Your luxury order has been placed successfully.
            Thank you for shopping with Veloria.

        </p>

        <!-- BUTTONS -->

        <div class="success-buttons">

            <a href="${pageContext.request.contextPath}/products"
               class="success-btn">

                Continue Shopping

            </a>

            <a href="${pageContext.request.contextPath}/my-orders"
               class="success-btn secondary-btn">

                View My Orders

            </a>

        </div>

    </div>

</section>

</body>

</html>