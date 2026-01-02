<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Confirmation</title>

    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            background: #f4f4f4;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 450px;
            margin: 70px auto;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            text-align: center;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }

        .success-icon {
            font-size: 70px;
            color: #4BB543;
            margin-bottom: 15px;
        }

        h2 {
            color: #333;
            margin-bottom: 10px;
        }

        p {
            color: #555;
            font-size: 16px;
            margin-bottom: 20px;
        }

        .order-box {
            background: #f7f7f7;
            padding: 15px;
            border-radius: 8px;
            border-left: 4px solid #4BB543;
            text-align: left;
            margin-bottom: 25px;
        }

        .order-box p {
            margin: 8px 0;
        }

        .btn {
            display: inline-block;
            padding: 12px 20px;
            background: #4A90E2;
            color: white;
            border-radius: 6px;
            text-decoration: none;
            font-size: 16px;
            transition: 0.3s;
        }

        .btn:hover {
            background: #357AC8;
        }
    </style>

</head>
<body>

    <div class="container">
        <div class="success-icon">✔</div>

        <h2>Order Confirmed!</h2>
        <p>Thank you for your purchase. Your order has been placed successfully.</p>

        <div class="order-box">
            <p><strong>Order ID:</strong> #ORD123456</p>
            <p><strong>Payment Method:</strong> Successfully Paid</p>
            <p><strong>Estimated Delivery:</strong> 30–40 minutes</p>
        </div>

        <a href="restaurant" class="btn">Continue Shopping</a>
    </div>

</body>
</html>
