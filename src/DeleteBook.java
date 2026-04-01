import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteBook {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/library_management";
        String user = "root";
        String password = "root123";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "DELETE FROM library WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, 1); // ID to delete

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Record Deleted Successfully!");
            } else {
                System.out.println("❌ No record found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}