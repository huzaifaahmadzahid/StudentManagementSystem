package gui;

import model.Student;
import service.StudentService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class StudentManagementGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtDepartment;

    private JTextArea displayArea;

    private StudentService service;

    public StudentManagementGUI() {

        service = new StudentService();

        setTitle("Student Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));

        panel.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Name:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Department:"));
        txtDepartment = new JTextField();
        panel.add(txtDepartment);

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

        btnAdd.addActionListener(this::addStudent);
        btnSearch.addActionListener(this::searchStudent);
        btnDelete.addActionListener(this::deleteStudent);
        btnView.addActionListener(this::viewStudents);
    }

    private void addStudent(ActionEvent e) {

        try {

            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String dept = txtDepartment.getText();

            Student student = new Student(id, name, dept);

            service.addStudent(student);

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully");

            clearFields();

        } catch(NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "ID must be numeric");

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    private void searchStudent(ActionEvent e) {

        try {

            int id = Integer.parseInt(txtId.getText());

            Student student = service.searchStudent(id);

            if(student != null) {
                displayArea.setText(student.toString());
            }
            else {
                displayArea.setText("Student Not Found");
            }

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    private void deleteStudent(ActionEvent e) {

        try {

            int id = Integer.parseInt(txtId.getText());

            boolean deleted = service.deleteStudent(id);

            if(deleted) {
                JOptionPane.showMessageDialog(this,
                        "Student Deleted");
            }
            else {
                JOptionPane.showMessageDialog(this,
                        "Student Not Found");
            }

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }

    private void viewStudents(ActionEvent e) {

        StringBuilder sb = new StringBuilder();

        for(Student s : service.getAllStudents()) {
            sb.append(s).append("\n");
        }

        displayArea.setText(sb.toString());
    }

    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
    }
}