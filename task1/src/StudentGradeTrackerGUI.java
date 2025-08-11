import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;

public class StudentGradeTrackerGUI {
    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;
    private JTextField nameField, gradeField;
    private JLabel avgLabel, highLabel, lowLabel;
    private ArrayList<Double> grades;
    private ArrayList<String> names;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentGradeTrackerGUI::new);
    }

    public StudentGradeTrackerGUI() {
        grades = new ArrayList<>();
        names = new ArrayList<>();

        frame = new JFrame("Student Grade Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLayout(new BorderLayout(10, 10));

        // Table
        model = new DefaultTableModel(new String[]{"Name", "Grade"}, 0);
        table = new JTable(model);
        JScrollPane tablePane = new JScrollPane(table);

        // Input fields
        nameField = new JTextField(10);
        gradeField = new JTextField(5);

        ModernButton addButton = new ModernButton("Add Student");
        addButton.addActionListener(e -> addStudent());

        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.decode("#f4f6f8"));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Grade:"));
        inputPanel.add(gradeField);
        inputPanel.add(addButton);

        // Summary
        avgLabel = new JLabel("Average: -");
        highLabel = new JLabel("Highest: -");
        lowLabel = new JLabel("Lowest: -");

        avgLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        highLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lowLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        ModernButton reportButton = new ModernButton("Show Report");
        reportButton.addActionListener(e -> showReport());

        JPanel summaryPanel = new JPanel();
        summaryPanel.setBackground(Color.decode("#f4f6f8"));
        summaryPanel.add(avgLabel);
        summaryPanel.add(highLabel);
        summaryPanel.add(lowLabel);
        summaryPanel.add(reportButton);

        // Layout
        frame.add(tablePane, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(summaryPanel, BorderLayout.SOUTH);

        // Table style
        table.setFillsViewportHeight(true);
        table.setBackground(Color.white);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(60, 179, 113));
        table.getTableHeader().setForeground(Color.white);

        frame.getContentPane().setBackground(Color.decode("#f4f6f8"));
        frame.setVisible(true);
    }

    private void addStudent() {
        try {
            String name = nameField.getText().trim();
            double grade = Double.parseDouble(gradeField.getText().trim());

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter a name", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.addRow(new Object[]{name, grade});
            grades.add(grade);
            names.add(name);

            fadeInRow(model.getRowCount() - 1);
            updateStats();

            nameField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid grade", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStats() {
        if (grades.isEmpty()) return;

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (double g : grades) {
            total += g;
            if (g > highest) highest = g;
            if (g < lowest) lowest = g;
        }

        double average = total / grades.size();
        avgLabel.setText(String.format("Average: %.2f", average));
        highLabel.setText(String.format("Highest: %.2f", highest));
        lowLabel.setText(String.format("Lowest: %.2f", lowest));
    }

    private void fadeInRow(int row) {
        new Thread(() -> {
            try {
                Color startColor = new Color(200, 255, 200);
                Color endColor = Color.white;
                for (int i = 0; i <= 10; i++) {
                    float ratio = i / 10f;
                    int r = (int) (startColor.getRed() * (1 - ratio) + endColor.getRed() * ratio);
                    int g = (int) (startColor.getGreen() * (1 - ratio) + endColor.getGreen() * ratio);
                    int b = (int) (startColor.getBlue() * (1 - ratio) + endColor.getBlue() * ratio);

                    table.setRowSelectionInterval(row, row);
                    table.setSelectionBackground(new Color(r, g, b));
                    Thread.sleep(40);
                }
                table.clearSelection();
            } catch (InterruptedException ignored) {}
        }).start();
    }

    private void showReport() {
        if (grades.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No students available", "Report", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        StringBuilder report = new StringBuilder("📊 Student Summary Report\n\n");
        for (int i = 0; i < names.size(); i++) {
            report.append(String.format("%-20s : %.2f\n", names.get(i), grades.get(i)));
        }

        report.append("\n")
              .append(avgLabel.getText()).append("\n")
              .append(highLabel.getText()).append("\n")
              .append(lowLabel.getText()).append("\n");

        reportArea.setText(report.toString());

        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setPreferredSize(new Dimension(400, 400));

        JOptionPane.showMessageDialog(frame, scrollPane, "Summary Report", JOptionPane.INFORMATION_MESSAGE);
    }

    static class ModernButton extends JButton {
        public ModernButton(String text) {
            super(text);
            setFocusPainted(false);
            setBackground(new Color(76, 175, 80));
            setForeground(Color.white);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setBorderPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(130, 35));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isPressed() ? getBackground().darker() :
                        getModel().isRollover() ? getBackground().brighter() : getBackground());
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
            super.paintComponent(g);
            g2.dispose();
        }
    }
}
