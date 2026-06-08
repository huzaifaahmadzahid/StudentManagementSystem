package service;

import model.Student;
import exception.InvalidStudentException;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    // ADD STUDENT (WITH VALIDATION + EXCEPTION HANDLING)
    public void addStudent(Student student) throws InvalidStudentException {

        if (student == null) {
            throw new InvalidStudentException("Student object cannot be null");
        }

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new InvalidStudentException("Name cannot be empty");
        }

        if (student.getDepartment() == null || student.getDepartment().trim().isEmpty()) {
            throw new InvalidStudentException("Department cannot be empty");
        }

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new InvalidStudentException("Marks must be between 0 and 100");
        }

        students.add(student);
    }

    // GET ALL STUDENTS
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // SEARCH STUDENT BY ID
    public Student searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // DELETE STUDENT BY ID
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }
}