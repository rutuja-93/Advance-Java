import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateEmployeeTable {
    public static void main(String[] args) {

        // MySQL connection details
        String url = "jdbc:mysql://localhost:3306/my_db?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "root"; // ← अपना username डालो
        String password = "rutuja@93"; // ← अपना MySQL password डालो

        try {
            // 1️⃣ Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL Driver loaded successfully!");

            // 2️⃣ Connect to database
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to database: my_db");

            // 3️⃣ Create SQL statement
            Statement stmt = con.createStatement();

            // 4️⃣ SQL query to create employee table
            String sql = "CREATE TABLE employee (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(50) NOT NULL, " +
                    "department VARCHAR(50), " +
                    "salary DOUBLE" +
                    ")";

            // 5️⃣ Execute query
            stmt.executeUpdate(sql);
            System.out.println("🎉 Table 'employee' created successfully in database 'my_db'!");

            // 6️⃣ Close connection
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
