import java.sql.*;
import java.util.*;

public class managementsystem {

    static final String URL = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASSWORD = "Dhanushh28@"; // MySQL password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Step 1: Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to Database Successfully!\n");


            while (true) {
                System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student Marks");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent(con, sc);
                        break;
                    case 2:
                        viewStudents(con);
                        break;
                    case 3:
                        updateMarks(con, sc);
                        break;
                    case 4:
                        deleteStudent(con, sc);
                        break;
                    case 5:
                        con.close();
                        System.out.println("Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Try again!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add a new student
    static void addStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Name: ");
        sc.nextLine(); // clear buffer
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Course: ");
        sc.nextLine();
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        String query = "INSERT INTO students(name, age, course, marks) VALUES(?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, course);
        ps.setInt(4, marks);
        ps.executeUpdate();

        System.out.println("✅ Student added successfully!\n");
    }

    // View all students
    static void viewStudents(Connection con) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        System.out.println("\n---- STUDENT RECORDS ----");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                               ", Name: " + rs.getString("name") +
                               ", Age: " + rs.getInt("age") +
                               ", Course: " + rs.getString("course") +
                               ", Marks: " + rs.getInt("marks"));
        }
        System.out.println();
    }

    // Update student marks
    static void updateMarks(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new Marks: ");
        int marks = sc.nextInt();

        String query = "UPDATE students SET marks = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, marks);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("✅ Marks updated successfully!\n");
        else
            System.out.println("❌ Student not found.\n");
    }

    // Delete student
    static void deleteStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM students WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("🗑️ Student deleted successfully!\n");
        else
            System.out.println("❌ Student not found.\n");
    }
}
