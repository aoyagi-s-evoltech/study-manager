package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import model.StudyRecord;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private ArrayList<StudyRecord> records = new ArrayList<>();

    private JTextField dateField;
    private JTextField subjectField;
    private JTextField studyTimeField;
    private JTextField contentField;

    private JTable recordTable;
    private DefaultTableModel tableModel;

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
        JPanel studyPanel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(
            new GridLayout(5, 2, 10, 10));

        dateField = new JTextField();
        subjectField = new JTextField();
        studyTimeField = new JTextField();
        contentField = new JTextField();

JButton registerButton = new JButton("登録");

    String[] columns = {
        "学習日",
        "科目",
        "学習時間",
        "学習内容"
    };

    tableModel = new DefaultTableModel(columns, 0);

    recordTable = new JTable(tableModel);

    JScrollPane scrollPane =
        new JScrollPane(recordTable);

        registerButton.addActionListener(e -> {

        String date = dateField.getText();
        String subject = subjectField.getText();
        int studyTime;
        try {
            studyTime = 
                Integer.parseInt(studyTimeField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "学習時間は数字で入力してください"
            );
            return;
        }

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

    tableModel.addRow(new Object[] {
        record.getDate(),
        record.getSubject(),
        record.getStudyTime(),
        record.getContent()
    });
});

    studyPanel.add(formPanel, BorderLayout.NORTH);
    studyPanel.add(scrollPane, BorderLayout.CENTER);

    formPanel.add(new JLabel("学習日"));
    formPanel.add(dateField);

    formPanel.add(new JLabel("科目"));
    formPanel.add(subjectField);

    formPanel.add(new JLabel("学習時間"));
    formPanel.add(studyTimeField);

    formPanel.add(new JLabel("学習内容"));
    formPanel.add(contentField);

    formPanel.add(new JLabel(""));
    formPanel.add(registerButton);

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

