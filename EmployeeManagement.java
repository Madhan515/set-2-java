package Day8Task.Set2Java;


import java.sql.*;
import java.util.Scanner;


class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/company_db";
            String user = "root";
            String password = "MT0322152007";

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}


public class EmployeeManagement {

   
    public static void addEmployee(Scanner sc) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Employee ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Designation: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter Department: ");
            ps.setString(4, sc.nextLine());

            System.out.print("Enter Salary: ");
            ps.setDouble(5, sc.nextDouble());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Added Successfully");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    
    public static void viewEmployees() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql = "SELECT * FROM employees";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println("Employee ID: " +
                    rs.getInt("employee_id"));

                System.out.println("Employee Name: " +
                    rs.getString("employee_name"));

                System.out.println("Designation: " +
                    rs.getString("designation"));

                System.out.println("Department: " +
                    rs.getString("department"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("----------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

   
    public static void updateEmployee(Scanner sc) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter New Salary: ");
            ps.setDouble(1, sc.nextDouble());

            System.out.print("Enter Employee ID: ");
            ps.setInt(2, sc.nextInt());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    
    public static void deleteEmployee(Scanner sc) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String sql =
                "DELETE FROM employees WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Employee ID: ");
            ps.setInt(1, sc.nextInt());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Deleted Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

   
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee(sc);
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    updateEmployee(sc);
                    break;

                case 4:
                    deleteEmployee(sc);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
