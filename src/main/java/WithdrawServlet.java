import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.bank.util.DBConnection;

@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int amount = Integer.parseInt(request.getParameter("amount"));

		// ✅ Validation (ADD KIYA)
		if(amount <= 0){
			response.sendRedirect("dashboard.jsp?msg=invalidAmount");
			return;
		}

		try {
			HttpSession session = request.getSession();
			int userId = (int) session.getAttribute("userId");

			Connection con = DBConnection.getConnection();

			PreparedStatement ps1 = con.prepareStatement(
					"SELECT balance FROM accounts WHERE user_id=?");

			ps1.setInt(1, userId);
			ResultSet rs = ps1.executeQuery();

			if (rs.next()) {
				int balance = rs.getInt("balance");

				if (balance >= amount) {

					PreparedStatement ps2 = con.prepareStatement(
							"UPDATE accounts SET balance = balance - ? WHERE user_id=?");

					ps2.setInt(1, amount);
					ps2.setInt(2, userId);

					ps2.executeUpdate();

					PreparedStatement ps3 = con.prepareStatement(
							"INSERT INTO transactions(account_no, type, amount) VALUES (?, ?, ?)");

					ps3.setInt(1, userId);
					ps3.setString(2, "withdraw");
					ps3.setInt(3, amount);

					ps3.executeUpdate();

					response.sendRedirect("dashboard.jsp?msg=withdrawSuccess");

				} else {
					// ✅ Better UI handling
					response.sendRedirect("dashboard.jsp?msg=lowBalance");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}