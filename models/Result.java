
package models;

public class Result {

    private int resultId;
    private String studentUsername;
    private int examId;
    private int score;
    private int totalMarks;
    private double percentage;
    private String status;

    public Result(int resultId, String studentUsername,
                  int examId, int score, int totalMarks) {

        this.resultId = resultId;
        this.studentUsername = studentUsername;
        this.examId = examId;
        this.score = score;
        this.totalMarks = totalMarks;

        if (totalMarks > 0) {
            this.percentage = (score * 100.0) / totalMarks;
        } else {
            this.percentage = 0;
        }

        this.status = percentage >= 40 ? "PASS" : "FAIL";
    }

    public int getResultId() {
        return resultId;
    }

    public String getStudentUsername() {
        return studentUsername;
    }

    public int getExamId() {
        return examId;
    }

    public int getScore() {
        return score;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getStatus() {
        return status;
    }
}
