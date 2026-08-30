import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {
    static String url = "jdbc:mysql://127.0.0.1:3306/student_db";
    static String username = "root";
    static String password = "YOUR_PASSWORD_HERE";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Grade");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addStudent(scanner);
                case 2 -> viewAllStudents();
                case 3 -> searchStudent(scanner);
                case 4 -> updateStudent(scanner);
                case 5 -> deleteStudent(scanner);
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 6);

        scanner.close();
    }

    static void addStudent(Scanner scanner) {
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Grade: ");
            String grade = scanner.nextLine();

            String sql = "INSERT INTO students (id, name, age, grade) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setInt(3, age);
            stmt.setString(4, grade);

            int rows = stmt.executeUpdate();
            System.out.println(rows + " student(s) added.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void viewAllStudents() {
        String sql = "SELECT * FROM students";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + " | Name: " + rs.getString("name")
                        + " | Age: " + rs.getInt("age") + " | Grade: " + rs.getString("grade"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void searchStudent(Scanner scanner) {
        System.out.print("Enter ID to search: ");
        int id = scanner.nextInt();

        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Found: ID: " + rs.getInt("id") + " | Name: " + rs.getString("name")
                        + " | Age: " + rs.getInt("age") + " | Grade: " + rs.getString("grade"));
            } else {
                System.out.println("No student found with ID " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void updateStudent(Scanner scanner) {
        System.out.print("Enter ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new grade: ");
        String newGrade = scanner.nextLine();

        String sql = "UPDATE students SET grade = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newGrade);
            stmt.setInt(2, id);

            int rows = stmt.executeUpdate();
            System.out.println(rows + " row(s) updated.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteStudent(Scanner scanner) {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();

        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            System.out.println(rows + " row(s) deleted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}