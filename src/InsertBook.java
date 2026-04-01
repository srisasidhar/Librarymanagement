import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertBook {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/library_management";
        String user = "root";
        String password = "root123";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO library (book_name, rack_number, student_name) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, "Java Programming");
            ps.setString(1, "Art of overthinking");
            ps.setInt(2, 12);
            ps.setInt(2,15);
            ps.setString(3, "Sasidhar");
            ps.setString(3, "Rishitha");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Book inserted successfully!");
            } else {
                System.out.println("❌ Insert failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
