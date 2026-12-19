
package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

import models.User;
import models.Student;
import models.Admin;
import services.AuthService;

public class LoginFrame extends JFrame {

    private AuthService authService;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JRadioButton studentRadio;
    private JRadioButton adminRadio;

    private final Color PURPLE = new Color(112, 55, 220);
    private final Color BLUE = new Color(55, 100, 230);
    private final Color NAVY = new Color(35, 35, 90);
    private final Color BG = new Color(246, 245, 255);

    public LoginFrame(AuthService authService) {

        this.authService = authService;

        setTitle("Online Exam System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createLoginUI();
    }

    private void createLoginUI() {

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT SIDE - GRADIENT DESIGN
        GradientPanel leftPanel = new GradientPanel();

        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(75, 45, 50, 35));

        JLabel logo = new JLabel("✦ EXAM PORTAL");
        logo.setFont(new Font("Arial", Font.BOLD, 17));
        logo.setForeground(new Color(180, 220, 255));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel(
                "<html>ONLINE<br>EXAM<br>SYSTEM</html>"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 43));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Your Gateway to<br>Online Examinations</html>"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 19));
        description.setForeground(new Color(225, 225, 255));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel feature1 = new JLabel("✓  Easy Online Examinations");
        JLabel feature2 = new JLabel("✓  Student Performance Tracking");
        JLabel feature3 = new JLabel("✓  Quick and Secure Results");

        styleFeature(feature1);
        styleFeature(feature2);
        styleFeature(feature3);

        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(75));
        leftPanel.add(heading);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalStrut(65));
        leftPanel.add(feature1);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(feature2);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(feature3);

        // RIGHT SIDE - LOGIN FORM
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(BG);

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 220, 250), 1, true),
                new EmptyBorder(35, 40, 35, 40)
        ));

        // Welcome heading
        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(NAVY);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Login to access your account"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(welcome);
        card.add(Box.createVerticalStrut(10));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(35));

        // Username
        JLabel userLabel = new JLabel("USERNAME");
        styleLabel(userLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        card.add(userLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(22));

        // Password
        JLabel passLabel = new JLabel("PASSWORD");
        styleLabel(passLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        card.add(passLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(25));

        // Role selection
        JLabel roleLabel = new JLabel("LOGIN AS");
        styleLabel(roleLabel);

        studentRadio = new JRadioButton("Student", true);
        adminRadio = new JRadioButton("Admin");

        styleRadio(studentRadio);
        styleRadio(adminRadio);

        ButtonGroup group = new ButtonGroup();

        group.add(studentRadio);
        group.add(adminRadio);

        JPanel rolePanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 5)
        );

        rolePanel.setBackground(Color.WHITE);
        rolePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        rolePanel.add(studentRadio);
        rolePanel.add(adminRadio);

        card.add(roleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(rolePanel);
        card.add(Box.createVerticalStrut(30));

        // Login button
        JButton loginButton = new JButton("LOGIN  →");
        styleButton(loginButton, BLUE);

        card.add(loginButton);
        card.add(Box.createVerticalStrut(15));

        // Registration button
        JButton registerButton =
                new JButton("Create Student Account");

        styleButton(registerButton, PURPLE);

        card.add(registerButton);

        // Footer
        JLabel footer = new JLabel(
                "ONLINE EXAM SYSTEM  •  2026"
        );

        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(Color.GRAY);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(25));
        card.add(footer);

        // Original button functionality
        loginButton.addActionListener(e -> handleLogin());

        registerButton.addActionListener(
                e -> openRegistration()
        );

        // Position card
        card.setPreferredSize(new Dimension(430, 490));

        rightPanel.add(card);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    // Feature label styling
    private void styleFeature(JLabel label) {

        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Label styling
    private void styleLabel(JLabel label) {

        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(new Color(80, 75, 120));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Input field styling
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(NAVY);
        field.setBackground(new Color(248, 247, 255));

        field.setPreferredSize(new Dimension(340, 45));
        field.setMaximumSize(new Dimension(340, 45));

        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 205, 240), 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Radio button styling
    private void styleRadio(JRadioButton radio) {

        radio.setFont(new Font("Arial", Font.PLAIN, 14));
        radio.setForeground(NAVY);
        radio.setBackground(Color.WHITE);
        radio.setFocusPainted(false);
    }

    // Button styling
    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(new Dimension(340, 48));
        button.setMaximumSize(new Dimension(340, 48));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(
                new java.awt.event.MouseAdapter() {

            public void mouseEntered(
                    java.awt.event.MouseEvent e) {

                button.setBackground(color.brighter());
            }

            public void mouseExited(
                    java.awt.event.MouseEvent e) {

                button.setBackground(color);
            }
        });
    }

    // ORIGINAL LOGIN FUNCTIONALITY
    private void handleLogin() {

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and password.",
                    "Missing Details",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        User user = null;

        if (studentRadio.isSelected()) {

            user = authService.loginStudent(
                    username,
                    password
            );

        } else if (adminRadio.isSelected()) {

            user = authService.loginAdmin(
                    username,
                    password
            );
        }

        if (user == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (user instanceof Student) {

            StudentDashboard dashboard =
                    new StudentDashboard(
                            (Student) user,
                            authService
                    );

            dashboard.setVisible(true);

            dispose();
        }

        else if (user instanceof Admin) {

            AdminDashboard dashboard =
                    new AdminDashboard(
                            (Admin) user,
                            authService
                    );

            dashboard.setVisible(true);

            dispose();
        }
    }

    // ORIGINAL REGISTRATION FUNCTIONALITY
    private void openRegistration() {

        RegisterFrame registerFrame =
                new RegisterFrame(authService);

        registerFrame.setVisible(true);
    }

    // Gradient background
    private class GradientPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            GradientPaint gradient = new GradientPaint(
                    0, 0,
                    new Color(45, 35, 130),

                    getWidth(), getHeight(),
                    new Color(135, 45, 210)
            );

            g2.setPaint(gradient);

            g2.fillRect(
                    0, 0,
                    getWidth(), getHeight()
            );

            // Decorative circles
            g2.setColor(new Color(255, 255, 255, 25));

            g2.fillOval(-80, -70, 250, 250);

            g2.fillOval(
                    getWidth() - 170,
                    getHeight() - 180,
                    250, 250
            );

            g2.fillOval(200, 250, 120, 120);

            g2.dispose();
        }
    }
}
