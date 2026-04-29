
import java.io.IOException;
import java.sql.*;

import com.bank.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int amount = Integer.parseInt(request.getParameter("amount"));

        try {
            HttpSession session = request.getSession();
            int userId = (int) session.getAttribute("userId");

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE user_id = ?");

            ps.setInt(1, amount);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                PreparedStatement ps2 = con.prepareStatement(
                        "INSERT INTO transactions(account_no, type, amount) VALUES (?, ?, ?)");

                ps2.setInt(1, userId);
                ps2.setString(2, "deposit");
                ps2.setInt(3, amount);

                ps2.executeUpdate();
            }

            response.sendRedirect("dashboard.jsp?msg=depositSuccess");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
