
import javax.swing.*;

import gui.LoginFrame;
import services.AuthService;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                // Initialize authentication and SQLite database
                AuthService authService = new AuthService();

                // Open login screen
                LoginFrame loginFrame =
                        new LoginFrame(authService);

                loginFrame.setVisible(true);

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Application Error: " + e.getMessage(),
                        "Startup Error",
                        JOptionPane.ERROR_MESSAGE
                );

                e.printStackTrace();
            }
        });
    }
}
