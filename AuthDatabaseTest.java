
import services.AuthService;
import models.User;

public class AuthDatabaseTest {

    public static void main(String[] args) {

        try {

            AuthService auth = new AuthService();

            System.out.println("\n--- ADMIN LOGIN TEST ---");

            User admin = auth.loginAdmin(
                    "admin01",
                    "admin123"
            );

            System.out.println(
                    admin != null
                    ? "Admin Login Successful!"
                    : "Admin Login Failed!"
            );

            System.out.println("\n--- STUDENT REGISTRATION TEST ---");

            boolean registered = auth.registerStudent(
                    "sqlite_student",
                    "student123",
                    "Test Student"
            );

            System.out.println(
                    registered
                    ? "Student Registered!"
                    : "Registration Failed or Username Exists!"
            );

            System.out.println("\n--- STUDENT LOGIN TEST ---");

            User student = auth.loginStudent(
                    "sqlite_student",
                    "student123"
            );

            System.out.println(
                    student != null
                    ? "Student Login Successful!"
                    : "Student Login Failed!"
            );

            System.out.println("\n--- ALL USERS ---");

            for (User user : auth.getAllUsers()) {

                System.out.println(
                        user.getUsername() + " - " +
                        user.getName() + " - " +
                        user.getRole()
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
