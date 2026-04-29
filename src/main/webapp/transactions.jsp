<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.sql.*" %>
<%@ page import="com.bank.util.DBConnection" %>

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

td, th {
    padding: 10px;
    border: 1px solid #ddd;
}
</style>
</head>

<body>

<h2>Transaction History</h2>

<table border="1">
<tr>
<th>Type</th>
<th>Amount</th>
<th>Date</th>
</tr>

<%
try{
    Integer userId = (Integer) session.getAttribute("userId");

    if(userId != null){

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM transactions WHERE account_no=? ORDER BY date DESC");

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){
%>

<tr>
<td><%= rs.getString("type") %></td>
<td><%= rs.getInt("amount") %></td>
<td><%= rs.getTimestamp("date") %></td>
</tr>

<%
        }
    } else {
        response.sendRedirect("login.jsp");
    }

}catch(Exception e){
    out.println(e);
}
%>

</table>

<br><br>
<a href="dashboard.jsp">⬅ Back</a>

</body>
</html>