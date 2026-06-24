package com.codealpha.gradetracker.ui;

import com.codealpha.gradetracker.model.Student;
import com.codealpha.gradetracker.service.GradeTracker;
import com.codealpha.gradetracker.util.InputValidator;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class GradeTrackerGUI extends JFrame 
{
    private GradeTracker gradeTracker;

    // GUI Styling Colors
    private static final Color COLOR_BG = new Color(24, 28, 36);
    private static final Color COLOR_CARD_BG = new Color(36, 42, 56);
    private static final Color COLOR_HEADER_BG = new Color(20, 24, 33);
    private static final Color COLOR_INPUT_BG = new Color(48, 56, 74);
    private static final Color COLOR_BORDER = new Color(58, 68, 90);
    private static final Color COLOR_TEXT_PRIMARY = new Color(240, 244, 248);
    private static final Color COLOR_TEXT_MUTED = new Color(150, 160, 180);
    private static final Color COLOR_ACCENT_BLUE = new Color(13, 110, 253);
    private static final Color COLOR_ACCENT_GREEN = new Color(25, 135, 84);
    private static final Color COLOR_ACCENT_RED = new Color(220, 53, 69);

    // GUI Fonts
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.ITALIC, 13);
    private static final Font FONT_CARD_TITLE = new Font("Segoe UI", Font.BOLD, 11);
    private static final Font FONT_CARD_VALUE = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_SECTION_TITLE = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 13);

    // Sidebar Interactive Components
    private JTextField txtStudentName;
    private JComboBox<String> cmbGradeStudent;
    private JTextField txtGradeValue;
    private JComboBox<String> cmbRemoveStudent;

    // Dashboard Statistics Components
    private JLabel lblClassAverage;
    private JLabel lblHighestGrade;
    private JLabel lblLowestGrade;
    private JLabel lblTopStudent;

    // Student JTable
    private DefaultTableModel tableModel;
    private JTable studentTable;

    public GradeTrackerGUI() 
    {
        this.gradeTracker = new GradeTracker();
        
        setTitle("Student Grade Tracker - CodeAlpha");
        setSize(980, 680);
        setMinimumSize(new Dimension(850, 580));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_BG);

        // Layout Structure
        setLayout(new BorderLayout());

        // 1. Header Panel (North)
        add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Sidebar Panel (West)
        add(createSidebarPanel(), BorderLayout.WEST);

        // 3. Main Dashboard Panel (Center)
        add(createMainDashboardPanel(), BorderLayout.CENTER);

        // Populate initial UI state
        refreshUI();
    }

    private JPanel createHeaderPanel() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_HEADER_BG);
        panel.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, COLOR_BORDER),
            new EmptyBorder(15, 25, 15, 25)
        ));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel("STUDENT GRADE TRACKER");
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(COLOR_TEXT_PRIMARY);

        JLabel lblSub = new JLabel("CodeAlpha Java Programming Internship — GUI Dashboard Utility");
        lblSub.setFont(FONT_SUBTITLE);
        lblSub.setForeground(COLOR_TEXT_MUTED);

        textPanel.add(lblTitle);
        textPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        textPanel.add(lblSub);

        panel.add(textPanel, BorderLayout.WEST);
        return panel;
    }

    private JPanel createSidebarPanel() 
    {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(COLOR_BG);
        sidebar.setPreferredSize(new Dimension(320, 0));
        sidebar.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 0, 1, COLOR_BORDER),
            new EmptyBorder(20, 20, 20, 20)
        ));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        // ──────────────── Add Student Section ────────────────
        JPanel panelAddStudent = createFormCard("ADD NEW STUDENT");
        panelAddStudent.add(createLabel("Student Full Name:"));
        txtStudentName = createTextField();
        panelAddStudent.add(txtStudentName);
        panelAddStudent.add(Box.createRigidArea(new Dimension(0, 12)));
        
        JButton btnAddStudent = createButton("Add Student", COLOR_ACCENT_BLUE);
        btnAddStudent.addActionListener(e -> handleAddStudent());
        panelAddStudent.add(btnAddStudent);

        sidebar.add(panelAddStudent);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // ──────────────── Add Grade Section ────────────────
        JPanel panelAddGrade = createFormCard("RECORD STUDENT GRADE");
        panelAddGrade.add(createLabel("Select Student:"));
        cmbGradeStudent = createComboBox();
        panelAddGrade.add(cmbGradeStudent);
        panelAddGrade.add(Box.createRigidArea(new Dimension(0, 8)));
        
        panelAddGrade.add(createLabel("Enter Grade (0.0 - 100.0):"));
        txtGradeValue = createTextField();
        panelAddGrade.add(txtGradeValue);
        panelAddGrade.add(Box.createRigidArea(new Dimension(0, 12)));

        JButton btnAddGrade = createButton("Record Grade", COLOR_ACCENT_GREEN);
        btnAddGrade.addActionListener(e -> handleAddGrade());
        panelAddGrade.add(btnAddGrade);

        sidebar.add(panelAddGrade);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // ──────────────── Remove Student Section ────────────────
        JPanel panelRemoveStudent = createFormCard("REMOVE STUDENT");
        panelRemoveStudent.add(createLabel("Select Student to Remove:"));
        cmbRemoveStudent = createComboBox();
        panelRemoveStudent.add(cmbRemoveStudent);
        panelRemoveStudent.add(Box.createRigidArea(new Dimension(0, 12)));

        JButton btnRemoveStudent = createButton("Remove Student", COLOR_ACCENT_RED);
        btnRemoveStudent.addActionListener(e -> handleRemoveStudent());
        panelRemoveStudent.add(btnRemoveStudent);

        sidebar.add(panelRemoveStudent);
        
        // Push everything up
        sidebar.add(Box.createVerticalGlue());

        return sidebar;
    }

    private JPanel createMainDashboardPanel() 
    {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(COLOR_BG);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Top: Statistics cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setPreferredSize(new Dimension(0, 90));

        lblClassAverage = new JLabel("N/A", JLabel.CENTER);
        lblHighestGrade = new JLabel("N/A", JLabel.CENTER);
        lblLowestGrade = new JLabel("N/A", JLabel.CENTER);
        lblTopStudent = new JLabel("N/A", JLabel.CENTER);

        statsPanel.add(createStatCard("CLASS AVERAGE", lblClassAverage, COLOR_ACCENT_BLUE));
        statsPanel.add(createStatCard("HIGHEST GRADE", lblHighestGrade, COLOR_ACCENT_GREEN));
        statsPanel.add(createStatCard("LOWEST GRADE", lblLowestGrade, COLOR_ACCENT_RED));
        statsPanel.add(createStatCard("TOP STUDENT", lblTopStudent, new Color(255, 193, 7)));

        mainPanel.add(statsPanel, BorderLayout.NORTH);

        // Center: Student Records Table
        JPanel tableContainer = new JPanel(new BorderLayout());
        tableContainer.setOpaque(false);
        tableContainer.setBorder(new EmptyBorder(20, 0, 0, 0));

        JLabel lblTableTitle = new JLabel("STUDENT GRADE SUMMARY RECORDS");
        lblTableTitle.setFont(FONT_SECTION_TITLE);
        lblTableTitle.setForeground(COLOR_TEXT_MUTED);
        lblTableTitle.setBorder(new EmptyBorder(0, 0, 8, 0));
        tableContainer.add(lblTableTitle, BorderLayout.NORTH);

        // Init JTable
        String[] columns = {"Student Name", "Recorded Grades", "Average Score", "Highest Score", "Lowest Score"};
        tableModel = new DefaultTableModel(columns, 0) 
        {
            @Override
            public boolean isCellEditable(int row, int column) 
            {
                return false; // Prevent edits directly in table cells
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setBackground(COLOR_CARD_BG);
        studentTable.setForeground(COLOR_TEXT_PRIMARY);
        studentTable.setGridColor(COLOR_BORDER);
        studentTable.setFont(FONT_BODY);
        studentTable.setRowHeight(32);
        studentTable.setFillsViewportHeight(true);
        studentTable.setSelectionBackground(COLOR_BORDER);
        studentTable.setSelectionForeground(COLOR_TEXT_PRIMARY);
        studentTable.setShowVerticalLines(true);
        studentTable.setShowHorizontalLines(true);

        // Customize Table Header
        JTableHeader header = studentTable.getTableHeader();
        header.setBackground(COLOR_HEADER_BG);
        header.setForeground(COLOR_TEXT_PRIMARY);
        header.setFont(FONT_BODY_BOLD);
        header.setPreferredSize(new Dimension(0, 35));
        header.setBorder(new MatteBorder(0, 0, 1, 0, COLOR_BORDER));

        // Center Align numerical columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        studentTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        studentTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        studentTable.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.getViewport().setBackground(COLOR_CARD_BG);
        scrollPane.setBorder(new LineBorder(COLOR_BORDER, 1));
        
        tableContainer.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(tableContainer, BorderLayout.CENTER);

        return mainPanel;
    }

    // ─── Actions ─────────────────────────────────────────────

    private void handleAddStudent() 
    {
        String name = txtStudentName.getText().trim();
        if (!InputValidator.isValidName(name)) 
        {
            showError("Student name cannot be empty or blank.");
            return;
        }

        if (gradeTracker.findStudent(name) != null) 
        {
            showError("A student named '" + name + "' already exists.");
            return;
        }

        gradeTracker.addStudent(new Student(name));
        txtStudentName.setText("");
        refreshUI();
        showSuccess("Student '" + name + "' added successfully!");
    }

    private void handleAddGrade() 
    {
        if (gradeTracker.getAllStudents().isEmpty()) 
        {
            showError("No students registered. Add a student first.");
            return;
        }

        int index = cmbGradeStudent.getSelectedIndex();
        if (index < 0) 
        {
            showError("Please select a student.");
            return;
        }

        String studentName = (String) cmbGradeStudent.getSelectedItem();
        Student student = gradeTracker.findStudent(studentName);
        if (student == null) 
        {
            showError("Selected student not found.");
            return;
        }

        String gradeText = txtGradeValue.getText().trim();
        double grade;
        try 
        {
            grade = Double.parseDouble(gradeText);
        } 
        catch (NumberFormatException ex) 
        {
            showError("Grade must be a valid decimal number.");
            return;
        }

        if (!InputValidator.isValidGrade(grade)) 
        {
            showError("Grade must be between 0.0 and 100.0.");
            return;
        }

        student.addGrade(grade);
        txtGradeValue.setText("");
        refreshUI();
        showSuccess("Successfully recorded grade of " + grade + " for " + student.getName());
    }

    private void handleRemoveStudent() 
    {
        if (gradeTracker.getAllStudents().isEmpty()) 
        {
            showError("No students available to remove.");
            return;
        }

        int index = cmbRemoveStudent.getSelectedIndex();
        if (index < 0) 
        {
            showError("Please select a student.");
            return;
        }

        String studentName = (String) cmbRemoveStudent.getSelectedItem();
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to remove student '" + studentName + "'?\nThis will erase all their grades.",
            "Confirm Student Removal",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) 
        {
            gradeTracker.removeStudent(studentName);
            refreshUI();
            showSuccess("Successfully removed student '" + studentName + "'.");
        }
    }

    // ─── UI Refresh Helper ───────────────────────────────────

    private void refreshUI() 
    {
        // 1. Refresh JTable
        tableModel.setRowCount(0);
        ArrayList<Student> list = gradeTracker.getAllStudents();
        for (Student s : list) 
        {
            String gradesStr = s.getGrades().isEmpty() ? "No grades" : s.getGrades().toString();
            String avgStr = s.getGrades().isEmpty() ? "N/A" : String.format("%.2f", s.getAverage());
            String maxStr = s.getGrades().isEmpty() ? "N/A" : String.format("%.2f", s.getHighestGrade());
            String minStr = s.getGrades().isEmpty() ? "N/A" : String.format("%.2f", s.getLowestGrade());

            tableModel.addRow(new Object[]{s.getName(), gradesStr, avgStr, maxStr, minStr});
        }

        // 2. Refresh Dropdowns
        cmbGradeStudent.removeAllItems();
        cmbRemoveStudent.removeAllItems();
        for (Student s : list) 
        {
            cmbGradeStudent.addItem(s.getName());
            cmbRemoveStudent.addItem(s.getName());
        }

        // Disable elements if empty
        boolean hasStudents = !list.isEmpty();
        cmbGradeStudent.setEnabled(hasStudents);
        txtGradeValue.setEnabled(hasStudents);
        cmbRemoveStudent.setEnabled(hasStudents);

        // 3. Recalculate Class Statistics
        if (hasStudents) 
        {
            double classAvg = gradeTracker.getClassAverage();
            double highest = gradeTracker.getClassHighestGrade();
            double lowest = gradeTracker.getClassLowestGrade();
            Student top = gradeTracker.getTopStudent();

            // Check if there are any grades recorded
            boolean hasGrades = false;
            for (Student s : list) 
            {
                if (!s.getGrades().isEmpty()) 
                {
                    hasGrades = true;
                    break;
                }
            }

            if (hasGrades) 
            {
                lblClassAverage.setText(String.format("%.2f%%", classAvg));
                lblHighestGrade.setText(String.format("%.2f", highest));
                lblLowestGrade.setText(String.format("%.2f", lowest));
                if (top != null) 
                {
                    lblTopStudent.setText(String.format("%s (%.1f)", top.getName(), top.getAverage()));
                } 
                else 
                {
                    lblTopStudent.setText("N/A");
                }
            } 
            else 
            {
                resetStatsLabels("No Grades");
            }
        } 
        else 
        {
            resetStatsLabels("N/A");
        }
    }

    private void resetStatsLabels(String placeholder) 
    {
        lblClassAverage.setText(placeholder);
        lblHighestGrade.setText(placeholder);
        lblLowestGrade.setText(placeholder);
        lblTopStudent.setText(placeholder);
    }

    // ─── Custom UI Factory Helpers ───────────────────────────

    private JPanel createFormCard(String title) 
    {
        JPanel card = new JPanel();
        card.setBackground(COLOR_CARD_BG);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new CompoundBorder(
            new LineBorder(COLOR_BORDER, 1),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(FONT_SECTION_TITLE);
        lblTitle.setForeground(COLOR_TEXT_PRIMARY);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        card.add(lblTitle);
        return card;
    }

    private JLabel createLabel(String text) 
    {
        JLabel label = new JLabel(text);
        label.setFont(FONT_BODY);
        label.setForeground(COLOR_TEXT_MUTED);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(new EmptyBorder(0, 0, 4, 0));
        return label;
    }

    private JTextField createTextField() 
    {
        JTextField field = new JTextField();
        field.setBackground(COLOR_INPUT_BG);
        field.setForeground(COLOR_TEXT_PRIMARY);
        field.setCaretColor(COLOR_TEXT_PRIMARY);
        field.setFont(FONT_BODY);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBorder(new CompoundBorder(
            new LineBorder(COLOR_BORDER, 1),
            new EmptyBorder(4, 8, 4, 8)
        ));
        return field;
    }

    private JComboBox<String> createComboBox() 
    {
        JComboBox<String> box = new JComboBox<>();
        box.setBackground(COLOR_INPUT_BG);
        box.setForeground(COLOR_TEXT_PRIMARY);
        box.setFont(FONT_BODY);
        box.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        box.setAlignmentX(Component.LEFT_ALIGNMENT);
        box.setBorder(new LineBorder(COLOR_BORDER, 1));
        return box;
    }

    private JButton createButton(String text, Color bg) 
    {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFont(FONT_BODY_BOLD);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        button.setBorder(new EmptyBorder(6, 12, 6, 12));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JPanel createStatCard(String titleText, JLabel valueLabel, Color accentColor) 
    {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
            new MatteBorder(3, 0, 0, 0, accentColor),
            new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1),
                new EmptyBorder(12, 12, 12, 12)
            )
        ));

        JLabel title = new JLabel(titleText);
        title.setFont(FONT_CARD_TITLE);
        title.setForeground(COLOR_TEXT_MUTED);

        valueLabel.setFont(FONT_CARD_VALUE);
        valueLabel.setForeground(COLOR_TEXT_PRIMARY);
        valueLabel.setHorizontalAlignment(SwingConstants.LEFT);

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void showError(String message) 
    {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccess(String message) 
    {
        // Swing notifications using JDialog/JOptionPane are simple. 
        // We can just print to status or use information dialog.
        // To avoid annoying blocking popups, we can do it for operations that need confirmation or success messages.
        // An info message dialog is suitable here.
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}
