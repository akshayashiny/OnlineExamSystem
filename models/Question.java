
package models;

public class Question {

    private int questionId;
    private String questionText;
    private String[] options;
    private int correctAnswer;
    private int marks;

    public Question(int questionId, String questionText,
                    String[] options, int correctAnswer, int marks) {

        this.questionId = questionId;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.marks = marks;
    }

    public int getQuestionId() {
        return questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public int getMarks() {
        return marks;
    }
}
