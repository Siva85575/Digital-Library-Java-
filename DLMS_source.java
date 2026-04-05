import java.sql.*;
import java.util.Scanner;

public class LibraryMain {

    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root";
    static final String PASSWORD = "mysql195";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Librarian Login");
            System.out.println("3. Student Login");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    adminLogin();
                    break;
                case 2:
                    librarianLogin();
                    break;
                case 3:
                    studentLogin();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ================= ADMIN LOGIN =================
    public static void adminLogin() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Admin ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            String sql = "SELECT * FROM admin WHERE admin_id=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Admin Login Successful!");
                adminMenu();
            } else {
                System.out.println("Invalid Admin Credentials!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= ADMIN MENU =================
    public static void adminMenu() {

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Librarian");
            System.out.println("2. View Librarians");
            System.out.println("3. Delete Librarian");
            System.out.println("4. View All Students");
            System.out.println("5. View Books Report");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addLibrarian();
                    break;
                case 2:
                    viewLibrarians();
                    break;
                case 3:
                    deleteLibrarian();
                    break;
                case 4:
                    viewStudents();
                    break;
                case 5:
                    viewBooksReport();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADMIN FUNCTIONS =================
    public static void addLibrarian() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Librarian ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            String sql = "INSERT INTO librarian VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, pass);

            ps.executeUpdate();
            System.out.println("Librarian Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void viewLibrarians() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            String sql = "SELECT * FROM librarian";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Librarian List ---");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getString("librarian_id") +
                        " | Name: " + rs.getString("name"));
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void deleteLibrarian() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Librarian ID to Delete: ");
            String id = sc.nextLine();

            String sql = "DELETE FROM librarian WHERE librarian_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Librarian Deleted Successfully!");
            } else {
                System.out.println("Librarian ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void viewStudents() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            String sql = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Student List ---");

            while (rs.next()) {
                System.out.println(
                        "Roll No: " + rs.getString("roll_no") +
                        " | Name: " + rs.getString("name"));
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void viewBooksReport() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            String sql = "SELECT * FROM books";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Books Report ---");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("book_id") +
                        " | Title: " + rs.getString("title") +
                        " | Author: " + rs.getString("author") +
                        " | Price: " + rs.getDouble("price") +
                        " | Quantity: " + rs.getInt("quantity"));
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= LIBRARIAN LOGIN =================
    public static void librarianLogin() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Librarian ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            String sql = "SELECT * FROM librarian WHERE librarian_id=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Librarian Login Successful!");
                librarianMenu();
            } else {
                System.out.println("Invalid Librarian Credentials!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= LIBRARIAN MENU =================
    public static void librarianMenu() {

        while (true) {
            System.out.println("\n===== LIBRARIAN MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    BookManager.addBook();
                    break;
                case 2:
                    BookManager.viewBooks();
                    break;
                case 3:
                    BookManager.searchById();
                    break;
                case 4:
                    BookManager.updateBook();
                    break;
                case 5:
                    BookManager.deleteBook();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= STUDENT LOGIN =================
    public static void studentLogin() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Roll Number: ");
            String roll = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            String sql = "SELECT * FROM student WHERE roll_no=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, roll);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Student Login Successful!");
                studentMenu(roll);
            } else {
                System.out.println("Invalid Student Credentials!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= STUDENT MENU =================
    public static void studentMenu(String rollNo) {
        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. View All Books");
            System.out.println("2. Search Book by Author");
            System.out.println("3. Search Book by Name");
            System.out.println("4. View Your Borrowed Books (Taken & Return Dates)");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAllBooks();
                    break;
                case 2:
                    searchBookByAuthor();
                    break;
                case 3:
                    searchBookByName();
                    break;
                case 4:
                    viewStudentBookDetails(rollNo);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= VIEW AVAILABLE BOOKS =================
    public static void viewAllBooks() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM books WHERE quantity > 0";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Available Books ---");
            while (rs.next()) {
                System.out.println("Title    : " + rs.getString("title"));
                System.out.println("Author   : " + rs.getString("author"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Price    : " + rs.getDouble("price"));
                System.out.println("-------------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= SEARCH BOOK BY AUTHOR =================
    public static void searchBookByAuthor() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            String sql = "SELECT * FROM books WHERE author LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + author + "%");
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Books by Author ---");
            while (rs.next()) {
                System.out.println("Title    : " + rs.getString("title"));
                System.out.println("Author   : " + rs.getString("author"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Price    : " + rs.getDouble("price"));
                System.out.println("-------------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= SEARCH BOOK BY NAME =================
    public static void searchBookByName() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.print("Enter Book Name: ");
            String title = sc.nextLine();

            String sql = "SELECT * FROM books WHERE title LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + title + "%");
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Books Matching Name ---");
            while (rs.next()) {
                System.out.println("Title    : " + rs.getString("title"));
                System.out.println("Author   : " + rs.getString("author"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Price    : " + rs.getDouble("price"));
                System.out.println("-------------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // ================= VIEW STUDENT BORROWED BOOKS =================
    public static void viewStudentBookDetails(String rollNo) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            String sql = "SELECT b.title, b.author, b.quantity, b.price, bb.taken_date, bb.return_date " +
                         "FROM borrowed_books bb JOIN books b ON bb.book_id = b.book_id " +
                         "WHERE bb.roll_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Your Borrowed Books ---");
            boolean hasBooks = false;
            while (rs.next()) {
                hasBooks = true;
                System.out.println("Title      : " + rs.getString("title"));
                System.out.println("Author     : " + rs.getString("author"));
                System.out.println("Quantity   : " + rs.getInt("quantity"));
                System.out.println("Price      : " + rs.getDouble("price"));
                System.out.println("Taken Date : " + rs.getDate("taken_date"));
                System.out.println("Return Date: " + rs.getDate("return_date"));
                System.out.println("-------------------------------");
            }

            if (!hasBooks) {
                System.out.println("You have not borrowed any books yet.");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}