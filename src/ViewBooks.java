import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewBooks {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/library_management";
        String user = "root";
        String password = "root123";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "SELECT * FROM library";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("📚 Library Records:");
            System.out.println("--------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String book = rs.getString("book_name");
                int rack = rs.getInt("rack_number");
                String student = rs.getString("student_name");

                System.out.println("ID: " + id +
                        " | Book: " + book +
                        " | Rack: " + rack +
                        " | Student: " + student);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}