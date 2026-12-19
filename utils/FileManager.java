
package utils;

import java.io.*;
import java.util.ArrayList;
import models.*;

public class FileManager {

    private static final String DATA_FOLDER = "data/";

    private static final String USERS_FILE = DATA_FOLDER + "users.txt";
    private static final String EXAMS_FILE = DATA_FOLDER + "exams.txt";
    private static final String QUESTIONS_FILE = DATA_FOLDER + "questions.txt";
    private static final String RESULTS_FILE = DATA_FOLDER + "results.txt";

    // Create data folder if it does not exist
    public static void initializeFiles() throws IOException {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String[] files = {
            USERS_FILE, EXAMS_FILE,
            QUESTIONS_FILE, RESULTS_FILE
        };

        for (String fileName : files) {
            File file = new File(fileName);

            if (!file.exists()) {
                file.createNewFile();
            }
        }
    }

    // Save student and admin accounts
    public static void saveUsers(ArrayList<User> users)
            throws IOException {

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(USERS_FILE))) {

            for (User user : users) {

                String role = user.getRole();

                writer.write(
                    role + "|" +
                    user.getUsername() + "|" +
                    user.getPassword() + "|" +
                    user.getName()
                );

                writer.newLine();
            }
        }
    }

    // Load student and admin accounts
    public static ArrayList<User> loadUsers()
            throws IOException {

        ArrayList<User> users = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(USERS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 4) {
                    continue;
                }

                String role = data[0];
                String username = data[1];
                String password = data[2];
                String name = data[3];

                if (role.equals("Student")) {
                    users.add(
                        new Student(username, password, name)
                    );
                }

                else if (role.equals("Admin")) {
                    users.add(
                        new Admin(username, password, name)
                    );
                }
            }
        }

        return users;
    }

    // Save exam details
    public static void saveExams(ArrayList<Exam> exams)
            throws IOException {

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(EXAMS_FILE))) {

            for (Exam exam : exams) {

                writer.write(
                    exam.getExamId() + "|" +
                    exam.getExamName() + "|" +
                    exam.getSubject() + "|" +
                    exam.getDuration()
                );

                writer.newLine();
            }
        }
    }

    // Load exam details
    public static ArrayList<Exam> loadExams()
            throws IOException {

        ArrayList<Exam> exams = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(EXAMS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 4) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String subject = data[2];
                    int duration = Integer.parseInt(data[3]);

                    exams.add(
                        new Exam(id, name, subject, duration)
                    );

                } catch (NumberFormatException e) {
                    System.out.println("Invalid exam record: " + line);
                }
            }
        }

        return exams;
    }

    // Save questions belonging to all exams
    public static void saveQuestions(ArrayList<Exam> exams)
            throws IOException {

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(QUESTIONS_FILE))) {

            for (Exam exam : exams) {

                for (Question q : exam.getQuestions()) {

                    String[] options = q.getOptions();

                    if (options == null || options.length != 4) {
                        throw new IOException(
                            "Every question must have exactly 4 options."
                        );
                    }

                    writer.write(
                        exam.getExamId() + "|" +
                        q.getQuestionId() + "|" +
                        q.getQuestionText() + "|" +
                        options[0] + "|" +
                        options[1] + "|" +
                        options[2] + "|" +
                        options[3] + "|" +
                        q.getCorrectAnswer() + "|" +
                        q.getMarks()
                    );

                    writer.newLine();
                }
            }
        }
    }

    // Load questions and attach them to their respective exams
    public static void loadQuestions(ArrayList<Exam> exams)
            throws IOException {

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(QUESTIONS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 9) {
                    continue;
                }

                try {
                    int examId = Integer.parseInt(data[0]);
                    int questionId = Integer.parseInt(data[1]);

                    String questionText = data[2];

                    String[] options = {
                        data[3], data[4], data[5], data[6]
                    };

                    int correctAnswer = Integer.parseInt(data[7]);
                    int marks = Integer.parseInt(data[8]);

                    if (correctAnswer < 0 || correctAnswer > 3) {
                        continue;
                    }

                    Question question = new Question(
                        questionId,
                        questionText,
                        options,
                        correctAnswer,
                        marks
                    );

                    for (Exam exam : exams) {

                        if (exam.getExamId() == examId) {
                            exam.addQuestion(question);
                            break;
                        }
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid question record: " + line);
                }
            }
        }
    }

    // Save student results
    public static void saveResults(ArrayList<Result> results)
            throws IOException {

        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(RESULTS_FILE))) {

            for (Result result : results) {

                writer.write(
                    result.getResultId() + "|" +
                    result.getStudentUsername() + "|" +
                    result.getExamId() + "|" +
                    result.getScore() + "|" +
                    result.getTotalMarks()
                );

                writer.newLine();
            }
        }
    }

    // Load student results
    public static ArrayList<Result> loadResults()
            throws IOException {

        ArrayList<Result> results = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(RESULTS_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 5) {
                    continue;
                }

                try {
                    int resultId = Integer.parseInt(data[0]);
                    String username = data[1];
                    int examId = Integer.parseInt(data[2]);
                    int score = Integer.parseInt(data[3]);
                    int totalMarks = Integer.parseInt(data[4]);

                    if (totalMarks <= 0 || score < 0 ||
                        score > totalMarks) {
                        continue;
                    }

                    results.add(
                        new Result(
                            resultId, username,
                            examId, score, totalMarks
                        )
                    );

                } catch (NumberFormatException e) {
                    System.out.println("Invalid result record: " + line);
                }
            }
        }

        return results;
    }
}
