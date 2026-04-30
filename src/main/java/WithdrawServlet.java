import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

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

            // 🔹 Check balance
            PreparedStatement ps1 = con.prepareStatement(
                    "SELECT balance FROM accounts WHERE user_id=?");

            ps1.setInt(1, userId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int balance = rs.getInt("balance");

                if (balance >= amount) {

                    // 🔹 Deduct balance
                    PreparedStatement ps2 = con.prepareStatement(
                            "UPDATE accounts SET balance = balance - ? WHERE user_id=?");

                    ps2.setInt(1, amount);
                    ps2.setInt(2, userId);
                    ps2.executeUpdate();

                    // 🔹 Insert transaction
                    PreparedStatement ps3 = con.prepareStatement(
                            "INSERT INTO transactions(account_no, type, amount) VALUES (?, ?, ?)");

                    ps3.setInt(1, userId);
                    ps3.setString(2, "withdraw");
                    ps3.setInt(3, amount);

                    ps3.executeUpdate();

                    response.sendRedirect("dashboard.jsp?msg=withdrawSuccess");

                } else {
                    response.sendRedirect("dashboard.jsp?msg=lowBalance");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}