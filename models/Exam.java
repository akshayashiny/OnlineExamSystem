
package models;

import java.util.ArrayList;

public class Exam {

    private int examId;
    private String examName;
    private String subject;
    private int duration;
    private ArrayList<Question> questions;

    public Exam(int examId, String examName,
                String subject, int duration) {

        this.examId = examId;
        this.examName = examName;
        this.subject = subject;
        this.duration = duration;
        this.questions = new ArrayList<>();
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public int getExamId() {
        return examId;
    }

    public String getExamName() {
        return examName;
    }

    public String getSubject() {
        return subject;
    }

    public int getDuration() {
        return duration;
    }

    public ArrayList<Question> getQuestions() {
        return questions;
    }
}
