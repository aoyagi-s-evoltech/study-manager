package model;

public class StudyRecord {

    private String date;
    private String subject;
    private int studyTime;
    private String content;

    public StudyRecord(String date,
                       String subject,
                       int studyTime,
                       String content) {

        this.date = date;
        this.subject = subject;
        this.studyTime = studyTime;
        this.content = content;
    }

    public String getDate() {
        return date;
    }

    public String getSubject() {
        return subject;
    }

    public int getStudyTime() {
        return studyTime;
    }

    public String getContent() {
        return content;
    }
}