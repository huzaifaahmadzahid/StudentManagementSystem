package service;

import model.Student;
import exceptions.ValidationException;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {

        if (student.getId() <= 0)
            throw new ValidationException("ID must be greater than 0");

        if (student.getName() == null || student.getName().trim().isEmpty())
            throw new ValidationException("Name cannot be empty");

        if (student.getDepartment() == null || student.getDepartment().trim().isEmpty())
            throw new ValidationException("Department cannot be empty");

        if (student.getMarks() < 0 || student.getMarks() > 100)
            throw new ValidationException("Marks must be between 0 and 100");

        // duplicate ID check
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                throw new ValidationException("Student ID already exists");
            }
        }

        students.add(student);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(int id) {

        if (id <= 0)
            throw new ValidationException("Invalid ID entered");

        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }

        return null;
    }

    public boolean deleteStudent(int id) {

        if (id <= 0)
            throw new ValidationException("Invalid ID entered");

        Student s = searchStudent(id);

        if (s != null) {
            students.remove(s);
            return true;
        }

        return false;
    }
}