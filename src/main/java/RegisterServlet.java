import java.io.IOException;
import java.sql.*;

import com.bank.util.DBConnection;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {
			Connection con = DBConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO users(name,email,password) VALUES(?,?,?)");

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, password);

			ps.executeUpdate();

			response.sendRedirect("login.jsp");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}