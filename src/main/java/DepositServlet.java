import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bank.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Session check
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Amount validation
        String amtStr = request.getParameter("amount");

        if (amtStr == null || amtStr.isEmpty()) {
            response.sendRedirect("dashboard.jsp?msg=invalidAmount");
            return;
        }

        int amount = Integer.parseInt(amtStr);

        if (amount <= 0) {
            response.sendRedirect("dashboard.jsp?msg=invalidAmount");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            // Update balance
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE user_id=?");

            ps.setInt(1, amount);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                // Insert transaction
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