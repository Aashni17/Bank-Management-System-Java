<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="java.sql.*" %>
        <%@ page import="com.bank.util.DBConnection" %>

            <% /* 🔹 Session check (user must be logged in) */ if(session.getAttribute("userId")==null){
                response.sendRedirect("login.jsp"); return; } int balance=0; try{ int userId=(int)
                session.getAttribute("userId"); Connection con=DBConnection.getConnection(); PreparedStatement
                ps=con.prepareStatement( "SELECT balance FROM accounts WHERE user_id=?" ); ps.setInt(1, userId);
                ResultSet rs=ps.executeQuery(); if(rs.next()){ balance=rs.getInt("balance"); } }catch(Exception e){
                out.println(e); } %>

                <html>

                <head>
                    <title>Dashboard</title>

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

                        a {
                            text-decoration: none;
                            color: #4CAF50;
                            font-weight: bold;
                        }
                    </style>
                </head>

                <body>

                    <% /* 🔹 Show messages */ String msg=request.getParameter("msg"); if("depositSuccess".equals(msg)){
                        %>
                        <h3 style="color:green;">Money Deposited Successfully</h3>
                        <% } %>

                            <% if("withdrawSuccess".equals(msg)){ %>
                                <h3 style="color:green;">Money Withdrawn Successfully</h3>
                                <% } %>

                                    <% if("invalidAmount".equals(msg)){ %>
                                        <h3 style="color:red;">Invalid Amount Entered</h3>
                                        <% } %>

                                            <% if("lowBalance".equals(msg)){ %>
                                                <h3 style="color:red;">Insufficient Balance</h3>
                                                <% } %>

                                                    <div class="container">

                                                        <h2>Welcome to Dashboard</h2>

                                                        <h3>Balance: ₹ <%= balance %>
                                                        </h3>

                                                        <br>

                                                        <a href="deposit.jsp">💰 Deposit</a><br><br>
                                                        <a href="withdraw.jsp">🏧 Withdraw</a><br><br>
                                                        <a href="transactions.jsp">📊 Transactions</a><br><br>
                                                        <a href="logout.jsp">🚪 Logout</a>

                                                    </div>

                </body>

                </html>