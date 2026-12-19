
package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.ArrayList;

import models.Student;
import models.Exam;
import models.Question;
import models.Result;

import services.ResultService;

public class ExamFrame extends JFrame {

    private Student student;
    private Exam exam;
    private ResultService resultService;
    private StudentDashboard dashboard;

    private ArrayList<Question> questions;

    // Stores selected answers: -1 means unanswered
    private int[] answers;

    private int currentIndex = 0;
    private int remainingSeconds;

    private Timer examTimer;

    private JLabel examTitleLabel;
    private JLabel timerLabel;
    private JLabel questionNumberLabel;
    private JLabel questionTextLabel;
    private JLabel progressLabel;

    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;

    private JButton previousButton;
    private JButton nextButton;
    private JButton submitButton;

    private boolean submitted = false;

    // Purple theme
    private final Color PURPLE = new Color(112, 55, 220);
    private final Color BLUE = new Color(55, 100, 230);
    private final Color NAVY = new Color(35, 35, 90);
    private final Color BG = new Color(246, 245, 255);
    private final Color TEXT = new Color(55, 55, 85);
    private final Color WHITE = Color.WHITE;

    // Constructor
    public ExamFrame(
            Student student,
            Exam exam,
            ResultService resultService,
            StudentDashboard dashboard) {

        this.student = student;
        this.exam = exam;
        this.resultService = resultService;
        this.dashboard = dashboard;

        this.questions = exam.getQuestions();

        this.answers = new int[questions.size()];

        for (int i = 0; i < answers.length; i++) {
            answers[i] = -1;
        }

        remainingSeconds = exam.getDuration() * 60;

        setTitle("Online Exam System - " + exam.getExamName());
        setSize(1050, 750);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        createExamUI();
        startTimer();

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                confirmSubmission();
            }
        });
    }

    // Create examination interface
    private void createExamUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(
            new EmptyBorder(25, 35, 25, 35)
        );

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(
            new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        JLabel logoLabel = new JLabel("✦ EXAM PORTAL");
        logoLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );
        logoLabel.setForeground(
            new Color(190, 210, 255)
        );

        examTitleLabel = new JLabel(
            exam.getExamName() + " - " + exam.getSubject()
        );
        examTitleLabel.setFont(
            new Font("Arial", Font.BOLD, 25)
        );
        examTitleLabel.setForeground(WHITE);

        JLabel studentLabel = new JLabel(
            "Student: " + student.getName()
        );
        studentLabel.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );
        studentLabel.setForeground(
            new Color(220, 220, 255)
        );

        titlePanel.add(logoLabel);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(examTitleLabel);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(studentLabel);

        // TIMER CARD
        JPanel timerPanel = new JPanel();
        timerPanel.setLayout(
            new BoxLayout(timerPanel, BoxLayout.Y_AXIS)
        );
        timerPanel.setBackground(
            new Color(55, 55, 115)
        );
        timerPanel.setBorder(
            new CompoundBorder(
                new LineBorder(
                    new Color(120, 110, 200), 1
                ),
                new EmptyBorder(12, 20, 12, 20)
            )
        );

        JLabel timerHeading = new JLabel("TIME REMAINING");
        timerHeading.setFont(
            new Font("Arial", Font.BOLD, 12)
        );
        timerHeading.setForeground(
            new Color(210, 210, 255)
        );
        timerHeading.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        timerLabel = new JLabel("00:00");
        timerLabel.setFont(
            new Font("Arial", Font.BOLD, 27)
        );
        timerLabel.setForeground(
            new Color(120, 240, 190)
        );
        timerLabel.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        timerPanel.add(timerHeading);
        timerPanel.add(Box.createVerticalStrut(8));
        timerPanel.add(timerLabel);

        headerPanel.add(titlePanel, BorderLayout.CENTER);
        headerPanel.add(timerPanel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // CENTER AREA
        JPanel centerPanel = new JPanel(
            new BorderLayout(15, 15)
        );
        centerPanel.setBackground(BG);
        centerPanel.setBorder(
            new EmptyBorder(25, 35, 15, 35)
        );

        // Question card
        JPanel questionCard = new JPanel();
        questionCard.setLayout(
            new BoxLayout(questionCard, BoxLayout.Y_AXIS)
        );
        questionCard.setBackground(WHITE);
        questionCard.setBorder(
            new CompoundBorder(
                new LineBorder(
                    new Color(220, 210, 255), 1
                ),
                new EmptyBorder(25, 30, 25, 30)
            )
        );

        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(
            new Font("Arial", Font.BOLD, 19)
        );
        questionNumberLabel.setForeground(PURPLE);
        questionNumberLabel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        questionTextLabel = new JLabel();
        questionTextLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );
        questionTextLabel.setForeground(NAVY);
        questionTextLabel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        questionCard.add(questionNumberLabel);
        questionCard.add(Box.createVerticalStrut(25));
        questionCard.add(questionTextLabel);
        questionCard.add(Box.createVerticalStrut(30));

        // Answer options
        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {

            optionButtons[i] = new JRadioButton();

            optionButtons[i].setFont(
                new Font("Arial", Font.PLAIN, 17)
            );

            optionButtons[i].setForeground(TEXT);
            optionButtons[i].setBackground(
                new Color(249, 247, 255)
            );

            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setOpaque(true);

            optionButtons[i].setBorder(
                new CompoundBorder(
                    new LineBorder(
                        new Color(230, 225, 245), 1
                    ),
                    new EmptyBorder(13, 15, 13, 15)
                )
            );

            optionButtons[i].setAlignmentX(
                Component.LEFT_ALIGNMENT
            );

            optionButtons[i].setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 55)
            );

            final int answerIndex = i;

            optionButtons[i].addActionListener(
                e -> saveAnswer(answerIndex)
            );

            optionGroup.add(optionButtons[i]);

            questionCard.add(optionButtons[i]);
            questionCard.add(Box.createVerticalStrut(12));
        }

        // Progress information
        progressLabel = new JLabel();
        progressLabel.setFont(
            new Font("Arial", Font.BOLD, 15)
        );
        progressLabel.setForeground(PURPLE);
        progressLabel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        questionCard.add(Box.createVerticalStrut(15));
        questionCard.add(progressLabel);

        centerPanel.add(questionCard, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // BOTTOM BUTTONS
        JPanel buttonPanel = new JPanel(
            new BorderLayout()
        );
        buttonPanel.setBackground(BG);
        buttonPanel.setBorder(
            new EmptyBorder(10, 35, 25, 35)
        );

        JPanel navigationPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 5)
        );
        navigationPanel.setBackground(BG);

        previousButton = createButton(
            "← Previous", NAVY
        );

        nextButton = createButton(
            "Next →", BLUE
        );

        submitButton = createButton(
            "Submit Exam", PURPLE
        );

        navigationPanel.add(previousButton);
        navigationPanel.add(nextButton);
        navigationPanel.add(submitButton);

        buttonPanel.add(
            navigationPanel, BorderLayout.CENTER
        );

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        previousButton.addActionListener(
            e -> showPreviousQuestion()
        );

        nextButton.addActionListener(
            e -> showNextQuestion()
        );

        submitButton.addActionListener(
            e -> confirmSubmission()
        );

        setContentPane(mainPanel);

        displayQuestion();
    }

    // Styled buttons
    private JButton createButton(
            String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        button.setForeground(WHITE);
        button.setBackground(color);
        button.setPreferredSize(
            new Dimension(180, 48)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Display current question
    private void displayQuestion() {

        Question question = questions.get(currentIndex);

        questionNumberLabel.setText(
            "QUESTION " + (currentIndex + 1)
            + " OF " + questions.size()
        );

        questionTextLabel.setText(
            "<html><div style='width:800px;'>"
            + question.getQuestionText()
            + "</div></html>"
        );

        String[] options = question.getOptions();

        optionGroup.clearSelection();

        for (int i = 0; i < 4; i++) {

            optionButtons[i].setText(
                (char) ('A' + i) + ".  " + options[i]
            );

            optionButtons[i].setSelected(
                answers[currentIndex] == i
            );
        }

        previousButton.setEnabled(currentIndex > 0);

        nextButton.setEnabled(
            currentIndex < questions.size() - 1
        );

        updateProgress();
    }

    // Save selected answer
    private void saveAnswer(int answerIndex) {

        answers[currentIndex] = answerIndex;

        updateProgress();
    }

    // Previous question
    private void showPreviousQuestion() {

        if (currentIndex > 0) {
            currentIndex--;
            displayQuestion();
        }
    }

    // Next question
    private void showNextQuestion() {

        if (currentIndex < questions.size() - 1) {
            currentIndex++;
            displayQuestion();
        }
    }

    // Update progress
    private void updateProgress() {

        int answeredCount = 0;

        for (int answer : answers) {
            if (answer != -1) {
                answeredCount++;
            }
        }

        int unansweredCount =
            answers.length - answeredCount;

        progressLabel.setText(
            "Answered: " + answeredCount
            + "       Unanswered: " + unansweredCount
        );
    }

    // Start countdown timer
    private void startTimer() {

        updateTimerLabel();

        examTimer = new Timer(1000, e -> {

            remainingSeconds--;

            updateTimerLabel();

            if (remainingSeconds <= 0) {

                examTimer.stop();

                JOptionPane.showMessageDialog(
                    this,
                    "Time is up! Your exam will be submitted automatically.",
                    "Time Over",
                    JOptionPane.INFORMATION_MESSAGE
                );

                submitExam();
            }
        });

        examTimer.start();
    }

    // Update timer
    private void updateTimerLabel() {

        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        timerLabel.setText(
            String.format("%02d:%02d", minutes, seconds)
        );

        if (remainingSeconds <= 60) {

            timerLabel.setForeground(
                new Color(255, 100, 110)
            );

        } else {

            timerLabel.setForeground(
                new Color(120, 240, 190)
            );
        }
    }

    // Confirm submission
    private void confirmSubmission() {

        if (submitted) {
            return;
        }

        int unanswered = 0;

        for (int answer : answers) {
            if (answer == -1) {
                unanswered++;
            }
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to submit the exam?\n"
            + "Unanswered questions: " + unanswered,
            "Confirm Submission",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            submitExam();
        }
    }

    // Submit examination
    private void submitExam() {

        if (submitted) {
            return;
        }

        if (examTimer != null) {
            examTimer.stop();
        }

        try {

            Result result = resultService.evaluateExam(
                student.getUsername(),
                exam,
                answers
            );

            submitted = true;

            showResult(result);

        } catch (IOException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to submit exam: " + e.getMessage(),
                "Submission Error",
                JOptionPane.ERROR_MESSAGE
            );

            if (remainingSeconds > 0) {
                examTimer.start();
            }
        }
    }

    // Display result after submission
    private void showResult(Result result) {

        dispose();

        ResultFrame resultFrame = new ResultFrame(
            student,
            exam,
            result,
            dashboard
        );

        resultFrame.setVisible(true);
    }
}
