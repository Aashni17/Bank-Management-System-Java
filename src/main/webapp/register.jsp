<html>

<head>
    <title>Register</title>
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
</head>

<body>

    <% String msg=request.getParameter("msg"); if("exists".equals(msg)){ %>
        <h3 style="color:red;">Email already registered</h3>
        <% } %>

            <div class="container">

                <h2>Register</h2>

                <form action="RegisterServlet" method="post">

                    <input type="text" name="name" placeholder="Enter Name" required><br>
                    <input type="email" name="email" placeholder="Enter Email" required><br>
                    <input type="password" name="password" placeholder="Enter Password" required><br>

                    <button type="submit">Register</button>

                </form>

            </div>

</body>

</html>