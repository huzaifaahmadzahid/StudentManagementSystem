package gui;

import model.Student;
import service.StudentService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class StudentManagementGUI extends JFrame {

    // ====== TEXT FIELDS (FIXED) ======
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

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        // ====== INITIALIZE FIELDS ======
        txtId = new JTextField();
        txtName = new JTextField();
        txtDepartment = new JTextField();
        txtMarks = new JTextField();

        // ====== GUI COMPONENTS ======
        panel.add(new JLabel("ID:"));
        panel.add(txtId);

        panel.add(new JLabel("Name:"));
        panel.add(txtName);

        panel.add(new JLabel("Department:"));
        panel.add(txtDepartment);

        panel.add(new JLabel("Marks:"));
        panel.add(txtMarks);

        JButton btnAdd = new JButton("Add");
        JButton btnSearch = new JButton("Search");
        JButton btnDelete = new JButton("Delete");
        JButton btnView = new JButton("View All");

        panel.add(btnAdd);
        panel.add(btnSearch);
        panel.add(btnDelete);
        panel.add(btnView);

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // ====== EVENT HANDLING ======
        btnAdd.addActionListener(this::addStudent);
        btnSearch.addActionListener(this::searchStudent);
        btnDelete.addActionListener(this::deleteStudent);
        btnView.addActionListener(this::viewStudents);
    }

    // ====== ADD STUDENT ======
    private void addStudent(ActionEvent e) {

        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String dept = txtDepartment.getText();
            int marks = Integer.parseInt(txtMarks.getText());

            Student student = new Student(id, name, dept, marks);

            service.addStudent(student);

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully\n" +
                            "Percentage: " + student.getPercentage() +
                            "\nStatus: " + student.getStatus());

            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    // ====== SEARCH STUDENT ======
    private void searchStudent(ActionEvent e) {

        try {
            int id = Integer.parseInt(txtId.getText());

            Student student = service.searchStudent(id);

            if (student != null)
                displayArea.setText(student.toString());
            else
                displayArea.setText("Student Not Found");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ====== DELETE STUDENT ======
    private void deleteStudent(ActionEvent e) {

        try {
            int id = Integer.parseInt(txtId.getText());

            boolean deleted = service.deleteStudent(id);

            if (deleted)
                JOptionPane.showMessageDialog(this, "Student Deleted");
            else
                JOptionPane.showMessageDialog(this, "Student Not Found");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ====== VIEW ALL STUDENTS ======
    private void viewStudents(ActionEvent e) {

        StringBuilder sb = new StringBuilder();

        for (Student s : service.getAllStudents()) {
            sb.append(s).append("\n");
        }

        displayArea.setText(sb.toString());
    }

    // ====== CLEAR FIELDS ======
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
        txtMarks.setText("");
    }
}