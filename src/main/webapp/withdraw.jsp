<html>

<head>
    <title>Withdraw Money</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(to right, #74ebd5, #9face6);
            display: flex;
            justify-content: center;
            align-items: flex-start;
            height: 100vh;
            margin: 0;
            padding-top: 80px;
        }

        .container {
            background: #fff;
            padding: 25px;
            width: 300px;
            border-radius: 12px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
            text-align: center;
        }

        h2 {
            margin-bottom: 20px;
        }

        input {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 6px;
            border: 1px solid #ccc;
        }

        input[type="submit"] {
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #45a049;
        }
    </style>

</head>

<body>

    <div class="container">
        <h2>Withdraw Money</h2>

        <form action="WithdrawServlet" method="post">
            <input type="number" name="amount" placeholder="Enter Amount" required min="1">
            <input type="submit" value="Withdraw">
        </form>
    </div>

</body>

</html>