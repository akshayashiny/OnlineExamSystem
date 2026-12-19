
package services;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import models.Exam;
import models.Question;
import models.Result;
import utils.DatabaseManager;

public class ResultService {

    private ArrayList<Result> results;

    // Constructor: Load results from SQLite
    public ResultService() throws IOException {

        results = new ArrayList<>();

        loadResults();
    }

    // Load all results from database
    private void loadResults() throws IOException {

        results.clear();

        String sql = "SELECT * FROM results ORDER BY result_id";

        try (Connection connection = DatabaseManager.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Result result = new Result(
                        rs.getInt("result_id"),
                        rs.getString("student_username"),
                        rs.getInt("exam_id"),
                        rs.getInt("score"),
                        rs.getInt("total_marks")
                );

                results.add(result);
            }

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to load results: " + e.getMessage(), e
            );
        }
    }

    // Generate the next result ID
    private int generateResultId() throws SQLException {

        String sql = "SELECT COALESCE(MAX(result_id), 0) + 1 FROM results";

        try (Connection connection = DatabaseManager.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 1;
    }

    // Evaluate exam and save result
    public Result evaluateExam(
            String studentUsername,
            Exam exam,
            int[] answers) throws IOException {

        if (studentUsername == null ||
                studentUsername.trim().isEmpty() ||
                exam == null ||
                answers == null ||
                answers.length != exam.getQuestions().size()) {

            throw new IllegalArgumentException(
                    "Invalid examination details."
            );
        }

        int score = 0;
        int totalMarks = 0;

        ArrayList<Question> questions = exam.getQuestions();

        // Calculate score
        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            int answer = answers[i];

            if (answer < -1 || answer > 3) {

                throw new IllegalArgumentException(
                        "Invalid answer at question " + (i + 1)
                );
            }

            totalMarks += question.getMarks();

            // -1 means unanswered
            if (answer != -1 &&
                    answer == question.getCorrectAnswer()) {

                score += question.getMarks();
            }
        }

        try {

            int resultId = generateResultId();

            Result result = new Result(
                    resultId,
                    studentUsername,
                    exam.getExamId(),
                    score,
                    totalMarks
            );

            String sql =
                    "INSERT INTO results " +
                    "(result_id, student_username, exam_id, " +
                    "score, total_marks, percentage, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection connection = DatabaseManager.getConnection();
                 PreparedStatement stmt =
                         connection.prepareStatement(sql)) {

                stmt.setInt(1, result.getResultId());
                stmt.setString(2, result.getStudentUsername());
                stmt.setInt(3, result.getExamId());
                stmt.setInt(4, result.getScore());
                stmt.setInt(5, result.getTotalMarks());
                stmt.setDouble(6, result.getPercentage());
                stmt.setString(7, result.getStatus());

                stmt.executeUpdate();
            }

            results.add(result);

            System.out.println("Result Saved Successfully!");

            return result;

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to save result: " + e.getMessage(), e
            );
        }
    }

    // Get all results
    public ArrayList<Result> getAllResults() {

        return new ArrayList<>(results);
    }

    // Get results of a particular student
    public ArrayList<Result> getStudentResults(
            String studentUsername) {

        ArrayList<Result> studentResults = new ArrayList<>();

        for (Result result : results) {

            if (result.getStudentUsername().equalsIgnoreCase(
                    studentUsername)) {

                studentResults.add(result);
            }
        }

        return studentResults;
    }

    // Get results of a particular exam
    public ArrayList<Result> getExamResults(int examId) {

        ArrayList<Result> examResults = new ArrayList<>();

        for (Result result : results) {

            if (result.getExamId() == examId) {

                examResults.add(result);
            }
        }

        return examResults;
    }
}
