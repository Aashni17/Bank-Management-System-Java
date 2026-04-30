<html>

<head>
    <title>Deposit</title>
</head>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #74ebd5, #9face6);
        text-align: center;
        margin: 0;
        padding: 0;
    }

    .container {
        background: white;
        padding: 25px;
        width: 320px;
        margin: 80px auto;
        border-radius: 12px;
        box-shadow: 0 0 15px rgba(0, 0, 0, 0.2);
    }

    h2 {
        color: #333;
    }

    input,
    button {
        width: 90%;
        padding: 10px;
        margin: 8px 0;
        border-radius: 6px;
        border: 1px solid #ccc;
    }

    button,
    input[type="submit"] {
        background-color: #4CAF50;
        color: white;
        border: none;
        cursor: pointer;
    }

    button:hover,
    input[type="submit"]:hover {
        background-color: #45a049;
    }

    a {
        text-decoration: none;
        color: #4CAF50;
        font-weight: bold;
    }
</style>

<body>

    <div class="container">

        <h2>Deposit Money</h2>

        <form action="DepositServlet" method="post">

            <input type="number" name="amount" placeholder="Enter Amount"><br>

            <input type="submit" value="Deposit">

        </form>

    </div>

</body>

</html>