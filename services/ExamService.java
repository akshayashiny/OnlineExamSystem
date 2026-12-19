
package services;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import models.*;
import utils.DatabaseManager;

public class ExamService {

    private ArrayList<Exam> exams;

    // Constructor: Load exams and questions from SQLite
    public ExamService() throws IOException {

        DatabaseManager.initializeDatabase();

        exams = new ArrayList<>();

        loadAllExams();
    }

    // Validate text input
    private boolean isValidText(String value) {

        return value != null &&
                !value.trim().isEmpty();
    }

    // Load all exams and their questions
    private void loadAllExams() throws IOException {

        exams.clear();

        String examSQL = "SELECT * FROM exams ORDER BY exam_id";

        String questionSQL =
                "SELECT * FROM questions ORDER BY exam_id, question_id";

        try (Connection connection = DatabaseManager.getConnection();
             Statement examStmt = connection.createStatement();
             ResultSet examRS = examStmt.executeQuery(examSQL)) {

            // Load exams
            while (examRS.next()) {

                Exam exam = new Exam(
                        examRS.getInt("exam_id"),
                        examRS.getString("exam_name"),
                        examRS.getString("subject"),
                        examRS.getInt("duration")
                );

                exams.add(exam);
            }

            // Load questions
            try (Statement questionStmt = connection.createStatement();
                 ResultSet questionRS =
                         questionStmt.executeQuery(questionSQL)) {

                while (questionRS.next()) {

                    int examId = questionRS.getInt("exam_id");

                    Exam exam = getExamById(examId);

                    if (exam != null) {

                        String[] options = {
                                questionRS.getString("option_a"),
                                questionRS.getString("option_b"),
                                questionRS.getString("option_c"),
                                questionRS.getString("option_d")
                        };

                        Question question = new Question(
                                questionRS.getInt("question_id"),
                                questionRS.getString("question_text"),
                                options,
                                questionRS.getInt("correct_answer"),
                                questionRS.getInt("marks")
                        );

                        exam.addQuestion(question);
                    }
                }
            }

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to load exams: " + e.getMessage(), e
            );
        }
    }

    // Create a new exam
    public boolean createExam(
            int examId,
            String examName,
            String subject,
            int duration) throws IOException {

        if (examId <= 0 ||
                !isValidText(examName) ||
                !isValidText(subject) ||
                duration <= 0) {

            return false;
        }

        if (getExamById(examId) != null) {
            return false;
        }

        String sql =
                "INSERT INTO exams " +
                "(exam_id, exam_name, subject, duration) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement stmt =
                     connection.prepareStatement(sql)) {

            stmt.setInt(1, examId);
            stmt.setString(2, examName.trim());
            stmt.setString(3, subject.trim());
            stmt.setInt(4, duration);

            stmt.executeUpdate();

            Exam exam = new Exam(
                    examId,
                    examName.trim(),
                    subject.trim(),
                    duration
            );

            exams.add(exam);

            return true;

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to create exam: " + e.getMessage(), e
            );
        }
    }

    // Add a question to an existing exam
    public boolean addQuestion(
            int examId,
            int questionId,
            String questionText,
            String[] options,
            int correctAnswer,
            int marks) throws IOException {

        Exam exam = getExamById(examId);

        if (exam == null ||
                questionId <= 0 ||
                !isValidText(questionText) ||
                options == null ||
                options.length != 4 ||
                correctAnswer < 0 ||
                correctAnswer > 3 ||
                marks <= 0) {

            return false;
        }

        // Validate all four options
        for (String option : options) {

            if (!isValidText(option)) {
                return false;
            }
        }

        // Check duplicate question ID
        for (Question q : exam.getQuestions()) {

            if (q.getQuestionId() == questionId) {
                return false;
            }
        }

        String sql =
                "INSERT INTO questions " +
                "(exam_id, question_id, question_text, " +
                "option_a, option_b, option_c, option_d, " +
                "correct_answer, marks) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement stmt =
                     connection.prepareStatement(sql)) {

            stmt.setInt(1, examId);
            stmt.setInt(2, questionId);
            stmt.setString(3, questionText.trim());

            for (int i = 0; i < 4; i++) {
                stmt.setString(i + 4, options[i].trim());
            }

            stmt.setInt(8, correctAnswer);
            stmt.setInt(9, marks);

            stmt.executeUpdate();

            Question question = new Question(
                    questionId,
                    questionText.trim(),
                    options,
                    correctAnswer,
                    marks
            );

            exam.addQuestion(question);

            return true;

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to add question: " + e.getMessage(), e
            );
        }
    }

    // Get exam using its ID
    public Exam getExamById(int examId) {

        for (Exam exam : exams) {

            if (exam.getExamId() == examId) {
                return exam;
            }
        }

        return null;
    }

    // Retrieve all exams
    public ArrayList<Exam> getAllExams() {

        return new ArrayList<>(exams);
    }

    // Calculate total marks of an exam
    public int getTotalMarks(int examId) {

        Exam exam = getExamById(examId);

        if (exam == null) {
            return 0;
        }

        int total = 0;

        for (Question q : exam.getQuestions()) {
            total += q.getMarks();
        }

        return total;
    }

    // Remove a question from an exam
    public boolean removeQuestion(
            int examId,
            int questionId) throws IOException {

        Exam exam = getExamById(examId);

        if (exam == null) {
            return false;
        }

        String sql =
                "DELETE FROM questions " +
                "WHERE exam_id = ? AND question_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement stmt =
                     connection.prepareStatement(sql)) {

            stmt.setInt(1, examId);
            stmt.setInt(2, questionId);

            int rows = stmt.executeUpdate();

            if (rows > 0) {

                exam.getQuestions().removeIf(
                        q -> q.getQuestionId() == questionId
                );

                return true;
            }

            return false;

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to remove question: " + e.getMessage(), e
            );
        }
    }

    // Delete an entire exam
    public boolean deleteExam(int examId) throws IOException {

        Exam exam = getExamById(examId);

        if (exam == null) {
            return false;
        }

        String sql =
                "DELETE FROM exams WHERE exam_id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement stmt =
                     connection.prepareStatement(sql)) {

            stmt.setInt(1, examId);

            int rows = stmt.executeUpdate();

            if (rows > 0) {

                exams.remove(exam);

                return true;
            }

            return false;

        } catch (SQLException e) {

            throw new IOException(
                    "Unable to delete exam: " + e.getMessage(), e
            );
        }
    }
}
