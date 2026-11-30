
package quickkart.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Database URL
    private static final String URL = System.getProperty(
        "quickkart.db.url",
        "jdbc:mysql://localhost:3306/quickkart?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
    );

    // Database username
    private static final String USER = System.getProperty(
        "quickkart.db.user",
        System.getenv("QUICKKART_DB_USER") == null
            ? "root"
            : System.getenv("QUICKKART_DB_USER")
    );

    // Database password
    private static final String PASSWORD = System.getProperty(
        "quickkart.db.password",
        System.getenv("QUICKKART_DB_PASSWORD") == null
            ? ""
            : System.getenv("QUICKKART_DB_PASSWORD")
    );

    // Private constructor prevents object creation
    private DatabaseConnection() {
    }

    // Establish connection with MySQL database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
