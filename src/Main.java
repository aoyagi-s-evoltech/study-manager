import view.MainFrame;
import model.StudyRecord;

public class Main {

    public static void main(String[] args) {
        StudyRecord record =
            new StudyRecord(
                "2026-11-03",
                "Java",
                2,
                "Swing学習");

            System.out.println(record.getSubject());
            new MainFrame();
        };
    }