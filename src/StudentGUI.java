/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ring08
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentGUI extends JFrame {
    private JTextField txtFirstName, txtLastName, txtEmail, txtCourse, txtGpa;
    private JTable table;
    private DefaultTableModel tableModel;
    private StudentDAO dao;
    private int selectedStudentId = -1; // To track which student is selected for Update/Delete

    public StudentGUI() {
        dao = new StudentDAO();
        
        setTitle("Student Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- TOP PANEL: Input Fields ---
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("First Name:"));
        txtFirstName = new JTextField();
        inputPanel.add(txtFirstName);

        inputPanel.add(new JLabel("Last Name:"));
        txtLastName = new JTextField();
        inputPanel.add(txtLastName);

        inputPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

        inputPanel.add(new JLabel("Course:"));
        txtCourse = new JTextField();
        inputPanel.add(txtCourse);

        inputPanel.add(new JLabel("GPA:"));
        txtGpa = new JTextField();
        inputPanel.add(txtGpa);

        add(inputPanel, BorderLayout.NORTH);

        // --- CENTER PANEL: JTable ---
        String[] columns = {"ID", "First Name", "Last Name", "Email", "Course", "GPA"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        
        // Listen for row clicks to populate text fields
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                selectedStudentId = (int) tableModel.getValueAt(row, 0);
                txtFirstName.setText((String) tableModel.getValueAt(row, 1));
                txtLastName.setText((String) tableModel.getValueAt(row, 2));
                txtEmail.setText((String) tableModel.getValueAt(row, 3));
                txtCourse.setText((String) tableModel.getValueAt(row, 4));
                txtGpa.setText(String.valueOf(tableModel.getValueAt(row, 5)));
            }
        });
        
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- BOTTOM PANEL: Buttons ---
        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---
        btnAdd.addActionListener(e -> {
            Student s = new Student(txtFirstName.getText(), txtLastName.getText(), txtEmail.getText(), txtCourse.getText(), Double.parseDouble(txtGpa.getText()));
            dao.addStudent(s);
            JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            refreshTable();
            clearFields();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedStudentId != -1) {
                Student s = new Student(selectedStudentId, txtFirstName.getText(), txtLastName.getText(), txtEmail.getText(), txtCourse.getText(), Double.parseDouble(txtGpa.getText()));
                dao.updateStudent(s);
                JOptionPane.showMessageDialog(this, "Student Updated!");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a student from the table to update.");
            }
        });

        btnDelete.addActionListener(e -> {
            if (selectedStudentId != -1) {
                // Confirmation prompt requirement met here
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    dao.deleteStudent(selectedStudentId);
                    JOptionPane.showMessageDialog(this, "Student Deleted!");
                    refreshTable();
                    clearFields();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a student to delete.");
            }
        });

        btnClear.addActionListener(e -> clearFields());

        // Load initial data
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0); // Clear existing rows
        List<Student> students = dao.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getCourse(), s.getGpa()});
        }
    }

    private void clearFields() {
        txtFirstName.setText("");
        txtLastName.setText("");
        txtEmail.setText("");
        txtCourse.setText("");
        txtGpa.setText("");
        selectedStudentId = -1;
        table.clearSelection();
    }

    // MAIN METHOD TO RUN THE APP
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGUI().setVisible(true);
        });
    }
}
