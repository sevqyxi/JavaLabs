import java.io.InputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {

    public static Connection connect()
            throws IOException, SQLException {

        Properties properties = new Properties();

        try (InputStream input = Database.class
                .getResourceAsStream("/db.properties")) {

            if (input == null) {
                throw new IOException("db.properties not found");
            }

            properties.load(input);
        }

        return DriverManager.getConnection(
                properties.getProperty("url"),
                properties.getProperty("user"),
                properties.getProperty("password")
        );
    }
}