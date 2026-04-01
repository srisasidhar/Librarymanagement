import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateBook {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/library_management";
        String user = "root";
        String password = "root123";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "UPDATE library SET student_name = ? WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, "Juhitha"); // new student name
            ps.setInt(2, 1); // id to update

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Record Updated Successfully!");
            } else {
                System.out.println("❌ No record found with given ID!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}