import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SelectEmployee {
    public static void main(String[] args) {

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/my_db?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "root";          // ← अपना username डालो
        String password = "rutuja@93"; // ← अपना password डालो

        try {
            // 1️⃣ Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL Driver loaded successfully!");

            // 2️⃣ Connect to database
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to database: my_db");

            // 3️⃣ Create Statement
            Statement stmt = con.createStatement();

            // 4️⃣ SQL Query to fetch all employees
            String sql = "SELECT * FROM employee";

            // 5️⃣ Execute query
            ResultSet rs = stmt.executeQuery(sql);

            // 6️⃣ Print result
            System.out.println("\n📋 Employee Table Data:");
            System.out.println("---------------------------------------------");
            System.out.printf("%-5s %-20s %-15s %-10s%n", "ID", "Name", "Department", "Salary");
            System.out.println("---------------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String dept = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.printf("%-5d %-20s %-15s %-10.2f%n", id, name, dept, salary);
            }

            // 7️⃣ Close connection
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
