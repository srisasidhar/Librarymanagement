import java.sql.*;
import java.util.Scanner;

public class LibraryDAO {

    Scanner sc = new Scanner(System.in);

    // ADD BOOK
    public void addBook() {
        try {
            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO library (book_name, rack_number, student_name) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);

            System.out.print("Enter Book Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Rack Number: ");
            ps.setInt(2, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            ps.setString(3, sc.nextLine());

            ps.executeUpdate();

            System.out.println("✅ Book Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW BOOKS
    public void viewBooks() {
        try {
            Connection conn = DBConnection.getConnection();

            String query = "SELECT * FROM library";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n📚 Library Records:");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("book_name") + " | " +
                        rs.getInt("rack_number") + " | " +
                        rs.getString("student_name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE BOOK
    public void updateBook() {
        try {
            Connection conn = DBConnection.getConnection();

            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new Student Name: ");
            String name = sc.nextLine();

            String query = "UPDATE library SET student_name=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Record Updated!");
            } else {
                System.out.println("❌ ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE BOOK
    public void deleteBook() {
        try {
            Connection conn = DBConnection.getConnection();

            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            String query = "DELETE FROM library WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Record Deleted!");
            } else {
                System.out.println("❌ ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}