import java.sql.*;
import java.util.Scanner;
public class AddRecord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:8889/javadb";
        String user = "root";
        String password = "root";
        String query = "SELECT studentid, lname, fname, mi FROM student";

        System.out.println("Existing Students in the database:");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                String studentid = resultSet.getString("studentid");
                String lname = resultSet.getString("lname");
                String fname = resultSet.getString("fname");
                String mi = resultSet.getString("mi");
                System.out.println("Student ID: " + studentid + ", Last Name: " + lname + ", First Name: " + fname  + ", MI: " + mi);
            }
            System.out.println();

            resultSet.close();
            statement.close();

            System.out.println("Add a new student to the database.");
            System.out.print("Enter Student ID: ");
            String newId = scanner.nextLine();
            
            System.out.print("Enter Last Name: ");
            String newLname = scanner.nextLine();

            System.out.print("Enter First Name: ");
            String newFname = scanner.nextLine();

            System.out.print("Enter Middle Initial: ");
            String newMi = scanner.nextLine();

            String insertQuery = "INSERT INTO student (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";
            
            PreparedStatement newSet = connection.prepareStatement(insertQuery);
            newSet.setString(1, newId);
            newSet.setString(2, newLname);
            newSet.setString(3, newFname);
            newSet.setString(4, newMi);
            newSet.execute();

            System.out.println("Successfully added the student: " + newId + ", " + newLname + ", " + newFname + " " + newMi);

            newSet.close();
            connection.close();
            
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}

// javac -cp ".;mysql-connector-j-9.7.0.jar" RecordDemo.java
// -cp ".;mysql-connector-j-9.7.0.jar" RecordDemo.java