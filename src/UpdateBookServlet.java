import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateBook")
public class UpdateBookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String student = request.getParameter("student");

        try {
            Connection conn = DBConnection.getConnection();

            String query = "UPDATE library SET student_name=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, student);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                response.getWriter().println("✅ Updated Successfully!");
            else
                response.getWriter().println("❌ ID Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}