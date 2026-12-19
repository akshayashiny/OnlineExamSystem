
package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

import services.AuthService;

public class RegisterFrame extends JFrame {

    private AuthService authService;

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    // Colour theme matching LoginFrame
    private final Color PURPLE = new Color(112, 55, 220);
    private final Color BLUE = new Color(55, 100, 230);
    private final Color NAVY = new Color(35, 35, 90);
    private final Color BG = new Color(246, 245, 255);

    public RegisterFrame(AuthService authService) {

        this.authService = authService;
        System.out.println("NEW REGISTER FRAME LOADED");

        setTitle("Student Registration");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createRegistrationUI();
    }

    private void createRegistrationUI() {

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT SIDE - GRADIENT PANEL
        GradientPanel leftPanel = new GradientPanel();

        leftPanel.setLayout(
                new BoxLayout(leftPanel, BoxLayout.Y_AXIS)
        );

        leftPanel.setBorder(
                new EmptyBorder(75, 45, 50, 35)
        );

        JLabel logo = new JLabel("✦ EXAM PORTAL");

        logo.setFont(new Font("Arial", Font.BOLD, 17));
        logo.setForeground(new Color(180, 220, 255));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel(
                "<html>JOIN<br>OUR<br>PORTAL</html>"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 43));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Create your student account<br>" +
                "and begin your examination journey.</html>"
        );

        description.setFont(
                new Font("Arial", Font.PLAIN, 18)
        );

        description.setForeground(
                new Color(225, 225, 255)
        );

        description.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel feature1 = new JLabel(
                "✓  Simple Student Registration"
        );

        JLabel feature2 = new JLabel(
                "✓  Access Online Examinations"
        );

        JLabel feature3 = new JLabel(
                "✓  Track Your Exam Results"
        );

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

        // RIGHT SIDE - REGISTRATION FORM
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(BG);

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(Color.WHITE);

        card.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(225, 220, 250), 1, true
                ),
                new EmptyBorder(35, 40, 35, 40)
        ));

        // Heading
        JLabel title = new JLabel("Create Account");

        title.setFont(new Font("Arial", Font.BOLD, 29));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Register as a new student"
        );

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(35));

        // Full Name
        JLabel nameLabel = new JLabel("FULL NAME");
        styleLabel(nameLabel);

        nameField = new JTextField();
        styleField(nameField);

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(nameField);
        card.add(Box.createVerticalStrut(22));

        // Username
        JLabel usernameLabel = new JLabel("USERNAME");
        styleLabel(usernameLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        card.add(usernameLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(22));

        // Password
        JLabel passwordLabel = new JLabel("PASSWORD");
        styleLabel(passwordLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(9));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(35));

        // Register Button
        JButton registerButton =
                new JButton("CREATE ACCOUNT  →");

        styleButton(registerButton, BLUE);

        card.add(registerButton);
        card.add(Box.createVerticalStrut(15));

        // Cancel Button
        JButton cancelButton =
                new JButton("BACK TO LOGIN");

        styleButton(cancelButton, PURPLE);

        card.add(cancelButton);
        card.add(Box.createVerticalStrut(25));

        // Footer
        JLabel footer = new JLabel(
                "ONLINE EXAM SYSTEM  •  2026"
        );

        footer.setFont(
                new Font("Arial", Font.PLAIN, 11)
        );

        footer.setForeground(Color.GRAY);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(footer);

        // Original button functionality
        registerButton.addActionListener(
                e -> registerStudent()
        );

        cancelButton.addActionListener(
                e -> dispose()
        );

        // Position card
        card.setPreferredSize(
                new Dimension(430, 490)
        );

        rightPanel.add(card);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    // Feature styling
    private void styleFeature(JLabel label) {

        label.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Label styling
    private void styleLabel(JLabel label) {

        label.setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        label.setForeground(
                new Color(80, 75, 120)
        );

        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Text field styling
    private void styleField(JTextField field) {

        field.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        field.setForeground(NAVY);
        field.setBackground(
                new Color(248, 247, 255)
        );

        field.setPreferredSize(
                new Dimension(340, 45)
        );

        field.setMaximumSize(
                new Dimension(340, 45)
        );

        field.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(210, 205, 240), 1, true
                ),
                new EmptyBorder(8, 12, 8, 12)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Button styling
    private void styleButton(JButton button, Color color) {

        button.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(
                new Dimension(340, 48)
        );

        button.setMaximumSize(
                new Dimension(340, 48)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        // Hover effect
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

    // ORIGINAL REGISTRATION FUNCTIONALITY
    private void registerStudent() {

        String name = nameField.getText().trim();

        String username =
                usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (name.isEmpty() ||
                username.isEmpty() ||
                password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Missing Details",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            boolean registered =
                    authService.registerStudent(
                            username,
                            password,
                            name
                    );

            if (registered) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration successful! You can now log in."
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Username already exists or details are invalid.",
                        "Registration Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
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
            g2.setColor(
                    new Color(255, 255, 255, 25)
            );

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
