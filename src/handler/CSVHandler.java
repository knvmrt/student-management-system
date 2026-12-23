package handler;

import models.Student;

import java.io.*;
import java.util.ArrayList;

public class CSVHandler {

    private final String FILE_PATH = "data/students.csv";

    // Save students to CSV
    public void saveStudents(ArrayList<Student> students) {

        try {
            File file = new File(FILE_PATH);

            file.getParentFile().mkdirs();

            BufferedWriter writer = new BufferedWriter(
                    new FileWriter(file)
            );

            writer.write(
                    "id,firstName,lastName,firstColloquium," +
                            "secondColloquium,attendanceScore,freelanceWork,totalScore"
            );

            writer.newLine();

            for (Student student : students) {

                String line =
                        student.getStudentID() + "," +
                                student.getFirstName() + "," +
                                student.getLastName() + "," +
                                student.getFirstColloquium() + "," +
                                student.getSecondColloquium() + "," +
                                student.getFreelanceWork() + "," +
                                student.getAttendanceScore() + "," +
                                student.getTotalScore();

                writer.write(line);
                writer.newLine();
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // Load students from CSV
    public ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                return students;
            }

            BufferedReader reader = new BufferedReader(
                    new FileReader(file)
            );

            String line;

            reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int studentID = Integer.parseInt(data[0]);
                String firstName = data[1];
                String lastName = data[2];

                int firstColloquium = Integer.parseInt(data[3]);
                int secondColloquium = Integer.parseInt(data[4]);
                int freelanceWork = Integer.parseInt(data[5]);
                int attendanceScore = Integer.parseInt(data[6]);

                int savedTotal = Integer.parseInt(data[7]);

                Student student = new Student(
                        studentID,
                        firstName,
                        lastName,
                        firstColloquium,
                        secondColloquium,
                        freelanceWork,
                        attendanceScore
                );

                students.add(student);
            }

            reader.close();

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;
    }
}

