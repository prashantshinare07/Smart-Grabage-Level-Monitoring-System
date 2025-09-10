import java.io.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LogHandler {
    private static final String LOG_FILE = "garbage_logs.txt";

    // MySQL DB Config (update with your credentials)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/smart_garbage";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    // Toggle MySQL or File Handling
    private static final boolean USE_MYSQL = false;

    public static void log(String message) {
        if (USE_MYSQL) {
            saveToDatabase(message);
        } else {
            saveToFile(message);
        }
    }

    private static void saveToFile(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(LocalDateTime.now() + " - " + message);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void saveToDatabase(String message) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO logs (log_message) VALUES (?)")) {
            stmt.setString(1, message);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<String> readLogs() {
        if (USE_MYSQL) {
            return readFromDatabase();
        } else {
            return readFromFile();
        }
    }

    private static List<String> readFromFile() {
        List<String> logs = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(LOG_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                logs.add(line);
            }
        } catch (IOException e) {
            logs.add("No logs available.");
        }
        return logs;
    }

    private static List<String> readFromDatabase() {
        List<String> logs = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT log_message, created_at FROM logs ORDER BY created_at DESC")) {
            while (rs.next()) {
                logs.add(rs.getTimestamp("created_at") + " - " + rs.getString("log_message"));
            }
        } catch (SQLException e) {
            logs.add("DB connection error: " + e.getMessage());
        }
        return logs;
    }
}
