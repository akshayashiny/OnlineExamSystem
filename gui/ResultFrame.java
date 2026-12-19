
package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import models.Student;
import models.Exam;
import models.Result;

public class ResultFrame extends JFrame {

    private Student student;
    private Exam exam;
    private Result result;
    private StudentDashboard dashboard;

    // Colour theme
    private final Color PURPLE = new Color(112, 55, 220);
    private final Color BLUE = new Color(55, 100, 230);
    private final Color NAVY = new Color(35, 35, 90);
    private final Color BG = new Color(246, 245, 255);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 45, 90);

    // Constructor
    public ResultFrame(
            Student student,
            Exam exam,
            Result result,
            StudentDashboard dashboard) {

        this.student = student;
        this.exam = exam;
        this.result = result;
        this.dashboard = dashboard;

        setTitle("Online Exam System - Examination Result");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        setDefaultCloseOperation(
            JFrame.DO_NOTHING_ON_CLOSE
        );

        createResultUI();

        // Handle window close button
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                returnToDashboard();
            }
        });
    }

    // Create result interface
    private void createResultUI() {

        JPanel mainPanel = new JPanel(
            new BorderLayout(20, 20)
        );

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

        JLabel logoLabel = new JLabel(
            "✦ EXAM PORTAL"
        );

        logoLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        logoLabel.setForeground(
            new Color(180, 220, 255)
        );

        JLabel titleLabel = new JLabel(
            "EXAMINATION RESULT"
        );

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 32)
        );

        titleLabel.setForeground(WHITE);

        JLabel subtitleLabel = new JLabel(
            "Your examination has been submitted successfully."
        );

        subtitleLabel.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        subtitleLabel.setForeground(
            new Color(225, 225, 255)
        );

        headerPanel.add(logoLabel);

        headerPanel.add(
            Box.createVerticalStrut(15)
        );

        headerPanel.add(titleLabel);

        headerPanel.add(
            Box.createVerticalStrut(8)
        );

        headerPanel.add(subtitleLabel);

        mainPanel.add(
            headerPanel,
            BorderLayout.NORTH
        );

        // CENTER PANEL
        JPanel centerPanel = new JPanel(
            new BorderLayout(15, 15)
        );

        centerPanel.setBackground(BG);

        centerPanel.setBorder(
            new EmptyBorder(25, 40, 10, 40)
        );

        // RESULT CARD
        JPanel resultCard = new JPanel(
            new BorderLayout(15, 20)
        );

        resultCard.setBackground(WHITE);

        resultCard.setBorder(
            new CompoundBorder(
                new LineBorder(
                    new Color(220, 210, 255), 1
                ),
                new EmptyBorder(25, 30, 25, 30)
            )
        );

        // CARD HEADING
        JLabel cardHeading = new JLabel(
            "Your Result Summary"
        );

        cardHeading.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        cardHeading.setForeground(NAVY);

        resultCard.add(
            cardHeading,
            BorderLayout.NORTH
        );

        // RESULT DETAILS
        JPanel detailsPanel = new JPanel(
            new GridLayout(4, 2, 20, 20)
        );

        detailsPanel.setBackground(WHITE);

        addDetail(
            detailsPanel,
            "Student Name:",
            student.getName()
        );

        addDetail(
            detailsPanel,
            "Username:",
            student.getUsername()
        );

        addDetail(
            detailsPanel,
            "Exam Name:",
            exam.getExamName()
        );

        addDetail(
            detailsPanel,
            "Subject:",
            exam.getSubject()
        );

        addDetail(
            detailsPanel,
            "Exam ID:",
            String.valueOf(exam.getExamId())
        );

        addDetail(
            detailsPanel,
            "Marks Obtained:",
            result.getScore() + " / " + result.getTotalMarks()
        );

        addDetail(
            detailsPanel,
            "Percentage:",
            String.format("%.2f%%", result.getPercentage())
        );

        addDetail(
            detailsPanel,
            "Result Status:",
            result.getStatus()
        );

        resultCard.add(
            detailsPanel,
            BorderLayout.CENTER
        );

        centerPanel.add(
            resultCard,
            BorderLayout.CENTER
        );

        // SCORE HIGHLIGHT PANEL
        JPanel scorePanel = new JPanel(
            new GridLayout(1, 2, 20, 0)
        );

        scorePanel.setBackground(BG);

        // Marks card
        JPanel marksCard = createHighlightCard(
            "MARKS OBTAINED",
            result.getScore() + " / " + result.getTotalMarks()
        );

        // Percentage card
        JPanel percentageCard = createHighlightCard(
            "YOUR PERCENTAGE",
            String.format("%.2f%%", result.getPercentage())
        );

        scorePanel.add(marksCard);
        scorePanel.add(percentageCard);

        centerPanel.add(
            scorePanel,
            BorderLayout.SOUTH
        );

        mainPanel.add(
            centerPanel,
            BorderLayout.CENTER
        );

        // PASS / FAIL STATUS
        JPanel statusPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        statusPanel.setBackground(BG);

        JLabel statusLabel = new JLabel(
            result.getStatus().equalsIgnoreCase("PASS")
                ? "CONGRATULATIONS! YOU PASSED"
                : "YOU DID NOT PASS"
        );

        statusLabel.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        if (result.getStatus().equalsIgnoreCase("PASS")) {

            statusLabel.setForeground(
                new Color(20, 150, 75)
            );

        } else {

            statusLabel.setForeground(
                new Color(220, 55, 85)
            );
        }

        statusPanel.add(statusLabel);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(
            new BorderLayout()
        );

        bottomPanel.setBackground(BG);

        bottomPanel.add(
            statusPanel,
            BorderLayout.NORTH
        );

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 15)
        );

        buttonPanel.setBackground(BG);

        JButton dashboardButton = createStyledButton(
            "Back to Dashboard",
            PURPLE
        );

        dashboardButton.setPreferredSize(
            new Dimension(240, 50)
        );

        dashboardButton.addActionListener(
            e -> returnToDashboard()
        );

        buttonPanel.add(dashboardButton);

        bottomPanel.add(
            buttonPanel,
            BorderLayout.SOUTH
        );

        mainPanel.add(
            bottomPanel,
            BorderLayout.SOUTH
        );

        setContentPane(mainPanel);
    }

    // Add result details
    private void addDetail(
            JPanel panel,
            String label,
            String value) {

        JPanel detailPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        detailPanel.setBackground(WHITE);

        JLabel heading = new JLabel(label);

        heading.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        heading.setForeground(
            new Color(110, 110, 140)
        );

        JLabel detail = new JLabel(value);

        detail.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        detail.setForeground(TEXT);

        detailPanel.add(heading);
        detailPanel.add(detail);

        panel.add(detailPanel);
    }

    // Create score highlight card
    private JPanel createHighlightCard(
            String heading,
            String value) {

        JPanel card = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        card.setBackground(WHITE);

        card.setBorder(
            new CompoundBorder(
                new LineBorder(
                    new Color(220, 210, 255), 1
                ),
                new EmptyBorder(15, 20, 15, 20)
            )
        );

        JLabel headingLabel = new JLabel(heading);

        headingLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        headingLabel.setForeground(
            new Color(110, 110, 140)
        );

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        valueLabel.setForeground(PURPLE);

        card.add(headingLabel);
        card.add(valueLabel);

        return card;
    }

    // Create styled button
    private JButton createStyledButton(
            String text,
            Color color) {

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

        return button;
    }

    // Return to Student Dashboard
    private void returnToDashboard() {

        dashboard.setVisible(true);

        dispose();
    }
}
