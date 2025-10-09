import java.sql.*;

public class Demo3Select {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Step 01: Load and register the Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Step 02: Get the connection
        String url = "jdbc:mysql://localhost:3306/it_shaala";
        String username = "root"; // your MySQL username
        String password = "rutuja@93"; // your MySQL password
        Connection connection = DriverManager.getConnection(url, username, password);

        // Step 03: Create statement object
        Statement statement = connection.createStatement();

        // Step 04: Execute query
        ResultSet resultSet = statement.executeQuery("SELECT * FROM courses");

        // Step 05: Process results
        System.out.println("Course ID\tTitle\t\t\tPrice\tDuration");
        System.out.println("----------------------------------------------------");

        while (resultSet.next()) {
            System.out.println(
                    resultSet.getInt("course_id") + "\t\t" +
                            resultSet.getString("title") + "\t" +
                            resultSet.getDouble("price") + "\t" +
                            resultSet.getString("duration"));
        }

        // Step 06: Close connection
        connection.close();
    }
}
