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

            // Check if email already exists
            PreparedStatement checkPs = con.prepareStatement(
                    "SELECT * FROM users WHERE email=?");
            checkPs.setString(1, email);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                // Email already exists
                response.sendRedirect("register.jsp?msg=exists");
                return;
            }

            // Insert new user
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(name,email,password) VALUES(?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();

            // Create account with 0 balance
            ResultSet rs2 = ps.getGeneratedKeys();
            if (rs2.next()) {
                int userId = rs2.getInt(1);

                PreparedStatement ps2 = con.prepareStatement(
                        "INSERT INTO accounts(user_id, balance) VALUES (?, 0)");
                ps2.setInt(1, userId);
                ps2.executeUpdate();
            }

            response.sendRedirect("login.jsp?msg=registered");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}