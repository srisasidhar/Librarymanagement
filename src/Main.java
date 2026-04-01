import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {

            // System.out.println("\n===== Library Management =====");
            // System.out.println("1. Add Book");
            // System.out.println("2. View Books");
            // System.out.println("3. Exit");
            // System.out.print("Enter choice: ");
            System.out.println("\n===== Library Management =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.addBook();
                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:
                    dao.updateBook();
                    break;

                case 4:
                    dao.deleteBook();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}