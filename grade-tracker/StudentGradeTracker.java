import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {
    private ArrayList<Student> studentList;

    private JTextField nameTextField;
    private JTextField marksTextField;
    private JButton addButton;
    private JButton calculateButton;
    private JButton clearButton;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    private JLabel totalStudentsLabel;
    private JLabel avgMarksLabel;
    private JLabel highestMarksLabel;
    private JLabel lowestMarksLabel;

    public StudentGradeTracker() {
        studentList = new ArrayList<>();

        setTitle("Student Grade Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);

        // UIManager defaults for OptionPane font readability
        UIManager.put("OptionPane.messageFont", new Font("Segoe UI", Font.PLAIN, 18));
        UIManager.put("OptionPane.buttonFont", new Font("Segoe UI", Font.BOLD, 16));

        initComponents();
    }

    private void initComponents() {
        // Main Container Panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 247, 250));
        setContentPane(mainPanel);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(1060, 65));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 12));

        JLabel titleLabel = new JLabel("Student Grade Tracker");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center Split (Input & Table)
        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setOpaque(false);

        // Input Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                        "Add Student",
                        0,
                        0,
                        new Font("Segoe UI", Font.BOLD, 20),
                        new Color(41, 128, 185)
                ),
                new EmptyBorder(15, 20, 15, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        formPanel.add(nameLabel, gbc);

        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        nameTextField.setPreferredSize(new Dimension(300, 38));
        nameTextField.setBorder(BorderFactory.createCompoundBorder(
                nameTextField.getBorder(),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.8;
        formPanel.add(nameTextField, gbc);

        JLabel marksLabel = new JLabel("Marks (0 - 100):");
        marksLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        formPanel.add(marksLabel, gbc);

        marksTextField = new JTextField();
        marksTextField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        marksTextField.setPreferredSize(new Dimension(300, 38));
        marksTextField.setBorder(BorderFactory.createCompoundBorder(
                marksTextField.getBorder(),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.8;
        formPanel.add(marksTextField, gbc);

        // Button Panel inside Form
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        addButton = createStyledButton("Add Student", new Color(39, 174, 96));
        calculateButton = createStyledButton("Calculate Statistics", new Color(41, 128, 185));
        clearButton = createStyledButton("Clear", new Color(192, 57, 43));

        buttonPanel.add(addButton);
        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        centerPanel.add(formPanel, BorderLayout.NORTH);

        // JTable Panel
        String[] columnNames = {"Student Name", "Marks", "Grade"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only table
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        studentTable.setRowHeight(34);

        // Header Styling
        JTableHeader header = studentTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

        // Center alignments
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        studentTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        studentTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                        "Student Records",
                        0,
                        0,
                        new Font("Segoe UI", Font.BOLD, 20),
                        new Color(41, 128, 185)
                ),
                new EmptyBorder(5, 5, 5, 5)
        ));

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Statistics Cards Panel (Bottom)
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setPreferredSize(new Dimension(1060, 95));

        totalStudentsLabel = new JLabel("0", SwingConstants.CENTER);
        avgMarksLabel = new JLabel("N/A", SwingConstants.CENTER);
        highestMarksLabel = new JLabel("N/A", SwingConstants.CENTER);
        lowestMarksLabel = new JLabel("N/A", SwingConstants.CENTER);

        statsPanel.add(createCard("Total Students", totalStudentsLabel, new Color(52, 152, 219)));
        statsPanel.add(createCard("Average Marks", avgMarksLabel, new Color(155, 89, 182)));
        statsPanel.add(createCard("Highest Marks", highestMarksLabel, new Color(46, 204, 113)));
        statsPanel.add(createCard("Lowest Marks", lowestMarksLabel, new Color(230, 126, 34)));

        mainPanel.add(statsPanel, BorderLayout.SOUTH);

        // Event Listeners
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateStatistics();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearAll();
            }
        });
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(button.getPreferredSize().width + 20, 40));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JPanel createCard(String title, JLabel valueLabel, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, accentColor),
                new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        titleLbl.setForeground(new Color(127, 140, 141));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(new Color(44, 62, 80));

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void addStudent() {
        String name = nameTextField.getText().trim();
        String marksText = marksTextField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter student name.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (marksText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter marks.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double marks;
        try {
            marks = Double.parseDouble(marksText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Marks must be a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (marks < 0 || marks > 100) {
            JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student student = new Student(name, marks);
        studentList.add(student);

        // Add to JTable
        tableModel.addRow(new Object[]{student.getName(), String.format("%.2f", student.getMarks()), student.getGrade()});

        // Update total student count label dynamically
        totalStudentsLabel.setText(String.valueOf(studentList.size()));

        // Clear input fields
        nameTextField.setText("");
        marksTextField.setText("");
        nameTextField.requestFocus();
    }

    private void calculateStatistics() {
        if (studentList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students available to calculate statistics.", "Information", JOptionPane.INFORMATION_MESSAGE);
            totalStudentsLabel.setText("0");
            avgMarksLabel.setText("N/A");
            highestMarksLabel.setText("N/A");
            lowestMarksLabel.setText("N/A");
            return;
        }

        double totalMarks = 0;
        double highest = studentList.get(0).getMarks();
        double lowest = studentList.get(0).getMarks();

        for (Student s : studentList) {
            double m = s.getMarks();
            totalMarks += m;
            if (m > highest) {
                highest = m;
            }
            if (m < lowest) {
                lowest = m;
            }
        }

        double average = totalMarks / studentList.size();

        totalStudentsLabel.setText(String.valueOf(studentList.size()));
        avgMarksLabel.setText(String.format("%.2f", average));
        highestMarksLabel.setText(String.format("%.2f", highest));
        lowestMarksLabel.setText(String.format("%.2f", lowest));
    }

    private void clearAll() {
        nameTextField.setText("");
        marksTextField.setText("");
        studentList.clear();
        tableModel.setRowCount(0);

        totalStudentsLabel.setText("0");
        avgMarksLabel.setText("N/A");
        highestMarksLabel.setText("N/A");
        lowestMarksLabel.setText("N/A");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception ignored) {
                }
                new StudentGradeTracker().setVisible(true);
            }
        });
    }
}
