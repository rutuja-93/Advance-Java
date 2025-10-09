import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Demo13CallProcedure {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Step 01: Load and register the Driver
        Class.forName(MysqlConstant.MYSQL_DRIVER_CLASS);

        // Step 02: Get the connection
        Connection connection = DriverManager.getConnection(
                MysqlConstant.MYSQL_URL,
                MysqlConstant.MYSQL_USERNAME,
                MysqlConstant.MYSQL_PASSWORD
        );

        // Step 03: Prepare and execute the procedure
        String query = "CALL course_proc()"; // ✅ Correct syntax with parentheses
        CallableStatement callableStatement = connection.prepareCall(query);
        callableStatement.execute();

        // Step 04: Close the connection
        connection.close();
        System.out.println("✅ Procedure executed successfully!");
    }
}