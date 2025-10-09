import java.sql.*;

public class Demo9Select {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Step 01 : Load and register the Driver
        Class.forName(MysqlConstant.MYSQL_DRIVER_CLASS);

        // Step 02 : Get the connection
        Connection connection = DriverManager.getConnection(
                MysqlConstant.MYSQL_URL,
                MysqlConstant.MYSQL_USERNAME,
                MysqlConstant.MYSQL_PASSWORD
        );

        // Step 03 : Create the Statement object
        Statement statement = connection.createStatement();

        // Step 04 : Execute the query
        String query = "SELECT * FROM courses";
        ResultSet resultSet = statement.executeQuery(query);

        System.out.println("Course_ID\tTitle\t\t\tPrice\tDuration");
        System.out.println("----------------------------------------------------");

        // Step 05 : Use the result
        while (resultSet.next()) {
            System.out.println(
                    resultSet.getInt("course_id") + "\t\t" +
                            resultSet.getString("title") + "\t" +
                            resultSet.getDouble("price") + "\t" +
                            resultSet.getString("duration")
            );
        }

        // Step 06 : Close the connection
        connection.close();
    }
}
