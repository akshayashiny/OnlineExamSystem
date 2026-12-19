
package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.IOException;

import models.Student;
import models.Exam;
import models.Result;

import services.AuthService;
import services.ExamService;
import services.ResultService;

public class StudentDashboard extends JFrame {

    private Student student;

    private AuthService authService;
    private ExamService examService;
    private ResultService resultService;

    private DefaultListModel<String> examListModel;
    private JList<String> examList;

    private ArrayList<Exam> availableExams;

    // Purple theme
    private final Color PURPLE = new Color(112, 55, 220);
    private final Color BLUE = new Color(55, 100, 230);
    private final Color NAVY = new Color(35, 35, 90);
    private final Color BG = new Color(246, 245, 255);
    private final Color TEXT = new Color(55, 55, 85);

    public StudentDashboard(Student student,
                            AuthService authService) {

        this.student = student;
        this.authService = authService;

        try {
            examService = new ExamService();
            resultService = new ResultService();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                null,
                "Unable to load application data: "
                + e.getMessage(),
                "Data Error",
                JOptionPane.ERROR_MESSAGE
            );

            dispose();
            return;
        }

        setTitle("Online Exam System - Student Dashboard");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createDashboardUI();
        loadAvailableExams();
    }

    // Main dashboard UI
    private void createDashboardUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(
            new EmptyBorder(30, 40, 30, 40)
        );

        JLabel logo = new JLabel("✦ EXAM PORTAL");
        logo.setFont(new Font("Arial", Font.BOLD, 17));
        logo.setForeground(new Color(190, 210, 255));

        JLabel welcomeLabel = new JLabel(
            "Welcome, " + student.getName() + "!"
        );

        welcomeLabel.setFont(
            new Font("Arial", Font.BOLD, 32)
        );

        welcomeLabel.setForeground(Color.WHITE);

        JLabel roleLabel = new JLabel(
            "Student Dashboard  |  Manage your examinations"
        );

        roleLabel.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        roleLabel.setForeground(
            new Color(220, 220, 255)
        );

        JPanel welcomePanel = new JPanel();
        welcomePanel.setOpaque(false);
        welcomePanel.setLayout(
            new BoxLayout(welcomePanel, BoxLayout.Y_AXIS)
        );

        welcomePanel.add(welcomeLabel);
        welcomePanel.add(Box.createVerticalStrut(8));
        welcomePanel.add(roleLabel);

        headerPanel.add(logo, BorderLayout.NORTH);
        headerPanel.add(welcomePanel, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // CENTER CONTENT
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(BG);

        centerPanel.setBorder(
            new EmptyBorder(30, 40, 20, 40)
        );

        JLabel examHeading = new JLabel("Available Examinations");

        examHeading.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        examHeading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Select an examination below to begin."
        );

        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        subtitle.setForeground(Color.GRAY);

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        headingPanel.add(examHeading);
        headingPanel.add(Box.createVerticalStrut(7));
        headingPanel.add(subtitle);

        centerPanel.add(headingPanel, BorderLayout.NORTH);

        // EXAM LIST CARD
        JPanel examCard = new JPanel(new BorderLayout(10, 10));
        examCard.setBackground(Color.WHITE);

        examCard.setBorder(
            new CompoundBorder(
                new LineBorder(
                    new Color(220, 215, 255), 1
                ),
                new EmptyBorder(18, 20, 18, 20)
            )
        );

        JLabel listTitle = new JLabel("  Your Available Exams");

        listTitle.setFont(
            new Font("Arial", Font.BOLD, 19)
        );

        listTitle.setForeground(NAVY);

        examCard.add(listTitle, BorderLayout.NORTH);

        examListModel = new DefaultListModel<>();

        examList = new JList<>(examListModel);

        examList.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        examList.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        examList.setFixedCellHeight(65);
        examList.setBackground(Color.WHITE);

        examList.setSelectionBackground(
            new Color(225, 218, 255)
        );

        examList.setSelectionForeground(NAVY);

        examList.setBorder(
            new EmptyBorder(8, 5, 8, 5)
        );

        examList.setCellRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                JList<?> list,
                Object value,
                int index,
                boolean isSelected,
                boolean cellHasFocus
            ) {

                JLabel label = (JLabel)
                    super.getListCellRendererComponent(
                        list, value, index,
                        isSelected, cellHasFocus
                    );

                label.setBorder(
                    new CompoundBorder(
                        new MatteBorder(
                            0, 0, 1, 0,
                            new Color(235, 232, 245)
                        ),
                        new EmptyBorder(12, 12, 12, 12)
                    )
                );

                label.setFont(
                    new Font("Arial", Font.PLAIN, 15)
                );

                if (isSelected) {
                    label.setBackground(
                        new Color(225, 218, 255)
                    );
                    label.setForeground(NAVY);
                } else {
                    label.setBackground(Color.WHITE);
                    label.setForeground(TEXT);
                }

                label.setOpaque(true);

                return label;
            }
        });

        JScrollPane scrollPane = new JScrollPane(examList);

        scrollPane.setBorder(
            new LineBorder(
                new Color(230, 225, 245), 1
            )
        );

        scrollPane.getViewport().setBackground(Color.WHITE);

        examCard.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(examCard, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // BOTTOM BUTTONS
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 18, 20)
        );

        buttonPanel.setBackground(BG);

        buttonPanel.setBorder(
            new EmptyBorder(0, 20, 15, 20)
        );

        JButton refreshButton =
            createButton("Refresh Exams", PURPLE);

        JButton startButton =
            createButton("Start Exam  →", BLUE);

        JButton resultsButton =
            createButton("My Results", NAVY);

        JButton logoutButton =
            createButton("Logout", new Color(220, 65, 90));

        buttonPanel.add(refreshButton);
        buttonPanel.add(startButton);
        buttonPanel.add(resultsButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // BUTTON ACTIONS - ORIGINAL FUNCTIONALITY

        refreshButton.addActionListener(
            e -> loadAvailableExams()
        );

        startButton.addActionListener(
            e -> startSelectedExam()
        );

        resultsButton.addActionListener(
            e -> showStudentResults()
        );

        logoutButton.addActionListener(
            e -> logout()
        );
    }

    // Styled button
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setPreferredSize(
            new Dimension(190, 48)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Load exams from ExamService
    private void loadAvailableExams() {

        examListModel.clear();

        availableExams = examService.getAllExams();

        if (availableExams.isEmpty()) {

            examListModel.addElement(
                "No exams are currently available."
            );

            return;
        }

        for (Exam exam : availableExams) {

            String examDetails =
                "ID: " + exam.getExamId()
                + " | " + exam.getExamName()
                + " | Subject: " + exam.getSubject()
                + " | Duration: " + exam.getDuration()
                + " minutes"
                + " | Questions: "
                + exam.getQuestions().size()
                + " | Marks: "
                + examService.getTotalMarks(
                    exam.getExamId()
                );

            examListModel.addElement(examDetails);
        }
    }

    // Start selected exam
    private void startSelectedExam() {

        int selectedIndex = examList.getSelectedIndex();

        if (selectedIndex == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an exam first.",
                "No Exam Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (availableExams == null
                || selectedIndex >= availableExams.size()) {

            return;
        }

        Exam selectedExam = availableExams.get(selectedIndex);

        if (selectedExam.getQuestions().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "This exam does not contain any questions yet.",
                "Empty Exam",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Exam: " + selectedExam.getExamName()
            + "\nSubject: " + selectedExam.getSubject()
            + "\nDuration: " + selectedExam.getDuration()
            + " minutes"
            + "\nQuestions: "
            + selectedExam.getQuestions().size()
            + "\n\nAre you ready to start?",
            "Start Examination",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            ExamFrame examFrame = new ExamFrame(
                student,
                selectedExam,
                resultService,
                this
            );

            setVisible(false);

            examFrame.setVisible(true);
        }
    }

    // Display student's previous results
    
// Display student's previous results
private void showStudentResults() {

    ArrayList<Result> results =
        resultService.getStudentResults(student.getUsername());

    JDialog dialog = new JDialog(this, "My Results", true);
    dialog.setSize(750, 600);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.getContentPane().setBackground(BG);

    // Header
    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setBackground(NAVY);
    header.setBorder(new EmptyBorder(25, 30, 25, 30));

    JLabel title = new JLabel("MY EXAM RESULTS");
    title.setFont(new Font("Arial", Font.BOLD, 27));
    title.setForeground(Color.WHITE);

    JLabel subtitle = new JLabel(
        "Check your examination performance"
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
            "You have not attempted any exams yet."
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

            JPanel card = new JPanel(new BorderLayout(10, 10));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 210, 255), 1),
                new EmptyBorder(18, 20, 18, 20)
            ));
            card.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 145
            ));

            JLabel examLabel = new JLabel(examName);
            examLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
            );
            examLabel.setForeground(NAVY);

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

            status.setFont(
                new Font("Arial", Font.BOLD, 14)
            );

            status.setForeground(
                result.getStatus().equalsIgnoreCase("PASS")
                    ? new Color(0, 145, 80)
                    : new Color(220, 55, 85)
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

            details.add(score);
            details.add(percentage);
            details.add(status);
            details.add(examId);

            card.add(examLabel, BorderLayout.NORTH);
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
    JButton closeButton = createButton("Close", PURPLE);
    closeButton.addActionListener(e -> dialog.dispose());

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

