package db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Opens connections with the settings in db.properties (see db.properties.example).
 */
public class DBConnection {
    private static final Properties SETTINGS = loadSettings();

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                SETTINGS.getProperty("db.url", "jdbc:mysql://localhost:3306/teamaker_db"),
                SETTINGS.getProperty("db.user", "root"),
                SETTINGS.getProperty("db.password", ""));
    }

    private static Properties loadSettings() {
        Properties settings = new Properties();
        Path file = Path.of("db.properties");
        if (Files.exists(file)) {
            try (InputStream in = Files.newInputStream(file)) {
                settings.load(in);
            } catch (IOException e) {
                System.err.println("Could not read db.properties: " + e.getMessage());
            }
        }
        return settings;
    }
}
