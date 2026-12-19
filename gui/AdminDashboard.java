
package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;

import models.Admin;
import models.Exam;
import models.Result;

import services.AuthService;
import services.ExamService;
import services.ResultService;

public class AdminDashboard extends JFrame {

    private Admin admin;

    private AuthService authService;
    private ExamService examService;
    private ResultService resultService;

    private DefaultListModel<String> examListModel;
    private JList<String> examList;

    private ArrayList<Exam> availableExams;

    // Colour theme
    private final Color PURPLE = new Color(112, 55, 220);
    private final Color BLUE = new Color(55, 100, 230);
    private final Color NAVY = new Color(35, 35, 90);
    private final Color BG = new Color(246, 245, 255);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 45, 90);

    // Constructor
    public AdminDashboard(Admin admin, AuthService authService) {

        this.admin = admin;
        this.authService = authService;

        try {
            examService = new ExamService();
            resultService = new ResultService();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                null,
                "Unable to load application data: " + e.getMessage(),
                "Data Error",
                JOptionPane.ERROR_MESSAGE
            );

            dispose();
            return;
        }

        setTitle("Online Exam System - Admin Dashboard");
        setSize(1250, 780);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createDashboardUI();
        loadExams();
    }

    // Create dashboard interface
    private void createDashboardUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // HEADER PANEL
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(
            new EmptyBorder(25, 35, 25, 35)
        );

        JLabel logoLabel = new JLabel("✦ EXAM PORTAL");

        logoLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );
        logoLabel.setForeground(
            new Color(180, 220, 255)
        );

        JLabel welcomeLabel = new JLabel(
            "Welcome, " + admin.getName() + "!"
        );

        welcomeLabel.setFont(
            new Font("Arial", Font.BOLD, 34)
        );
        welcomeLabel.setForeground(WHITE);

        JLabel subtitleLabel = new JLabel(
            "Admin Dashboard  |  Manage your examinations"
        );

        subtitleLabel.setFont(
            new Font("Arial", Font.PLAIN, 17)
        );
        subtitleLabel.setForeground(
            new Color(225, 225, 255)
        );

        headerPanel.add(logoLabel);
        headerPanel.add(Box.createVerticalStrut(15));
        headerPanel.add(welcomeLabel);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel centerPanel = new JPanel(
            new BorderLayout(15, 15)
        );

        centerPanel.setBackground(BG);
        centerPanel.setBorder(
            new EmptyBorder(30, 35, 20, 35)
        );

        JLabel heading = new JLabel(
            "Manage Examinations"
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 27)
        );
        heading.setForeground(NAVY);

        JLabel description = new JLabel(
            "View, create and manage all available examinations."
        );

        description.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );
        description.setForeground(Color.GRAY);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(
            new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );
        titlePanel.setBackground(BG);

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(description);

        centerPanel.add(titlePanel, BorderLayout.NORTH);

        // EXAM LIST CARD
        JPanel examCard = new JPanel(
            new BorderLayout(10, 10)
        );

        examCard.setBackground(WHITE);
        examCard.setBorder(
            new CompoundBorder(
                new LineBorder(
                    new Color(220, 210, 255), 1
                ),
                new EmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel examHeading = new JLabel(
            "Your Available Examinations"
        );

        examHeading.setFont(
            new Font("Arial", Font.BOLD, 21)
        );
        examHeading.setForeground(NAVY);

        examCard.add(examHeading, BorderLayout.NORTH);

        examListModel = new DefaultListModel<>();

        examList = new JList<>(examListModel);

        examList.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        examList.setForeground(TEXT);
        examList.setBackground(WHITE);

        examList.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        examList.setFixedCellHeight(65);

        examList.setSelectionBackground(
            new Color(230, 220, 255)
        );

        examList.setSelectionForeground(NAVY);

        examList.setBorder(
            new EmptyBorder(5, 5, 5, 5)
        );

        JScrollPane scrollPane = new JScrollPane(examList);

        scrollPane.setBorder(
            new LineBorder(
                new Color(220, 210, 255), 1
            )
        );

        examCard.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(examCard, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(
            new GridLayout(2, 3, 15, 15)
        );

        buttonPanel.setBackground(BG);

        buttonPanel.setBorder(
            new EmptyBorder(10, 35, 30, 35)
        );

        JButton createExamButton =
            createStyledButton("Create Exam", PURPLE);

        JButton addQuestionButton =
            createStyledButton("Add Question", BLUE);

        JButton deleteExamButton =
            createStyledButton(
                "Delete Exam",
                new Color(220, 55, 85)
            );

        JButton refreshButton =
            createStyledButton("Refresh Exams", PURPLE);

        JButton viewResultsButton =
            createStyledButton("View Results", NAVY);

        JButton logoutButton =
            createStyledButton(
                "Logout",
                new Color(220, 55, 85)
            );

        buttonPanel.add(createExamButton);
        buttonPanel.add(addQuestionButton);
        buttonPanel.add(deleteExamButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(viewResultsButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        createExamButton.addActionListener(
            e -> createExam()
        );

        addQuestionButton.addActionListener(
            e -> addQuestion()
        );

        deleteExamButton.addActionListener(
            e -> deleteExam()
        );

        refreshButton.addActionListener(
            e -> loadExams()
        );

        viewResultsButton.addActionListener(
            e -> viewAllResults()
        );

        logoutButton.addActionListener(
            e -> logout()
        );

        setContentPane(mainPanel);
    }

    // Button styling
    private JButton createStyledButton(
        String text, Color color
    ) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        button.setForeground(WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
            new Dimension(200, 55)
        );

        return button;
    }

    // Load all examinations
    private void loadExams() {

        examListModel.clear();

        availableExams = examService.getAllExams();

        if (availableExams.isEmpty()) {

            examListModel.addElement(
                "No examinations have been created."
            );

            return;
        }

        for (Exam exam : availableExams) {

            String details =
                "ID: " + exam.getExamId()
                + " | " + exam.getExamName()
                + " | Subject: " + exam.getSubject()
                + " | Duration: " + exam.getDuration()
                + " minutes | Questions: "
                + exam.getQuestions().size()
                + " | Marks: "
                + examService.getTotalMarks(
                    exam.getExamId()
                );

            examListModel.addElement(details);
        }
    }

    // Create a new examination
    private void createExam() {

        try {

            String idInput = JOptionPane.showInputDialog(
                this, "Enter Exam ID:"
            );

            if (idInput == null) return;

            String name = JOptionPane.showInputDialog(
                this, "Enter Exam Name:"
            );

            if (name == null) return;

            String subject = JOptionPane.showInputDialog(
                this, "Enter Subject:"
            );

            if (subject == null) return;

            String durationInput = JOptionPane.showInputDialog(
                this, "Enter Duration in Minutes:"
            );

            if (durationInput == null) return;

            int examId = Integer.parseInt(idInput.trim());
            int duration = Integer.parseInt(durationInput.trim());

            boolean created = examService.createExam(
                examId,
                name.trim(),
                subject.trim(),
                duration
            );

            if (created) {

                JOptionPane.showMessageDialog(
                    this,
                    "Exam created successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

                loadExams();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to create exam. Check the details "
                    + "or make sure the Exam ID is unique.",
                    "Creation Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Exam ID and duration must be valid numbers.",
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Add a question to selected examination
    private void addQuestion() {

        int selectedIndex = examList.getSelectedIndex();

        if (selectedIndex == -1
                || availableExams == null
                || selectedIndex >= availableExams.size()) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an exam first.",
                "No Exam Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Exam selectedExam = availableExams.get(selectedIndex);

        try {

            String questionIdInput = JOptionPane.showInputDialog(
                this, "Enter Question ID:"
            );

            if (questionIdInput == null) return;

            String questionText = JOptionPane.showInputDialog(
                this, "Enter Question:"
            );

            if (questionText == null) return;

            String optionA = JOptionPane.showInputDialog(
                this, "Enter Option A:"
            );

            if (optionA == null) return;

            String optionB = JOptionPane.showInputDialog(
                this, "Enter Option B:"
            );

            if (optionB == null) return;

            String optionC = JOptionPane.showInputDialog(
                this, "Enter Option C:"
            );

            if (optionC == null) return;

            String optionD = JOptionPane.showInputDialog(
                this, "Enter Option D:"
            );

            if (optionD == null) return;

            String answerInput = JOptionPane.showInputDialog(
                this, "Enter Correct Answer (A, B, C or D):"
            );

            if (answerInput == null) return;

            String marksInput = JOptionPane.showInputDialog(
                this, "Enter Marks for this Question:"
            );

            if (marksInput == null) return;

            int questionId = Integer.parseInt(
                questionIdInput.trim()
            );

            int correctAnswer;

            switch (answerInput.trim().toUpperCase()) {

                case "A":
                    correctAnswer = 0;
                    break;

                case "B":
                    correctAnswer = 1;
                    break;

                case "C":
                    correctAnswer = 2;
                    break;

                case "D":
                    correctAnswer = 3;
                    break;

                default:

                    JOptionPane.showMessageDialog(
                        this,
                        "Correct answer must be A, B, C or D.",
                        "Invalid Answer",
                        JOptionPane.ERROR_MESSAGE
                    );

                    return;
            }

            int marks = Integer.parseInt(marksInput.trim());

            String[] options = {
                optionA,
                optionB,
                optionC,
                optionD
            };

            boolean added = examService.addQuestion(
                selectedExam.getExamId(),
                questionId,
                questionText.trim(),
                options,
                correctAnswer,
                marks
            );

            if (added) {

                JOptionPane.showMessageDialog(
                    this,
                    "Question added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

                loadExams();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to add question. Check the details, "
                    + "question ID and selected exam.",
                    "Question Addition Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Question ID and marks must be valid numbers.",
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Delete selected examination
    private void deleteExam() {

        int selectedIndex = examList.getSelectedIndex();

        if (selectedIndex == -1
                || availableExams == null
                || selectedIndex >= availableExams.size()) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an exam to delete.",
                "No Exam Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Exam selectedExam = availableExams.get(selectedIndex);

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete "
            + selectedExam.getExamName() + "?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = examService.deleteExam(
                    selectedExam.getExamId()
                );

                if (deleted) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Exam deleted successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    loadExams();

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Unable to delete exam.",
                        "Deletion Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // View all student results
    
// View all student results
private void viewAllResults() {

    ArrayList<Result> results = resultService.getAllResults();

    JDialog dialog = new JDialog(
        this, "All Student Results", true
    );

    dialog.setSize(850, 650);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.getContentPane().setBackground(BG);

    // Header
    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setBackground(NAVY);
    header.setBorder(new EmptyBorder(25, 30, 25, 30));

    JLabel title = new JLabel("ALL STUDENT RESULTS");
    title.setFont(new Font("Arial", Font.BOLD, 27));
    title.setForeground(Color.WHITE);

    JLabel subtitle = new JLabel(
        "Review examination performance of all students"
    );
    subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
    subtitle.setForeground(new Color(220, 220, 255));

    header.add(title);
    header.add(Box.createVerticalStrut(8));
    header.add(subtitle);

    dialog.add(header, BorderLayout.NORTH);

    // Results area
    JPanel resultsPanel = new JPanel();
    resultsPanel.setLayout(
        new BoxLayout(resultsPanel, BoxLayout.Y_AXIS)
    );
    resultsPanel.setBackground(BG);
    resultsPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

    if (results.isEmpty()) {

        JLabel emptyLabel = new JLabel(
            "No student examination results are available."
        );
        emptyLabel.setFont(new Font("Arial", Font.PLAIN, 17));
        emptyLabel.setForeground(TEXT);

        resultsPanel.add(emptyLabel);

    } else {

        for (Result result : results) {

            Exam exam = examService.getExamById(
                result.getExamId()
            );

            String examName = exam != null
                ? exam.getExamName()
                : "Unknown Exam";

            JPanel card = new JPanel(new BorderLayout(10, 12));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 210, 255), 1),
                new EmptyBorder(18, 22, 18, 22)
            ));

            card.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 175
            ));

            JLabel studentLabel = new JLabel(
                "Student: " + result.getStudentUsername()
            );

            studentLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
            );
            studentLabel.setForeground(NAVY);

            JLabel examLabel = new JLabel(
                "Examination: " + examName
            );

            examLabel.setFont(
                new Font("Arial", Font.PLAIN, 15)
            );
            examLabel.setForeground(TEXT);

            JPanel details = new JPanel(
                new GridLayout(2, 2, 10, 10)
            );
            details.setBackground(Color.WHITE);

            JLabel score = new JLabel(
                "Score: " + result.getScore()
                + " / " + result.getTotalMarks()
            );

            JLabel percentage = new JLabel(
                String.format(
                    "Percentage: %.2f%%",
                    result.getPercentage()
                )
            );

            JLabel status = new JLabel(
                "Status: " + result.getStatus()
            );

            JLabel examId = new JLabel(
                "Exam ID: " + result.getExamId()
            );

            Font detailFont = new Font(
                "Arial", Font.PLAIN, 14
            );

            score.setFont(detailFont);
            percentage.setFont(detailFont);
            examId.setFont(detailFont);

            status.setFont(
                new Font("Arial", Font.BOLD, 14)
            );

            status.setForeground(
                result.getStatus().equalsIgnoreCase("PASS")
                    ? new Color(0, 145, 80)
                    : new Color(220, 55, 85)
            );

            details.add(score);
            details.add(percentage);
            details.add(status);
            details.add(examId);

            JPanel top = new JPanel(
                new GridLayout(2, 1, 5, 5)
            );
            top.setBackground(Color.WHITE);

            top.add(studentLabel);
            top.add(examLabel);

            card.add(top, BorderLayout.NORTH);
            card.add(details, BorderLayout.CENTER);

            resultsPanel.add(card);
            resultsPanel.add(Box.createVerticalStrut(15));
        }
    }

    JScrollPane scrollPane = new JScrollPane(resultsPanel);
    scrollPane.setBorder(null);
    scrollPane.getVerticalScrollBar().setUnitIncrement(16);

    dialog.add(scrollPane, BorderLayout.CENTER);

    // Close button
    JButton closeButton = createStyledButton(
        "Close", PURPLE
    );

    closeButton.addActionListener(
        e -> dialog.dispose()
    );

    JPanel bottom = new JPanel();
    bottom.setBackground(BG);
    bottom.setBorder(new EmptyBorder(10, 10, 20, 10));
    bottom.add(closeButton);

    dialog.add(bottom, BorderLayout.SOUTH);

    dialog.setVisible(true);
}

// Logout method
private void logout() {
    int choice = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to logout?",
        "Logout",
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {

        dispose();

        LoginFrame loginFrame = new LoginFrame(authService);
        loginFrame.setVisible(true);
    }
}
}
