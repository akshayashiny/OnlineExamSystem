
import services.ExamService;
import models.Exam;
import models.Question;

public class ExamDatabaseTest {

    public static void main(String[] args) {

        try {

            ExamService examService = new ExamService();

            System.out.println("--- CREATE EXAM ---");

            boolean created = examService.createExam(
                    9500,
                    "Java Database Test",
                    "Java",
                    30
            );

            System.out.println("Exam Created: " + created);

            System.out.println("\n--- ADD QUESTION ---");

            String[] options = {
                    "class",
                    "method",
                    "object",
                    "package"
            };

            boolean added = examService.addQuestion(
                    9500,
                    1,
                    "Which keyword is used to define a class in Java?",
                    options,
                    0,
                    5
            );

            System.out.println("Question Added: " + added);

            System.out.println("\n--- DISPLAY EXAMS ---");

            // Create a fresh service to test database loading
            ExamService newService = new ExamService();

            for (Exam exam : newService.getAllExams()) {

                System.out.println(
                        "\nExam: " + exam.getExamName()
                );

                System.out.println(
                        "Subject: " + exam.getSubject()
                );

                System.out.println(
                        "Duration: " + exam.getDuration()
                );

                for (Question q : exam.getQuestions()) {

                    System.out.println(
                            "Question: " + q.getQuestionText()
                    );

                    System.out.println(
                            "Correct Answer Index: " +
                            q.getCorrectAnswer()
                    );
                }

                System.out.println(
                        "Total Marks: " +
                        newService.getTotalMarks(exam.getExamId())
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
