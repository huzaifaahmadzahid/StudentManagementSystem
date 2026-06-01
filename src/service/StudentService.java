package service;

import model.Student;
import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {

        if(student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        students.add(student);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(int id) {

        for(Student s : students) {
            if(s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if(student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }
}