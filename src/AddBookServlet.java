import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String book = request.getParameter("book");
        int rack = Integer.parseInt(request.getParameter("rack"));
        String student = request.getParameter("student");

        try {
            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO library (book_name, rack_number, student_name) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, book);
            ps.setInt(2, rack);
            ps.setString(3, student);

            ps.executeUpdate();

            response.getWriter().println("✅ Book Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}