package view;

import java.util.Map;
import java.util.LinkedHashMap;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JFileChooser;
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
import javax.swing.JFileChooser;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private ArrayList<StudyRecord> records = new ArrayList<>();

    private JTextField dateField;
    private JTextField subjectField;
    private JTextField studyTimeField;
    private JTextField contentField;

    private JTable recordTable;
    private DefaultTableModel tableModel;
    private JLabel totalTimeLabel;
    private JTextArea subjectTimeArea;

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
        JButton saveButton = new JButton("CSV保存");

        saveButton.addActionListener(e -> saveCsv());

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(registerButton);
        buttonPanel.add(saveButton);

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

        updateTotalTime();
        updateSubjectTime();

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
        formPanel.add(buttonPanel);

        return studyPanel;
    }

    private void saveCsv() {

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(
            new java.io.File("study_records.csv")
        );

        int result = chooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                chooser.getSelectedFile().toPath(),
                StandardCharsets.UTF_8)) {

            writer.write("学習日,科目,学習時間,学習内容");
            writer.newLine();

            for (StudyRecord record : records) {
                writer.write(
                    csvValue(record.getDate()) + "," +
                    csvValue(record.getSubject()) + "," +
                    record.getStudyTime() + "," +
                    csvValue(record.getContent())
                );
                writer.newLine();
            }

            JOptionPane.showMessageDialog(
                this, "CSV保存が完了しました！"
            );

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                this, "保存に失敗しました: " + ex.getMessage()
            );
        }
    }

    private String csvValue(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private JPanel createSummaryPanel() {
        JPanel summaryPanel = new JPanel();

        summaryPanel.setLayout(new GridLayout(5, 1, 10, 10));

        summaryPanel.add(new JLabel("【学習集計】"));
        totalTimeLabel = new JLabel("総学習時間 : 0 時間");
        summaryPanel.add(totalTimeLabel);

        summaryPanel.add(new JLabel("【科目別】"));
        subjectTimeArea = new JTextArea();
        subjectTimeArea.setEditable(false);

        summaryPanel.add(new JScrollPane(subjectTimeArea));

        summaryPanel.add(new JLabel("達成率 : 0%"));

        return summaryPanel;
    }

    private void updateTotalTime() {
        int total = 0;

        for (StudyRecord record : records) {
            total += record.getStudyTime();
        }

        totalTimeLabel.setText("総学習時間 : " + total + " 時間");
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

    private void updateSubjectTime() {

        Map<String, Integer> subjectTimes =
            new LinkedHashMap<>();

        for (StudyRecord record : records) {

            String subject = record.getSubject();
            int time = record.getStudyTime();

            int current =
                subjectTimes.getOrDefault(subject, 0);

            subjectTimes.put(subject, current + time);
        }

        StringBuilder result = new StringBuilder();

        for (Map.Entry<String, Integer> entry
                : subjectTimes.entrySet()) {

            result.append(entry.getKey())
                  .append(" : ")
                  .append(entry.getValue())
                  .append(" 時間\n");
        }

        subjectTimeArea.setText(result.toString());
    }

}

