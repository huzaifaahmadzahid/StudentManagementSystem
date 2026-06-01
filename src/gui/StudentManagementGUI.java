package gui;

import model.Student;
import service.StudentService;
import exceptions.ValidationException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class StudentManagementGUI extends JFrame {

    // ===== INPUT FIELDS =====
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtDepartment;
    private JTextField txtMarks;

    private JTextArea displayArea;

    private StudentService service;

    public StudentManagementGUI() {

        service = new StudentService();

        setTitle("Student Management System");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== PANEL =====
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        // ===== INITIALIZE FIELDS =====
        txtId = new JTextField();
        txtName = new JTextField();
        txtDepartment = new JTextField();
        txtMarks = new JTextField();

        // ===== LABELS + INPUTS =====
        panel.add(new JLabel("Student ID:"));
        panel.add(txtId);

        panel.add(new JLabel("Name:"));
        panel.add(txtName);

        panel.add(new JLabel("Department:"));
        panel.add(txtDepartment);

        panel.add(new JLabel("Marks:"));
        panel.add(txtMarks);

        // ===== BUTTONS =====
        JButton btnAdd = new JButton("Add Student");
        JButton btnSearch = new JButton("Search Student");
        JButton btnDelete = new JButton("Delete Student");
        JButton btnView = new JButton("View All");

        panel.add(btnAdd);
        panel.add(btnSearch);
        panel.add(btnDelete);
        panel.add(btnView);

        // ===== TEXT AREA =====
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // ===== EVENT HANDLING =====
        btnAdd.addActionListener(this::addStudent);
        btnSearch.addActionListener(this::searchStudent);
        btnDelete.addActionListener(this::deleteStudent);
        btnView.addActionListener(this::viewStudents);
    }

    // ================= ADD STUDENT =================
    private void addStudent(ActionEvent e) {

        try {

            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String dept = txtDepartment.getText().trim();
            int marks = Integer.parseInt(txtMarks.getText().trim());

            Student student = new Student(id, name, dept, marks);

            service.addStudent(student);

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully\n" +
                            "Percentage: " + student.getPercentage() +
                            "\nStatus: " + student.getStatus());

            clearFields();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error: ID and Marks must be numeric");

        } catch (ValidationException ex) {

            JOptionPane.showMessageDialog(this,
                    "Validation Error: " + ex.getMessage());

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Unexpected Error: " + ex.getMessage());
        }
    }

    // ================= SEARCH STUDENT =================
    private void searchStudent(ActionEvent e) {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            Student student = service.searchStudent(id);

            if (student != null) {
                displayArea.setText(student.toString());
            } else {
                displayArea.setText("Student Not Found");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid numeric ID");

        } catch (ValidationException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }

    // ================= DELETE STUDENT =================
    private void deleteStudent(ActionEvent e) {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            boolean deleted = service.deleteStudent(id);

            if (deleted) {
                JOptionPane.showMessageDialog(this,
                        "Student Deleted Successfully");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Student Not Found");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid ID format");

        } catch (ValidationException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }

    // ================= VIEW ALL =================
    private void viewStudents(ActionEvent e) {

        StringBuilder sb = new StringBuilder();

        for (Student s : service.getAllStudents()) {
            sb.append(s).append("\n");
        }

        if (sb.length() == 0)
            displayArea.setText("No Students Found");
        else
            displayArea.setText(sb.toString());
    }

    // ================= CLEAR FIELDS =================
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
        txtMarks.setText("");
    }
}