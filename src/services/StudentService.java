package services;

import handler.CSVHandler;
import models.Student;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();
    private CSVHandler csvHandler = new CSVHandler();

    // Load students from CSV
    public StudentService() {
        students = csvHandler.loadStudents();
    }

//    private int nextID = 1;
    // Add student
    public void addStudent(Student student) {
//        student.setStudentID(nextID);
//        nextID++;
        if (findStudentById(student.getStudentID()) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        students.add(student);
        csvHandler.saveStudents(students);
        System.out.println("Students saved successfully!");
    }


    // List all students
    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Find student by ID
    public Student findStudentById(int studentID) {
        for (Student student : students) {
            if (student.getStudentID() == studentID) {
                return student;
            }
        }

        return null;
    }

    // Delete student
    public void deleteStudent(int studentID) {
        Student student = findStudentById(studentID);

        if (student != null) {
            students.remove(student);
            csvHandler.saveStudents(students);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Update student
    public void updateStudent(int studentID, String firstName, String lastName, int firstColloquium, int secondColloquium, int freelanceWork, int attendanceScore) {

        Student student = findStudentById(studentID);

        if (student != null) {
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setFirstColloquium(firstColloquium);
            student.setSecondColloquium(secondColloquium);
            student.setFreelanceWork(freelanceWork);
            student.setAttendanceScore(attendanceScore);
            csvHandler.saveStudents(students);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}
