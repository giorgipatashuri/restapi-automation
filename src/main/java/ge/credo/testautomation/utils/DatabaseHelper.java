package ge.credo.testautomation.utils;

import ge.credo.testautomation.data.Constants;
import lombok.extern.slf4j.Slf4j;

import java.sql.*;

@Slf4j
public class DatabaseHelper {
    public static void initializeDatabase() {
        String createTableSQL = """
                CREATE TABLE IF NOT EXISTS test_results (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    test_name TEXT NOT NULL UNIQUE,
                    status TEXT NOT NULL,
                    execution_time DATETIME NOT NULL
                )
                """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createTableSQL);
            log.info("SQLite successfully init");

        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database", e);
        }
    }

    public static void saveOrUpdateTestResult(String testName, String status, String executionTime) {
        String upsertSQL = """
                INSERT INTO test_results (test_name, status, execution_time)
                VALUES (?, ?, ?)
                ON CONFLICT(test_name) DO UPDATE SET
                    status = excluded.status,
                    execution_time = excluded.execution_time
                """;

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(upsertSQL)) {

            pstmt.setString(1, testName);
            pstmt.setString(2, status);
            pstmt.setString(3, executionTime);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            log.error("Sql error on save: {}", e.getMessage());
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(Constants.DB_URL);
    }

    public static void printAllResults() {
        String selectSQL = "SELECT * FROM test_results ORDER BY execution_time DESC";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            while (rs.next()) {
                log.info("ID: {}, Test: {}, Status: {}, Time: {}",
                        rs.getInt("id"),
                        rs.getString("test_name"),
                        rs.getString("status"),
                        rs.getString("execution_time"));
            }


        } catch (SQLException e) {
            log.error("Sql error on print: {}", e.getMessage());
        }

    }
}