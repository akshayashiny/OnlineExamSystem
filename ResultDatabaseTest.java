
import services.ExamService;
import services.ResultService;

import models.Exam;
import models.Result;

public class ResultDatabaseTest {

    public static void main(String[] args) {

        try {

            ExamService examService = new ExamService();

            // Retrieve the test exam created in Step 5
            Exam exam = examService.getExamById(9500);

            if (exam == null) {

                System.out.println(
                        "Test exam not found. Complete Step 5 first."
                );

                return;
            }

            ResultService resultService = new ResultService();

            System.out.println("--- EVALUATE EXAM ---");

            // Correct answer index is 0 for the test question
            int[] answers = {0};

            Result result = resultService.evaluateExam(
                    "sqlite_student",
                    exam,
                    answers
            );

            System.out.println("Result ID: " + result.getResultId());
            System.out.println("Student: " +
                    result.getStudentUsername());
            System.out.println("Score: " +
                    result.getScore() + "/" +
                    result.getTotalMarks());
            System.out.println("Percentage: " +
                    result.getPercentage() + "%");
            System.out.println("Status: " + result.getStatus());

            System.out.println("\n--- ALL RESULTS ---");

            // Create a fresh service to verify database loading
            ResultService newService = new ResultService();

            for (Result r : newService.getAllResults()) {

                System.out.println(
                        r.getResultId() + " | " +
                        r.getStudentUsername() + " | " +
                        r.getScore() + "/" +
                        r.getTotalMarks() + " | " +
                        r.getStatus()
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
