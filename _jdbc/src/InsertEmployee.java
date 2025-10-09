import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertEmployee {
    public static void main(String[] args) {

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/my_db?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "root";           // ← अपना username डालो
        String password = "rutuja@93";  // ← अपना MySQL password डालो

        try {
            // 1️⃣ Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL Driver loaded successfully!");

            // 2️⃣ Connect to database
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to database: my_db");

            // 3️⃣ Prepare SQL insert query
            String sql = "INSERT INTO employee (name, department, salary) VALUES (?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(sql);

            // 4️⃣ Set values (you can change these)
            pstmt.setString(1, "Tanuja Zaware");
            pstmt.setString(2, "Comp");
            pstmt.setDouble(3, 50000.00);

            // 5️⃣ Execute query
            int rowsInserted = pstmt.executeUpdate();

            // 6️⃣ Confirm result
            if (rowsInserted > 0) {
                System.out.println("🎉 New employee inserted successfully!");
            }

            // 7️⃣ Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
