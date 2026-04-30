<%@ page contentType="text/html; charset=UTF-8" %>
    <%@ page import="java.sql.*, java.text.SimpleDateFormat" %>
        <%@ page import="com.bank.util.DBConnection" %>

            <% if(session.getAttribute("userId")==null){ response.sendRedirect("login.jsp"); return; } %>

                <html>

                <head>
                    <title>Transactions</title>
                    <style>
                        table {
                            margin: auto;
                            border-collapse: collapse;
                            width: 80%;
                            background: white;
                        }

                        th {
                            background-color: #4CAF50;
                            color: white;
                        }

                        td,
                        th {
                            padding: 10px;
                            border: 1px solid #ddd;
                        }
                    </style>
                </head>

                <body>

                    <h2>Transaction History</h2>

                    <table border="1">
                        <tr>
                            <th>#</th>
                            <th>Type</th>
                            <th>Amount</th>
                            <th>Date</th>
                        </tr>

                        <% int count=1; boolean hasData=false; try{ int userId=(int) session.getAttribute("userId");
                            Connection con=DBConnection.getConnection(); PreparedStatement
                            ps=con.prepareStatement( "SELECT * FROM transactions WHERE account_no=? ORDER BY date DESC"
                            ); ps.setInt(1, userId); ResultSet rs=ps.executeQuery(); SimpleDateFormat sdf=new
                            SimpleDateFormat("dd-MM-yyyy HH:mm"); while(rs.next()){ hasData=true; %>

                            <tr>
                                <td>
                                    <%= count++ %>
                                </td>
                                <td>
                                    <%= rs.getString("type") %>
                                </td>
                                <td>
                                    <%= rs.getInt("amount") %>
                                </td>
                                <td>
                                    <%= sdf.format(rs.getTimestamp("date")) %>
                                </td>
                            </tr>

                            <% } if(!hasData){ %>
                                <tr>
                                    <td colspan="4">No Transactions Found</td>
                                </tr>
                                <% } }catch(Exception e){ out.println(e); } %>

                    </table>

                    <br><br>
                    <a href="dashboard.jsp">⬅ Back</a>

                </body>

                </html>