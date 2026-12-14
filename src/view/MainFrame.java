package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

import model.StudyRecord;

import java.awt.GridLayout;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private ArrayList<StudyRecord> records = new ArrayList<>();

    private JTextField dateField;
    private JTextField subjectField;
    private JTextField studyTimeField;
    private JTextField contentField;

    public MainFrame() {

        setTitle("学習進捗管理アプリ");
        setSize(800, 600);
        setLocationRelativeTo(null); // ウィンドウを画面の中央に表示する

        createTabs();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void createTabs() {

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("学習記録", createStudyPanel());
        tabbedPane.addTab("集計", createSummaryPanel());
        tabbedPane.addTab("目標管理", createGoalPanel());

        add(tabbedPane);
    }

    private JPanel createStudyPanel() {
        JPanel studyPanel = new JPanel();

        studyPanel.setLayout(new GridLayout(5, 2, 10, 10));

        dateField = new JTextField();
        subjectField = new JTextField();
        studyTimeField = new JTextField();
        contentField = new JTextField();

        JButton registerButton = new JButton("登録");

        registerButton.addActionListener(e -> {

        String date = dateField.getText();
        String subject = subjectField.getText();
        int studyTime = Integer.parseInt(studyTimeField.getText());
        String content = contentField.getText();

        StudyRecord record =
            new StudyRecord(
                    date,
                    subject,
                    studyTime,
                    content);

        records.add(record);

    System.out.println("登録件数: " + records.size());
    System.out.println("科目: " + record.getSubject());
});

        studyPanel.add(new JLabel("学習日"));
        studyPanel.add(dateField);

        studyPanel.add(new JLabel("科目"));
        studyPanel.add(subjectField);

        studyPanel.add(new JLabel("学習時間"));
        studyPanel.add(studyTimeField);

        studyPanel.add(new JLabel("学習内容"));
        studyPanel.add(contentField);

        studyPanel.add(new JLabel(""));
        studyPanel.add(registerButton);

        return studyPanel;
    }

    private JPanel createSummaryPanel() {
        JPanel summaryPanel = new JPanel();

        summaryPanel.setLayout(new GridLayout(6, 1, 10, 10));

        summaryPanel.add(new JLabel("【学習集計】"));
        summaryPanel.add(new JLabel("総学習時間 : 0 時間"));

        summaryPanel.add(new JLabel("【科目別】"));
        summaryPanel.add(new JLabel("Java : 0 時間"));
        summaryPanel.add(new JLabel("基本情報 : 0 時間"));

        summaryPanel.add(new JLabel("達成率 : 0%"));

        return summaryPanel;
    }

        private JPanel createGoalPanel() {
        JPanel goalPanel = new JPanel();

        goalPanel.setLayout(new GridLayout(5, 2, 10, 10));

        goalPanel.add(new JLabel("目標名"));
        goalPanel.add(new JTextField());

        goalPanel.add(new JLabel("目標時間"));
        goalPanel.add(new JTextField());

        goalPanel.add(new JLabel("現在時間"));
        goalPanel.add(new JTextField("0"));

        goalPanel.add(new JLabel("進捗率"));
        goalPanel.add(new JTextField("0%"));

        goalPanel.add(new JLabel(""));
        goalPanel.add(new JButton("保存"));

        return goalPanel;
    }

}

