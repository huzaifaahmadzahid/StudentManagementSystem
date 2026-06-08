package gui;

import model.Student;
import service.StudentService;
import exception.InvalidStudentException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class StudentManagementGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtDepartment;
    private JTextField txtMarks;

    private JTextArea displayArea;

    private StudentService service;

    public StudentManagementGUI() {

        service = new StudentService();

        setTitle("Student Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ================= INPUT PANEL =================
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        txtId = new JTextField();
        txtName = new JTextField();
        txtDepartment = new JTextField();
        txtMarks = new JTextField();

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Department:"));
        inputPanel.add(txtDepartment);

        inputPanel.add(new JLabel("Marks:"));
        inputPanel.add(txtMarks);

        // ================= BUTTON PANEL =================
        JButton btnAdd = new JButton("Add");
        JButton btnSearch = new JButton("Search");
        JButton btnDelete = new JButton("Delete");
        JButton btnView = new JButton("View All");

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);

        // ================= OUTPUT AREA =================
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        // ================= ADD TO FRAME =================
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        // ================= EVENT HANDLING =================
        btnAdd.addActionListener(this::addStudent);
        btnSearch.addActionListener(this::searchStudent);
        btnDelete.addActionListener(this::deleteStudent);
        btnView.addActionListener(this::viewStudents);
    }

    // ================= ADD STUDENT =================
    private void addStudent(ActionEvent e) {

        try {
            validateInputFields();

            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String dept = txtDepartment.getText().trim();
            int marks = Integer.parseInt(txtMarks.getText().trim());

            Student student = new Student(id, name, dept, marks);

            service.addStudent(student);

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!\n" +
                            "Percentage: " + student.getPercentage() + "\n" +
                            "Status: " + student.getStatus());

            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "ID and Marks must be numeric values!");

        } catch (InvalidStudentException ex) {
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
                    "Please enter valid numeric ID!");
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
                    "Please enter valid numeric ID!");
        }
    }

    // ================= VIEW ALL STUDENTS =================
    private void viewStudents(ActionEvent e) {

        StringBuilder sb = new StringBuilder();

        for (Student s : service.getAllStudents()) {
            sb.append(s).append("\n");
        }

        displayArea.setText(sb.toString());
    }

    // ================= VALIDATION =================
    private void validateInputFields() throws InvalidStudentException {

        if (txtId.getText().trim().isEmpty()) {
            throw new InvalidStudentException("ID cannot be empty");
        }

        if (txtName.getText().trim().isEmpty()) {
            throw new InvalidStudentException("Name cannot be empty");
        }

        if (txtDepartment.getText().trim().isEmpty()) {
            throw new InvalidStudentException("Department cannot be empty");
        }

        if (txtMarks.getText().trim().isEmpty()) {
            throw new InvalidStudentException("Marks cannot be empty");
        }
    }

    // ================= CLEAR FIELDS =================
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
        txtMarks.setText("");
    }
}