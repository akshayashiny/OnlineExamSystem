
package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.File;

public class DatabaseManager {

    private static final String DATABASE_FOLDER = "data";

    private static final String DATABASE_URL =
            "jdbc:sqlite:data/online_exam.db";

    // Establish SQLite connection
    public static Connection getConnection() throws SQLException {

        File folder = new File(DATABASE_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        Connection connection =
                DriverManager.getConnection(DATABASE_URL);

        // Enable foreign key constraints
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    // Create all database tables
    public static void initializeDatabase() {

        String usersTable = """
            CREATE TABLE IF NOT EXISTS users (
                username TEXT PRIMARY KEY,
                password TEXT NOT NULL,
                name TEXT NOT NULL,
                role TEXT NOT NULL CHECK(role IN ('Student', 'Admin'))
            )
            """;

        String examsTable = """
            CREATE TABLE IF NOT EXISTS exams (
                exam_id INTEGER PRIMARY KEY,
                exam_name TEXT NOT NULL,
                subject TEXT NOT NULL,
                duration INTEGER NOT NULL CHECK(duration > 0)
            )
            """;

        String questionsTable = """
            CREATE TABLE IF NOT EXISTS questions (
                question_id INTEGER NOT NULL,
                exam_id INTEGER NOT NULL,
                question_text TEXT NOT NULL,
                option_a TEXT NOT NULL,
                option_b TEXT NOT NULL,
                option_c TEXT NOT NULL,
                option_d TEXT NOT NULL,
                correct_answer INTEGER NOT NULL
                    CHECK(correct_answer BETWEEN 0 AND 3),
                marks INTEGER NOT NULL CHECK(marks > 0),

                PRIMARY KEY (exam_id, question_id),

                FOREIGN KEY (exam_id)
                    REFERENCES exams(exam_id)
                    ON DELETE CASCADE
            )
            """;

        String resultsTable = """
            CREATE TABLE IF NOT EXISTS results (
                result_id INTEGER PRIMARY KEY,
                student_username TEXT NOT NULL,
                exam_id INTEGER,
                score INTEGER NOT NULL,
                total_marks INTEGER NOT NULL,
                percentage REAL NOT NULL,
                status TEXT NOT NULL,

                FOREIGN KEY (student_username)
                    REFERENCES users(username),

                FOREIGN KEY (exam_id)
                    REFERENCES exams(exam_id)
                    ON DELETE SET NULL
            )
            """;

        try (Connection connection = getConnection();
             Statement stmt = connection.createStatement()) {

            stmt.execute(usersTable);
            stmt.execute(examsTable);
            stmt.execute(questionsTable);
            stmt.execute(resultsTable);

            System.out.println("Database tables created successfully!");

        } catch (SQLException e) {

            System.out.println("Error creating database tables!");
            e.printStackTrace();
        }
    }

    // Test database connection
    public static boolean testConnection() {

        try (Connection connection = getConnection()) {

            if (connection != null && !connection.isClosed()) {
                System.out.println(
                    "SQLite Database Connected Successfully!"
                );
                return true;
            }

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return false;
    }
}
