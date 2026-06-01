package model;

public class Student {

    private int id;
    private String name;
    private String department;
    private int marks;

    private double percentage;
    private String status;

    public Student(int id, String name, String department, int marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;

        calculateResult();
    }

    private void calculateResult() {
        this.percentage = (marks / 100.0) * 100;
        this.status = (marks >= 50) ? "Pass" : "Fail";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getMarks() { return marks; }

    public double getPercentage() { return percentage; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department +
                " | Marks: " + marks +
                " | %: " + percentage +
                " | Status: " + status;
    }
}