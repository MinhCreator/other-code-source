import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.components.*;


public class App {
    public static void sqlSetup() throws SQLException {
        String db_path = "src/com/database/duckdb.db";
        Connection conn = DriverManager.getConnection("jdbc:duckdb:" + db_path);

        // create a table
        Statement stmt = conn.createStatement();
        stmt.execute("CREATE TABLE items (item VARCHAR, value DECIMAL(10, 2), count INTEGER)");
        // insert two items into the table
        stmt.execute("INSERT INTO items VALUES ('minh', 20.0, 1), ('temp', 42.2, 2)");

        try (ResultSet rs = stmt.executeQuery("SELECT * FROM items")) {
            while (rs.next()) {
                System.out.println(rs.getString(1));
                System.out.println(rs.getInt(3));
            }
        }
        stmt.close();

    }

    public static void main(String[] args) throws Exception {
        MainFrame frame = new MainFrame(800, 600, "Java Swing");
        sqlSetup();

      }

        
}
