import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Connection connection = Database.connect(); Scanner scanner = new Scanner(System.in)) {
            System.out.println("Connected to database");
            while (true) {
                System.out.println("\n1. All employees");
                System.out.println("2. All tasks");
                System.out.println("3. Employees by department");
                System.out.println("4. Add task");
                System.out.println("5. Tasks by employee");
                System.out.println("6. Delete employee");
                System.out.println("0. Exit");
                System.out.print("Choose option: ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        showEmployees(connection);
                        break;

                    case 2:
                        showTasks(connection);
                        break;

                    case 3:
                        System.out.print("Department ID: ");
                        int departmentId = scanner.nextInt();
                        showDepartmentEmployees(connection, departmentId);
                        break;

                    case 4:
                        System.out.print("Employee ID: ");
                        int employeeId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Task description: ");
                        String description = scanner.nextLine();

                        addTask(connection, employeeId, description);
                        break;

                    case 5:
                        System.out.print("Employee ID: ");
                        int id = scanner.nextInt();
                        showEmployeeTasks(connection, id);
                        break;

                    case 6:
                        System.out.print("Employee ID: ");
                        int deleteId = scanner.nextInt();
                        deleteEmployee(connection, deleteId);
                        break;

                    case 0:
                        return;

                    default:
                        System.out.println("Invalid option");
                }
            }
        }
    }

    static void showEmployees(Connection connection) throws SQLException {

        String sql = "SELECT * FROM employees";
        try (Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                printEmployee(result);
            }
        }
    }

    static void showTasks(Connection connection) throws SQLException {

        String sql = "SELECT * FROM tasks";
        try (Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                printTask(result);
            }
        }
    }

    static void showDepartmentEmployees(Connection connection, int departmentId) throws SQLException {

        String sql = "SELECT * FROM employees WHERE department_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, departmentId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    printEmployee(result);
                }
            }
        }
    }

    static void addTask(Connection connection, int employeeId, String description) throws SQLException {
        String sql = "INSERT INTO tasks (description, employee_id) VALUES (?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, description);
            statement.setInt(2, employeeId);
            statement.executeUpdate();
            System.out.println("Task added");
        }
    }

    static void showEmployeeTasks(Connection connection, int employeeId) throws SQLException {

        String sql = "SELECT * FROM tasks WHERE employee_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    printTask(result);
                }
            }
        }
    }

    static void deleteEmployee(Connection connection, int employeeId) throws SQLException {

        String sql = "DELETE FROM employees WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee deleted");
            } else {
                System.out.println("Employee not found");
            }
        }
    }

    static void printEmployee(ResultSet result) throws SQLException {
        System.out.println(
                result.getInt("id") + " | " +
                        result.getString("last_name") + " " +
                        result.getString("first_name") + " | " +
                        result.getString("position") + " | Department: " +
                        result.getInt("department_id")
        );
    }

    static void printTask(ResultSet result) throws SQLException {
        System.out.println(
                result.getInt("id") + " | " +
                        result.getString("description") + " | Employee: " +
                        result.getInt("employee_id")
        );
    }
}